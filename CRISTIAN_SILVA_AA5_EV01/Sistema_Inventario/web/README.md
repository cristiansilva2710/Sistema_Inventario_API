# Módulo web
La aplicación web debe ejecutarse en un servidor Jakarta Servlet compatible (por ejemplo, Tomcat 10.1) y utilizar el mismo esquema MySQL. El ejemplo implementa una API REST con JDBC para que la web y la app móvil consuman las mismas operaciones.

Configurar las variables de entorno DB_URL, DB_USER y DB_PASSWORD en el servidor. Copiar el conector MySQL Connector/J al classpath del proyecto y ajustar la versión de Jakarta Servlet a la del servidor.
