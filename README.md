Este ejemplo modela una app de notificaciones donde eliges tipo de mensaje (orden, seguridad, marketing) y canal (email, SMS, push) sin acoplar todo entre sí.
Se usó Bridge para separar el “qué se notifica” (tipos de notificación) del “cómo se envía” (canales), así puedes combinar ambos sin crear muchas clases rígidas.
Se usó Adapter para conectar cada proveedor externo (Twilio, SendGrid, Firebase) a una interfaz común, porque cada SDK habla distinto y la app necesita tratarlos de forma uniforme.

