# Servicio Web de Registro e Inicio de Sesión (GA7-220501096-AA5-EV01)

API REST desarrollada en Node.js y Express para gestionar el registro y la autenticación de usuarios.

## Instalación y Ejecución
1. Instalar dependencias:
   ```bash
   npm install
   ```
2. Iniciar el servidor:
   ```bash
   npm start
   ```

## Endpoints Disponibles
- **POST** `/api/registro`: Registra un nuevo usuario (`{"usuario": "...", "contrasena": "..."}`).
- **POST** `/api/login`: Valida credenciales y retorna `"Autenticación satisfactoria."` o `"Error en la autenticación"`.
