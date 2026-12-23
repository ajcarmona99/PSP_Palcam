import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

// Vamos a utilizar AES , una modalidad moderla que permite detectar modificaciones del mensaje cifrado.
// Es un algoritmo de cifrado simétrico -> Que utiliza la misma clave para cifrar y descifrar.
public class AES {
    public static void main(String[] args) throws Exception{
        String mensaje = "Este es un mensaje secreto";

        // Generar una clave secreta
        // Java genera automaticamente una clave secreta de 128 bits. No necesitamos inventarnos una contraseña.
        KeyGenerator generador = KeyGenerator.getInstance("AES");
        generador.init(128);
        SecretKey clave = generador.generateKey();

        // El IV es un valor de inicialización. Permite que un mismo mensaje cifrado con la misma clave pueda introducir resultados diferentes.
        // No es secreto, pero no debe repetirse con la misma clave al cifrar con GCM.
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);

        GCMParameterSpec parametros = new GCMParameterSpec(128, iv);

        // Creamos el objeto de cifrado
        // Cipher es la clase de Java que nos permite realizar operaciones de cifrado y descifrado
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        // Configuramos para cifrar
        // Indicamos a Java que queremos cifrar utilizando nuestra clave secreta y los parametros de inicializacion
        cipher.init(Cipher.ENCRYPT_MODE, clave, parametros);

        // Ciframos el mensaje
        // Obtenemos los bytes del cifrado.
        // Utilizamos Base64 únicamente para poder visualizar esos bytes comodamente en la consola (lenguaje llano)
        byte[] cifrado = cipher.doFinal(
                mensaje.getBytes(StandardCharsets.UTF_8)
        );

        System.out.println("Original: " + mensaje);
        System.out.println("Cifrado: " + Base64.getEncoder().encodeToString(cifrado));

        // Configuramos para descifrar
        // Utilizamos la misma clave y los mismo parámetros para recuperar el mensaje.
        cipher.init(Cipher.DECRYPT_MODE, clave, parametros);

        // Desciframos el mesnaje
        // Finalmente, convertimos los bytes recuperados en un texto legible.
        byte[] descifrado = cipher.doFinal(cifrado);

        System.out.println("Descifrado: " +
                new String(descifrado, StandardCharsets.UTF_8));

    }
}
