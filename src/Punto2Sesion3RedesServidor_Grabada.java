import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

// Este ejemplo acepta tres conexiones. Cada trabajador simula un trabajado de dos segundos y cierra el socket
public class Punto2Sesion3RedesServidor_Grabada {
    static void atender(Socket conexion){
        // Cada trabajador se responsabiliza de cerrar su socket
        try(conexion) {
            System.out.println(Thread.currentThread().getName() + " empieza con " + conexion.getRemoteSocketAddress());

            // Simulamos una operación lenta
            Thread.sleep(2000); // Con esto simulo que el trabajo ha sido de un total de 2 s

            System.out.println(Thread.currentThread().getName() + " termina.");
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }catch (IOException e){
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception{
        List<Socket> conexiones = new ArrayList<>();
        List<Thread> trabajadores = new ArrayList<>();

        try(ServerSocket escucha = new ServerSocket()) {
            escucha.bind(new InetSocketAddress("127.0.0.1", 5003));

            // Le establezco un tiempo de espera
            escucha.setSoTimeout(60_000);

            System.out.println("Esperando tres conexiones...");

            try {
                for (int i = 1; i < 3; i++){
                    // Main espera una conexion
                    Socket conexion = escucha.accept();
                    conexiones.add(conexion);

                    // La tarea captura el socket de esta vuelta
                    Thread trabajador = new Thread(() -> atender(conexion), "Trabajador-" + i);

                    trabajadores.add(trabajador);

                    // Arrancamos y volvemos al siguiente accept
                    trabajador.start();
                }

                // Esperamos despues de haber aceptado las conexiones
                for (Thread trabajador : trabajadores){
                    trabajador.join();
                }
            }finally {
                // Cerramos cualquier conexión que siga abierta
                for (Socket conexion : conexiones){
                    try {
                        conexion.close();
                    }catch (IOException e){
                        System.err.println(e.getMessage());
                    }
                }

                // Solicitamos terminar las esperas simuladas
                for (Thread trabajador : trabajadores){
                    trabajador.interrupt();
                }

                // Esperamos la finalización
                for (Thread trabajador : trabajadores){
                    trabajador.join();
                }
            }
        }
    }
}
// Podemos observar que otro trabajador empieza antes de que haya terminado el primero.
// El cliente mínimo cierra enseguida porque todavía no espera una respuesta. La pausa de dos segundos solo simula trabajo dentro del servvidor.
// No colocamos un join() inmediatamente después del start(). Si lo hacemos, main esperaría al trabajador antes de aceptar al siguiente cliente
// y por tanto, perdemos el objetivo de la conexión concurrente.
