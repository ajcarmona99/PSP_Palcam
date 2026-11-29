# Contenidos

1) Repaso: cliente, servidor, socket y protocolo.
2) Enviar varias frases desde una misma conexión.
3) Servidor se sumas con un máximo de cinco peticiones.

Vamos a trabajar con dos programas , que en realidad podemos verlo como 
procesos: un cliente que es el que hace peticiones y un servidor que es el que
responde.

El servidor abre un puerto y siempre espera una conexion. El cliente se conecta a ese pierto.
Una conectados, ambos pueden escribir y leer mediante sockets.

* ServerSocket: sirve para aceptar conexion.
* Socket: Es que devuelve accept con true y sirve para intercambiar datos con ese cliente.

El protocolo que utilizamos durante estas conexiones en es TCP, transporta una sencuencia de 1 y 0.
Nosotros represantar cada mensaje como texto UTF-8 terminando con un salto linea.

Así, el receptos puede utilizar readLine() para saber donde acaba el mensaje.

* Direccion -> 127.0.0.1
* Puerto -> 5002
* Codificación -> UTF-8
* Separación de mensajes -> Una linea por mensaje.

Una conexión persistente significa que no abrimos un socket nuevo para cada petición. Reutilizamos el que ya tenemos
creado.

# Ejercicio para casa

Añade a este servidor o partiendo del codigo de este servidor, implementa SUMA, RESTA y multiplica.