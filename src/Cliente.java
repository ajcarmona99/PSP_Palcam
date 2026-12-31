import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args) throws Exception{
        // Conectar con el servidor
        Socket socket = new Socket("127.0.0.1", 5000);

        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        PrintWriter salida = new PrintWriter(
            socket.getOutputStream(), true
        );

        // Primera petición
        salida.println("r7|SUMA|2|5");
        System.out.println(entrada.readLine());

        // Segunda petición usando el mismo socket
        salida.println("r8|SUMA|10|20");
        System.out.println(entrada.readLine());

        socket.close();
    }
}
