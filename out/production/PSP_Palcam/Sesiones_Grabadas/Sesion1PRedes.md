# Contenidos

1) Crear un servidor HTTP que responde OK.
2) Un servidor que recibe un nombre y devuelve un saludo.
3) Un cliente Java que construye un servicio.

En sesiones anteriores donde estando utilizando sockets para poder enviar HOLA Ana y decidiamos
nosotros donde terminaba el mensaje. Hoy utilizaremos HTTP. 

http es el protocolo. 127.0.0.1 es nuestro propio equipo. 8081 es el puerto del servicio. /salud es la ruta que 
consultamos.

http://127.0.0.1:8081/salud

Navegador - GET /salud - Servidor HTTP -> Cliente.

# Ejercicio para casa

Añadir una ruta exacta /despedida que responda con estado 200 y cuerpo Hasta luego. Debe seguir devolviendo un 404 para
cualquier otra ruta desconocida. Probarla desde el navegador y el cliente.

Si la ruta es /saludo?nombre=Ana responda HOLA, ANA. Debe conservar la validacion y seguir respondiendo
400 cuando falte el nombre.

