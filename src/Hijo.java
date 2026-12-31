public class Hijo {
    public static void main(String[] args) {
        // Obtener el PID del proceso actual
        long pid = ProcessHandle.current().pid();

        System.out.println("PID del hijo: " + pid);

        if (args.length > 0){
            System.out.println("Hola, " + args[0]);
        }

        // Terminamos correctamente
        System.exit(0);
    }
}
