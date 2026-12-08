# Sistema de Gestión de Inventario – GA7-220501096-AA5-EV03

**Aprendiz:** Cristian Duvan Silva Montenegro  
**Programa:** Análisis y Desarrollo de Software (SENA)  
**Evidencia:** GA7-220501096-AA5-EV03 – Diseño y desarrollo de servicios web – proyecto

## Estructura del Proyecto
- `database/`: Script SQL (`inventario.sql`) para la base de datos `inventario_db` en MySQL 8.
- `desktop/`: Módulo de escritorio en Java Swing con conexión JDBC.
- `web/`: Servicios Web API RESTful (`/api/v1/productos` y `/api/productos`) implementados con Jakarta Servlets, JDBC y Gson, además de interfaz cliente web.
- `mobile/`: Cliente Android Java que consume los servicios web mediante peticiones HTTP.
- `docs/`: Documentación técnica completa de los endpoints, contratos JSON, códigos de estado y pruebas de la API REST.

## Requisitos Técnicos
- JDK 17 o superior
- Apache Maven 3.8+
- MySQL 8.0+ y MySQL Connector/J
- Apache Tomcat 10.1+ (Jakarta EE 10)
- Git

## Puesta en Marcha
1. Ejecutar `database/inventario.sql` en su servidor MySQL.
2. Configurar las variables de entorno `DB_URL`, `DB_USER` y `DB_PASSWORD` (o ajustar `ConexionDB.java`).
3. Compilar el proyecto web con `mvn clean package` dentro de `web/` y desplegar el archivo `.war` en Tomcat 10.1.
4. Consultar la documentación de endpoints en `docs/Documentacion_API_REST.md`.
