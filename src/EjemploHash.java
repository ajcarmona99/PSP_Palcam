import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

// Una funcion hash transforma un conjunto de datos en una huella digital de longitud fija.
// A diferencia del cifrado, no existe un método de descrifado para recuperar directamente el mensaje original.
public class EjemploHash {
    public static void main(String[] args) throws Exception{
        String mensaje = "Hola";

        // Elegimos el agoritmo
        // Clase de Java para calcular hashes
        // getInstance("SHA-256") selecciona el algoritmo
        MessageDigest md = MessageDigest.getInstance("SHA-256");

        // Generamos el hash
        // Calcula el hash del mensaje
        byte[] hash = md.digest(mensaje.getBytes(StandardCharsets.UTF_8));

        // Convertimos los bytes a hexadecimal
        // Representa el resultado en hexadecimal
        String resultado = HexFormat.of().formatHex(hash);

        System.out.println("Mensaje: " + mensaje);
        System.out.println("Hash: " + resultado);
    }
}

// SHA-256 siempre genera 256 bits, que representados en hexadecimal ocupan un total de 64 caracteres.
