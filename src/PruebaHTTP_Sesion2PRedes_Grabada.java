import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

// ¿Tres respuestas correctas demuestran que el servicio estuvo disponible todo el día?
// No. Dmuestran lo observado en esas tres muestras. Tampoco una respuesta correcta de /salud verifica todas las funcionalidades
// del servicio.

public class PruebaHTTP_Sesion2PRedes_Grabada {
    public static void main(String[] args) throws Exception{
        String ruta = args.length > 0 ? args[0] : "/salud";
        long espera = args.length > 1 ? Long.parseLong(args[1]) : 1000;
        if (args.length > 0 && args[0].equals("carga")){
            carga();
            return;
        }

        if (args.length > 0 && args[0].equals("sonda")){
            sonda();
            return;
        }
        consultar(ruta, espera);
    }
    static void consultar(String ruta, long espera) throws Exception{
        HttpClient cliente = HttpClient.newBuilder().connectTimeout(
                Duration.ofSeconds(2)
        ).build();

        HttpRequest peticion = HttpRequest.newBuilder().uri(
                URI.create("http://127.0.0.1:8002" + ruta)
        ).timeout(
                Duration.ofMillis(espera)
        ).GET().build();

        HttpResponse<String> respuesta = cliente.send(
                peticion, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)
        );

        System.out.println(ruta + " -> HTTP " + respuesta.statusCode());
        System.out.println(respuesta.body());
    }

    // El primer argumento a tomar es la ruta y el segundo cuanto queremos esperar, en milisegundos

    // Hasta ahora estamos ejecutando las consultas una detrás de otra. Ahora lanzaremos tres peticiones lentas
    // sin esperar inmediatamente a que termine cada una
    static void carga() throws Exception{
        HttpClient cliente = HttpClient.newHttpClient();

        var pendientes = new ArrayList<CompletableFuture<HttpResponse<String>>>();

        for (int i = 0; i < 3; i++){
            HttpRequest peticion = HttpRequest.newBuilder().uri(
                    URI.create("http://127.0.0.1:8002/lento")
            ).timeout(Duration.ofSeconds(6)).GET().build();

            pendientes.add(
                    cliente.sendAsync(
                            peticion, HttpResponse.BodyHandlers.ofString()
                    )
            );
        }

        consultar("/salud", 2000);
        for (var pendiente : pendientes){
            System.out.println("Lenta: HTTP " + pendiente.join().statusCode());
        }
    }

    // sendAsync devuelve un futuro: una referencia a un resultado que llegará más tarde.
    // Guardamos los futuros para recogerlos después. No hacemos join() inmediatamente dentro del bucle de envío.
    // Mientras las peticiones lentas esán en cursos. Consultamos /salud.

    // Una sonda no necesita hacer un calculo complicado: si el servicio responde y registra la evidencia. Vamos a hacer tres consultas,
    // para no tener un programa infinito
    static void sonda() throws Exception{
        for (int muestra = 1; muestra<=3; muestra++){
            System.out.println("MUESTRA " + muestra);

            try {
                consultar("/salud", 1000);
            }catch (IOException e){
                System.out.println(
                        "SIN RESPUESTA HTTP: " + e.getClass().getSimpleName()
                );
            }

            if (muestra < 3){
                Thread.sleep(500);
            }
        }

        // Si obtenemos una respuesta, mostramos su código.
        // Si falla el transporte, no inventamos un código HTTP: mostramos que no hubo una respuesta completa y la clase de error
    }
}

//¿Hemos recibido un HTTP 500?
// No. El cliente no recibió una respuesta completa dentro del plazo. Un timeout no es un código HTTP.

// El cliente dejó de esperar. El servidor puede seguir con el trabajo que ya habia empezado. No debemos suponer que la operación se cancelo.