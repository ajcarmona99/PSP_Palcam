# Examen

El examen se agrupa en tres bloques grandes:

1) Procesos: PID, argurmentos, ProcessBuilder, proceso padre e hijo
2) Hilos y concurrencia: Thread, synchronized, sleep, join, wait, noityAll, interrupt
y productos-consumidos.
3) Comunicaciones en red: cliente-servidor TCP y HTTP.

# Procesos

* *Process.* Representa un proceso lanzado.
* *pid().* Identifica un proceso.
* *args[0].* Primer argumento recibido.
* *ProcessBuilder.* Configura el comando.
* *start.* Lanza el proceso.
* *waitFor().* Espera a que termine.
* *getInputStream().* Lee la salida estándar del hijo.
* *System.exit(0).* Finalización correcta.
* *Estado listo.* Un proceso que esta esperando su turno en la CPU.

# Hilos y productor-consumidor

## wait() y notifyAll()

```java
// Hilo que espera
synchronized(monitor){
    while(!disponible){
        monitor.wait();
        }
}
        
// Hilo que avisa
synchronized(monitor){
    disponible = true;
    monitor.notifyAll();
}
```

En este fragmento, monitor es un objeto compartido y disponible es una variable
booleana compartida.

## interrupt()

```java
trabajador.interrupt();
```

## offer() con una cola llena:

```java
ArrayBlockingQueue<Integer> cola = new ArrayBlockingQueue<>(1);
cola.offer(10);

System.out.println(cola.offer(20)); //false
```

* *start.* Inicia un hilo nuevo.
* *run.* Ejecuta el método directamente si llama de forma normal.
* *sleep(500).* Pausa el hilo actual durante aproximadamente 500 ms.
* *join().* Espera a que termine otro hilo.
* *synchronized.* Protege una seccion crítica.
* *wait().* Espera liberando el monitor.
* *notifyAll().* Despierta a los hilos que esperan en el mismo monitor.
* *interrupt().* Solicita la interrupción.
* *offer().* Intenta insertar un dato sin bloquearse.
* *put().* Inserta un dato, esperando si la cola está llena.
* *take().* Retira un dato, esperando si la cola esta vacía.
* *getInputStream().* Permite al padre lleer la salida del hijo.
* *getOutputStream().* Permite al padre escribir en la entrada del hijo.

# Cliente-servidor TCP

* *ServerSocket(5000).* Escucha conexiones.
* *accept().* Acepta una conexión y devuelve un socket.
* *Socket.* Permite la comunicación entre cliente y servidor.
* *127.0.0.1.* Dirección del propio equipo.
* *5000.* Puerto del servicio.
* *println().* Envía un mensaje con salto de línea.
* *readLine().* Lee un mensaje por línea.
* *while.* Permite recibir varias peticiones.
* *trabajador.start().* Atiende al cliente en otro hilo.
* *r7.* Identificador de la petición.

# Servidor HTTP

* *HTTP.* Protocolo de peticiones y respuestas.
* *GET.* Método habitual para abrir una URL.
* *200.* Petición correcta.
* *400.* Petición incorrecta.
* *404.* Recurso no encontrado.
* *500.* Error interno del servidor.
* *?.* Inicio de la consulta
* *nombre.* Nombre del parámetro.
* *Ana.* Valor del parámetro.
* *Body.* Cuerpo de la respuesta.

http://127.0.0.1:8081/saludo?nombre=Ana


