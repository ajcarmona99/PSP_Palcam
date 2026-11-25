import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Servidor_Sesion1RedesDirecto {

    private static final int PUERTO = 5000;

    public static void main(String[] args) throws IOException{

        try(
                ServerSocket servidor = new ServerSocket(PUERTO)
                ) {
            System.out.println("Servidor escuchando en el puerto " + PUERTO);

            // Manejo las conexiones con un hilo para cada conexion
            while (true){
                Socket cliente = servidor.accept();

                new Thread(() -> atenderCliente(cliente)).start();
            }
        }
    }

    private static void atenderCliente(Socket cliente){

        try(
                Socket conexion = cliente;
                BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true, StandardCharsets.UTF_8)
                ) {

            BigInteger primero = pedirNumero(entrada, salida, "Dame el primer numero");
            if (primero == null){
                return;
            }

            BigInteger segundo = pedirNumero(entrada, salida, "Dame el segundo numero");
            if (segundo == null){
                return;
            }

            salida.println("SUMA " + primero.add(segundo));
        }catch (IOException e){
            System.err.println("Error de conexion con el cliente: " + e.getMessage());
        }
    }

    // BigInteger esto lo que permite es enviar un numero con mayor numero de recorrido
    private static BigInteger pedirNumero(BufferedReader entrada, PrintWriter salida, String pregunta) throws IOException {
        String mensaje = pregunta;

        while (true){
            salida.println(mensaje);

            // Al final aqui tomo como voy a enviar la comunicacion al cliente
            String respuesta = entrada.readLine();

            if (respuesta == null){
                // El cliente cierra la conexion
                return null;
            }

            try {
                return new BigInteger(respuesta.trim());
            }catch (NumberFormatException e){
                mensaje = "Introduce un numero entero valido";
            }
        }
    }
}
