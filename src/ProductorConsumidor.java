import java.util.concurrent.ArrayBlockingQueue;

public class ProductorConsumidor {
    // Cola compartida con capacidad para un total de dos elementos
    static ArrayBlockingQueue<Integer> cola = new ArrayBlockingQueue<>(2);

    static int contador = 0;

    // Protegeemos el contador compartido
    public static synchronized void incrementar(){
        contador++;
    }

    public static void main(String[] args) throws InterruptedException{
        Thread productor = new Thread(() -> {
           try {
               for (int i = 1; i <= 5; i++){
                   // Introducimos un dato en la cola
                   cola.put(i);

                   incrementar();

                   System.out.println("Producido: " + i);

                   Thread.sleep(500);
               }
           }catch (InterruptedException e){
               Thread.currentThread().interrupt();
           }
        });

        Thread consumidor = new Thread(() -> {
           try {
               for (int i = 1; i <=5; i++){
                   // Retirar un dato de la cola
                   int dato = cola.take();

                   incrementar();

                   System.out.println("Consumido: " + dato);

                   Thread.sleep(500);
               }
           }catch (InterruptedException e){
               Thread.currentThread().interrupt();
           }
        });

        // Iniciamos los hilos
        productor.start();
        consumidor.start();

        // Esperamos a que terminen los hilos
        productor.join();
        consumidor.join();

        System.out.println("Contador final: " + contador);
    }
}
