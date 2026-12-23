# Contenido

* Atender varias peticiones a un servidor de protocolo HTTP(sesion anterior) mediante
un pool de hilos.
* Distinguir una respuesta HTTP de un timeout.
* Crear una sonda que compruebe si el servicio responde.

## ¿Que pasá si el servidor está ocupado?

Nuestro servidor ya responde HTTP. Hoy vamos a simular una petición que necesita tres segundos de trabajo.
¿Podrá responder otro cliente mientras tanto? ¿ Qué verá uncliente que solo quiere esperar un segundo?

Cliente A -> GET /lento -> trabajador ocupado 3 segundos.

Cliente B -> GET /salud -> ¿puede responder antes?

## Recapitulación

***¿Qué aporta el pool?***

Permite atender varias peticiones solapadas. Esto no hace crear un servidor de tipo concurrente, que al igual
que vimos en unidades didacticas anteriores, hace un servicio multiusuario y por tanto también un servicio más 
rápido.

***¿Timeout equivale a HTTP 500?***

NO. Esto puede hacer que hayamos recibido otra respuesta HTTP. En el caso del ejercicio, ha saltado una excepcion
y por tanto no significa que tengamos un codigo HTTP de 500.

***¿Qué demuestra una sonda?***

El resultado de sus consultas en los momentos observados.

## Ejercicio para casa

En este servidor, añadid un modo mantenimiento al servidor. En ese modo, /salud responderá un HTTP 5003 con 
EN MANTENIMIENTO. La sonda debe mostrar ese código, diferenciándolo de un servidor detenido.

