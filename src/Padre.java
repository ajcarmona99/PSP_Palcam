import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Padre {
    public static void main(String[] args) throws Exception{
        System.out.println("PID del padre: "  + ProcessHandle.current().pid());

        // Configuramos el comando
        ProcessBuilder pb = new ProcessBuilder("java", "-cp", "src", "Hijo", "Ana");

        // Inicio el proceso hijo
        Process hijo = pb.start();

        // Obtengo el PID del hijo
        System.out.println("Hijo creado: " + hijo.pid());

        // Leo la salida estandar del hijo
        BufferedReader lector = new BufferedReader(new InputStreamReader(hijo.getInputStream()));

        String linea;
        while ((linea = lector.readLine()) != null){
            System.out.println(linea);
        }
        lector.close();

        // Esperamos a que termine el hijo
        int codigo = hijo.waitFor();

        System.out.println("Codigo de salida: " + codigo);

    }
}
