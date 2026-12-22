import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Ejemplo01_Sesion1PRedes_Grabada {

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
        }else {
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
}

// Creamos el servidor enlazado a una dirección y a un puerto. El cero es el parámetro del backlog; te marca lso errores.
// Registramos un manejador. Cuando llaga una peticion que correspona a este contexto, Java llama a tender. Como hemos registrado / el manejador tambien recibira las
// rutas que empieze por esa barra.

// Una respuesta tiene estado, cabeceras y cuerpo. 200 indica éxito.
// System.in.read() mantiene nuestro programa esperando una entrada en su terminal. El servidor HTTP sigue atendiento. Para pararlo, pulsamos intro en esa terminal.

// Si recibo un 404 ¿significa que no he conseguido conectar? La respuesta es no. He conectado y el servidor ha contestado. Me dice que la ruta no existe.