import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// El servidor HTTP entrega las peticiones a un executor. Vamos a darle un total de cuatro trabajadores.
public class Servidor_Sesion2PRedes_Grabada {
    public static void main(String[] args) throws Exception{
        HttpServer servidor = HttpServer.create(
                new InetSocketAddress(
                        "127.0.0.1", 8002
                ), 0
        );

        var trabajadores = Executors.newFixedThreadPool(4);

        try {
            servidor.setExecutor(trabajadores);
            servidor.createContext("/", Servidor_Sesion2PRedes_Grabada::atender);
            servidor.start();

            System.out.println("Servidor: http://127.0.0.1:8002");
            System.out.println("INTRO para detener");

            System.in.read();
        }finally {
            servidor.stop(2);

            trabajadores.shutdown();
            if (
                !trabajadores.awaitTermination(5, TimeUnit.SECONDS)
            ){
                trabajadores.shutdownNow();
            }
        }
    }
    // Programar /salud y /lento
    static void atender(HttpExchange peticion) throws IOException{
        String ruta = peticion.getRequestURI().getPath();
        String hilo = Thread.currentThread().getName();

        int estado;
        String cuerpo;

        try {
            if (!peticion.getRequestMethod().equals("GET")){
                estado = 405;
                cuerpo = "METODO NO PERMITIDO\n";
                peticion.getResponseHeaders().set("Allow", "GET");
                responder(peticion, estado, cuerpo);
            } else if (ruta.equals("/salud")) {
                estado = 200;
                cuerpo = "OK\n";
                responder(peticion, estado, cuerpo);
            } else if (ruta.equals("/lento")) {
                Thread.sleep(3000);
                estado = 200;
                cuerpo = "TRABAJADO TERMINADO\n";
                responder(peticion, estado, cuerpo);
            }

        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            estado = 503;
            cuerpo = "TRABAJO INTERRUMPIDO\n";
            responder(peticion, estado, cuerpo);
        }

        System.out.println("FIN " + hilo + " " + ruta);
    }

    static void responder(HttpExchange peticion, int estado, String texto) throws IOException {
        byte[] datos = texto.getBytes(StandardCharsets.UTF_8);

        try(peticion) {
            peticion.getResponseHeaders().set("Content-Type", "text/plain; charset=uft-8");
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
//setExecutor conecta el servidor con nuestro pool. shutdown deja de aceptar tareas nuevas en el executor. Primero detenemos el servidor y después
//recogemos sus trabajadores.

// Cuatro trabajadores limita cuántas tareas atiende el pool simultánemante. No significa que la cola de peticiones esté limitada a cuatro.