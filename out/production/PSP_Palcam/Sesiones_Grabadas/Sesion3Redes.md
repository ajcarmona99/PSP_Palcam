# Objetivo

La idea central es pasar de los servidores que llebamos haciendo es decir:

Aceptar -> atender al cliente completamente -> aceptar el siguiente

a:

Aceptar un cliente -> crear un trabajador(crear un cliente mediante hilos) -> volver a aceptar otro cliente

# Contenido

1) Servidor secuencial frente a un servidor concurrente.
2) Crear un trabajador por conexion.
3) Servicio de sumas con varias peticiones.

# ¿Porque vamos a crear un hilo por cliente?

En el servidor secuencial, el mismo hilo principal aceptaba una conexion y atendía sus peticiones.

Si ese cliente tardaba en terminar, el servidor todavía no podía pasar a atender al siguiente.

SERVIDOR SECUENCIAL

Hilo principal:

    aceptar cliente A
    atender al cliente A
    terminar cliente A

SERVIDOR CON UN HILO POR CONEXION

Hilo principal:

    aceptar cliente A -> Hilo A: atienda al cliente A
    aceptar cliente B -> Hilo B: atienda al cliente B
    aceptar cliente C -> Hilo C: atienda al cliente C

El hilo principal se concentra en aceptar conexiones.

Cada trabajador recibe el socket de un cliente y se encarga de su conversación.

Así, una espera del cliente A no obliga al hilo del cliente B a esperar también.

Esto permite concurrencia, pero no significa que todos los hilos estén ejecutándose físicamente al misma tiempo en cada instante.

# Ejercicio para casa

Realiza un servidor que pueda tener de manera simultanea un total de 50 conexiones.