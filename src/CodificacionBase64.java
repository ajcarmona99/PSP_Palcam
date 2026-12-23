import java.nio.charset.StandardCharsets;
import java.util.Base64;

// En esta parte vamos a enseñar algo muy importante: no todo mensaje que parece ilegible está cifrado.
// Base64 transforma datos en una representación de texto que facilita su almacenamiento o transmisión.
public class CodificacionBase64 {
    public static void main(String[] args) {
        String mensaje = "Hola Java";

        // Codificar
        // Convierte el texto en bytes
        // getEncoder -> Obtiene el codificador Base64
        // encodeToString -> Codifica los bytes como texto
        String codificado = Base64.getEncoder().encodeToString(mensaje.getBytes(StandardCharsets.UTF_8));

        System.out.println("Original: " + mensaje);
        System.out.println("Codificado: " + codificado);

        // Decodificar
        // getDecoder -> Obtiene el decodificador
        // decode -> Recupera los bytes iniciales
        byte[] bytes = Base64.getDecoder().decode(codificado);

        String recuperado = new String(bytes, StandardCharsets.UTF_8);

        System.out.println("Decodificado: " + recuperado);
    }
}

// ¿Podemos usar un Base64 para proteger contraseñas?
// No debemos utilizar un Base64 porque no es cifrado y no proporciona confidencialidad.

