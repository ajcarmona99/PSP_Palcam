import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

// El navegador ya conoce HTTP. Ahora escriremos otro cliente. No cambiaremos el servidor: el nuevo cliente utilizará el mismo protocolo.
public class Ejemplo03_Sesion1PRedes_Grabada {
    public static void main(String[] args) throws Exception{
        String ruta = args.length > 0 ? args[0] : "/saludo?nombre=Ana";

        HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();

        HttpRequest peticion = HttpRequest.newBuilder().uri(
                URI.create("http://127.0.0.1:8001" + ruta)
        ).timeout(
                Duration.ofSeconds(3)
        ).GET().build();

        HttpResponse<String> respuesta = cliente.send(
                peticion,
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)
        );

        System.out.println("Estado: " + respuesta.statusCode());
        System.out.println(respuesta.body());
    }
}

// HttpClient envía. HttpRequest describe que vamos a pedir. HttpResponse contiene lo recibido. El estado y el cuerpo son datos diferentes.
// El plazo de conexión y el de petición tiene funciones distintas. Ninguno convierte un 404 en una excepcion.
