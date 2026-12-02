import java.io.*;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

// El servidor ya no a repetir cualquier frase. Va a interpretar una orden.
// Cada petición tendrá tres partes. El nombre de la operación y dos números. P.e: SUMA 4 7
// Si la petición es correcta, responderá OK 11. Si no lo es, respondera un error sin terminar
// inmediatamente la sesión.
// El servidor atiende como máximo cinco peticiones en esa conexión.
public class Sesion2Redes_Directo {
    private static final int PUERTO = 5002;
    private static final int MAX_PETICIONES = 5;

    public static void main(String[] args) throws IOException{
        if (args.length == 0){
            throw new IllegalArgumentException("Usa servidor o cliente.");
        }

        switch (args[0]){
            case "servidor":
                servidor();
                break;

            case "cliente":
                String[] peticiones = new String[]{"DIVIDE 5 7"};
                cliente(peticiones);
                break;

            default:
                throw new IllegalArgumentException("Usa servidor o cliente");
        }
    }

    static BufferedReader lector(Socket conexion) throws IOException {
        return new BufferedReader(
                new InputStreamReader(
                        conexion.getInputStream(), StandardCharsets.UTF_8
                )
        );
    }

    static BufferedWriter escritor(Socket conexion) throws IOException{
        return new BufferedWriter(
                new OutputStreamWriter(
                        conexion.getOutputStream(), StandardCharsets.UTF_8
                )
        );
    }

    static void enviar(BufferedWriter salida, String mensaje) throws IOException{

        // No permitimos introducir otro mensaje dentro de la línea
        if (mensaje.contains("\n") || mensaje.contains("\r")){
            throw new IOException("El mensaje no puede contener saltos de línea.");
        }

        salida.write(mensaje);
        salida.write("\n");
        salida.flush();
    }

    static String responder(String peticion){

        // Normalizamos unicamente los espacios de los extremos
        String texto = peticion.trim();

        // Orden especial de cierre
        if (texto.equals("SALIR")){
            return "BYE";
        }

        // Cada operación equiere nombre y dos operandos
        String[] partes = texto.split("\\s+");

        if(partes.length != 3){
            return "ERROR FORMATO";
        }

        String operacion = partes[0];

        if (!operacion.equals("SUMA") && !operacion.equals("RESTA") && !operacion.equals("MULTIPLICA") & !operacion.equals("DIVIDE")){
            return "ERROR OPERACION";
        }

        try {
            // Convertimos los dos operandos
            long primero = Long.parseLong(partes[1]);
            long segundo = Long.parseLong(partes[2]);

            long resultado;

            switch (operacion){
                case "SUMA":
                    resultado = Math.addExact(primero, segundo);
                    break;
                case "RESTA":
                    resultado = Math.subtractExact(primero, segundo);
                    break;
                case "MULTIPLICA":
                    resultado = Math.multiplyExact(primero, segundo);
                    break;
                case "DIVIDE":
                    if (segundo == 0){
                        return "NO SE PUEDE DIVIDIR POR 0";
                    }else {
                        resultado = primero / segundo;
                    }
                    break;
                default:
                    throw new AssertionError("Operacion no contemplada");
            }

            return "OK " + resultado;
        }catch (NumberFormatException e){
            return "ERROR NUMERO";
        }catch (ArithmeticException e){
            return "ERROR DESBORDAMIENTO";
        }

    }

    static void servidor() throws IOException{
        try(
                ServerSocket escucha = new ServerSocket()
        ) {

            // Solo aceptamos conexiones desde el mismo equipo
            escucha.bind(new InetSocketAddress("127.0.0.1", PUERTO));

            System.out.println("Servidor espera en " + PUERTO);

            // accept espera hasta que llegue un cliente, y este simplemente utiliza una conexion
            try(Socket conexion = escucha.accept()) {
                BufferedReader entrada = lector(conexion);
                BufferedWriter salida = escritor(conexion);

                for (int i = 0; i < MAX_PETICIONES; i++){
                    String peticion = entrada.readLine();

                    if(peticion == null){
                        System.out.println("El cliente ha cerrado.");
                        return;
                    }

                    String respuesta = responder(peticion);

                    // Tambien respondemos a peticciones incorrectas
                    enviar(salida, respuesta);

                    System.out.println(peticion + " -> " + respuesta);

                    if (respuesta.equals("BYE")){
                        return;
                    }
                }

                System.out.println("Limite de cinco peticiones alcanzado.");
            }
        }
    }

    static void cliente(String[] peticiones) throws IOException{
        if (peticiones.length > MAX_PETICIONES){
            throw new IllegalArgumentException("Máximo de cinco peticiones.");
        }


        try(
                Socket conexion = new Socket()
        ) {
            // Intento establecer la conexion durante un máximo de tres segundos
            conexion.connect(new InetSocketAddress("127.0.0.1", PUERTO), 3000);

            // Con esto recibo todo lo que se envia a traves del servidor que se ha conectado
            BufferedReader entrada = lector(conexion);

            // Con esto excribo todo lo que necesita para poder enviar información al servidor
            BufferedWriter salida = escritor(conexion);

            for (String peticion : peticiones){

                // Envio el mensaje al servidor
                enviar(salida, peticion);

                // Despues de enviar espero una respuesta
                String respuesta = entrada.readLine();

                if (respuesta == null){
                    throw new IOException("El servidor cerró sin responder");
                }

                System.out.println(peticion + " -> " + respuesta);

                // Si mando salir cierro el proceso
                if (respuesta.equals("SALIR")){
                    break;
                }
            }
        }
    }
}
