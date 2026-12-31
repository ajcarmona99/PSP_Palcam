import java.awt.font.NumericShaper;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) throws Exception{
        ServerSocket servidor = new ServerSocket(5000);

        System.out.println("Servidor iniciado");

        while (true){
            // Esperamos la conexion de un cliente
            Socket cliente = servidor.accept();

            // Creamos un hilo trabajador por cada cliente
            Thread trabajador = new Thread(() -> {
                atenderCliente(cliente);
            });

            trabajador.start();
        }
    }

    public static void atenderCliente(Socket cliente){
        try(
                Socket socket = cliente;
                BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()
                    )
                );
                PrintWriter salida = new PrintWriter(
                        socket.getOutputStream(), true
                )
                ) {
            String peticion;

            // Reutilamos la conexion para varias peticiones
            while ((peticion=entrada.readLine()) != null){
                String[] partes = peticion.split("\\|");
                if (partes.length == 4 && partes[1].equals("SUMA")){
                    String id = partes[0];
                    try {
                        int a = Integer.parseInt(partes[2]);
                        int b = Integer.parseInt(partes[3]);

                        int resultado = a + b;

                        salida.println(id + "|OK|" + resultado);
                    }catch (NumberFormatException e){
                        salida.println(id + "|ERROR|Numero invalido");
                    }
                }else {
                    salida.println("ERROR|Peticion incorrecta");
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
