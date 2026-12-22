import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.Struct;

// http://127.0.0.1/saludo?nombre=Ana
// La ruta en este caso es /saludo. Lo que aparece despues de ? es la consulta. En este ejemplo aceptaremos exactamente un parametro que va a ser el nombre.
public class Ejemplo02_Sesion1PRedes_Grabada {

    public static void main(String[] args) throws IOException{
        HttpServer servidor = HttpServer.create(
                new InetSocketAddress(
                        "127.0.0.1", 8001
                ), 0
        );

        servidor.createContext("/", Ejemplo02_Sesion1PRedes_Grabada::atender);
        servidor.start();

        System.out.println("Servidor: http://127.0.0.1:8001");
        System.out.println("Pulsa INTRO para detenerlo");

        try {
            System.in.read();
        }finally {
            servidor.stop(1);
        }
    }
    static void atender(HttpExchange peticion) throws IOException{

        // Primero comprobamos que operacion HTTP nos piden. Admitimos GET. Después miramos la ruta. Una ruta desconocida tendrá un 404.
        if (!peticion.getRequestMethod().equals("GET")){
            peticion.getResponseHeaders().set("Allow", "GET");
            responder(peticion, 405, "METODO NO PERMITIDO/n");
            return;
        }

        String ruta = peticion.getRequestURI().getPath();

        if (ruta.equals("/salud")){
            responder(peticion, 200, "OK\n");
        } else if (ruta.equals("/saludo")) {
            String nombre;
            //  El try cubre la interpretación del parámetro. Si es inválido, respondemos 400. La escritura de la respuesta queda fuera: un fallo no se convierte
            // en un error de nombre
            try {
                nombre = leerNombre(peticion.getRequestURI().getRawQuery());
            }catch (IllegalArgumentException e){
                responder(peticion, 400, "NOMBRE INVALIDO\n");
                return;
            }

            responder(peticion, 200, "Hola, " + nombre + "\n");
        } else {
            responder(peticion, 404, "RUTA NO ENCONTRADA\n");
        }
    }

    static void responder(HttpExchange peticion, int estado, String texto) throws IOException {
        byte[] datos = texto.getBytes(StandardCharsets.UTF_8);

        try(peticion) {
            peticion.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");

            if (peticion.getRequestMethod().equals("HEAD")){
                peticion.sendResponseHeaders(estado, -1);
            }else {
                peticion.sendResponseHeaders(estado, datos.length);

                try(
                        var salida = peticion.getResponseBody()
                ) {
                    salida.write(datos);
                }
            }
        }
    }

    static String leerNombre(String consulta){
        // Primero comprobamos que exista consulta y tenga un tamaño limitado.
        // Rechazamos & porque hoy solo estamos admintiendo un parámetro.

        if (
                consulta == null || consulta.length() > 200 || consulta.contains("&")
        ) {
            throw new IllegalArgumentException("Consulta incorrecta");
        }
        // split("=", 2) separa la clave del valor. El dos limita la separacion a dos partes.
        String[] partes = consulta.split("=", 2);

        if (partes.length!=2 || !partes[0].equals("nombre")){
            throw new IllegalArgumentException("Falta nombre");
        }

        // Despues decodificamos el valor.
        String nombre = URLDecoder.decode(partes[1], StandardCharsets.UTF_8);

        // Validamos el nombre
        if (nombre.isBlank() || nombre.length() > 40){
            throw new IllegalArgumentException("Nombre incorrecto");
        }

        return nombre;
    }
}

// ¿Que diferencia hay entre una respuesta de servicio de 400 en 404?
// En el 400 el servicio existe, pero la entrada no cumple con su contrato con lo que tengamos definido. En el 404 no existe esa ruta.