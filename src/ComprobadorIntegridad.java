import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

// Vamos a simular que alguien ha modificado un mensaje durante su transmision
public class ComprobadorIntegridad {
    static String generarHash(String texto) throws Exception{
        MessageDigest md = MessageDigest.getInstance("SHA-256");

        byte[] hash = md.digest(
                texto.getBytes(StandardCharsets.UTF_8)
        );

        return HexFormat.of().formatHex(hash);
    }

    public static void main(String[] args) throws Exception{
        String original = "Transferir 100 euros";
        String recibido = "Transferir 900 euros";

        String hash1 = generarHash(original);
        String hash2 = generarHash(recibido);

        System.out.println("Hash original: " + hash1);
        System.out.println("Hash recibido: " + hash2);

        if (hash1.equals(hash2)){
            System.out.println("El mensaje es identico");
        }else {
            System.out.println("El mensaje ha cambiado");
        }
    }
}

// En aplicaciones reales, para almacenar contraseñas se utilizan algoritmos especificos como Argon2id, bcrypt.