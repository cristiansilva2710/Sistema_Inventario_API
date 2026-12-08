# Aplicación móvil Android
La app Android consume la API REST del módulo web. No se recomienda conectar un APK directamente a MySQL: las credenciales quedarían expuestas dentro de la aplicación. La conexión JDBC se mantiene en el servidor y el móvil intercambia datos por HTTP/HTTPS.
Crear un proyecto Android (Java), agregar permiso INTERNET y copiar MainActivity.java en el paquete indicado. Cambiar API_URL por la dirección del servidor; para emulador Android, localhost del computador se alcanza normalmente con 10.0.2.2. En producción usar HTTPS y autenticación.
