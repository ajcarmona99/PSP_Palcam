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