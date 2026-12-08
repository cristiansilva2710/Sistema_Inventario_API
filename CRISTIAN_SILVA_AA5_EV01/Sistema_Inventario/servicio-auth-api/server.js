/**
 * Evidencia: GA7-220501096-AA5-EV01
 * Aprendiz: Cristian Duvan Silva Montenegro
 * Descripción: Servicio web RESTful para el registro e inicio de sesión de usuarios.
 */

// 1. Importación de módulos requeridos
const express = require('express'); // Framework para crear el servidor y gestionar rutas HTTP
const bcrypt = require('bcryptjs'); // Librería para encriptar y comparar contraseñas

// 2. Inicialización de la aplicación Express
const app = express();
const PORT = 3000;

// 3. Middleware para interpretar el cuerpo de las peticiones en formato JSON
app.use(express.json());

// 4. Base de datos simulada en memoria para almacenar los usuarios registrados
const usuariosRegistrados = [];

/**
 * RUTA 1: Registro de nuevos usuarios
 * Método: POST
 * Endpoint: /api/registro
 * Cuerpo esperado (JSON): { "usuario": "cristian", "contrasena": "123" }
 */
app.post('/api/registro', async (req, res) => {
    try {
        // Extraemos usuario y contraseña del cuerpo de la petición
        const { usuario, contrasena } = req.body;

        // Validamos que ambos campos hayan sido enviados
        if (!usuario || !contrasena) {
            return res.status(400).json({
                estado: 'error',
                mensaje: 'Debe proporcionar un usuario y una contraseña para el registro.'
            });
        }

        // Verificamos si el nombre de usuario ya existe en el arreglo
        const usuarioExiste = usuariosRegistrados.find(u => u.usuario === usuario);
        if (usuarioExiste) {
            return res.status(409).json({
                estado: 'error',
                mensaje: 'El nombre de usuario ya se encuentra registrado.'
            });
        }

        // Encriptamos la contraseña antes de guardarla (10 rondas de sal)
        const contrasenaEncriptada = await bcrypt.hash(contrasena, 10);

        // Creamos el objeto del nuevo usuario y lo almacenamos
        const nuevoUsuario = {
            id: usuariosRegistrados.length + 1,
            usuario: usuario,
            contrasena: contrasenaEncriptada
        };
        usuariosRegistrados.push(nuevoUsuario);

        // Respondemos con código 201 (Created) confirmando el registro exitoso
        return res.status(201).json({
            estado: 'exito',
            mensaje: 'Usuario registrado satisfactoriamente.',
            datos: {
                id: nuevoUsuario.id,
                usuario: nuevoUsuario.usuario
            }
        });

    } catch (error) {
        // Captura de errores inesperados del servidor
        return res.status(500).json({
            estado: 'error',
            mensaje: 'Error interno en el servidor al procesar el registro.'
        });
    }
});

/**
 * RUTA 2: Inicio de sesión (Autenticación)
 * Método: POST
 * Endpoint: /api/login
 * Cuerpo esperado (JSON): { "usuario": "cristian", "contrasena": "123" }
 */
app.post('/api/login', async (req, res) => {
    try {
        // Extraemos las credenciales enviadas por el cliente
        const { usuario, contrasena } = req.body;

        // Validamos que no lleguen campos vacíos
        if (!usuario || !contrasena) {
            return res.status(400).json({
                estado: 'error',
                mensaje: 'Error en la autenticación: debe ingresar usuario y contraseña.'
            });
        }

        // Buscamos el usuario en nuestra base de datos simulada
        const usuarioEncontrado = usuariosRegistrados.find(u => u.usuario === usuario);

        // Si el usuario no existe, devolvemos error de autenticación (401 Unauthorized)
        if (!usuarioEncontrado) {
            return res.status(401).json({
                estado: 'error',
                mensaje: 'Error en la autenticación: usuario o contraseña incorrectos.'
            });
        }

        // Comparamos la contraseña ingresada con el hash almacenado
        const contrasenaValida = await bcrypt.compare(contrasena, usuarioEncontrado.contrasena);

        // Si la contraseña no coincide, devolvemos error de autenticación
        if (!contrasenaValida) {
            return res.status(401).json({
                estado: 'error',
                mensaje: 'Error en la autenticación: usuario o contraseña incorrectos.'
            });
        }

        // Si usuario y contraseña coinciden, devolvemos mensaje de autenticación satisfactoria
        return res.status(200).json({
            estado: 'exito',
            mensaje: 'Autenticación satisfactoria.',
            usuario: usuarioEncontrado.usuario
        });

    } catch (error) {
        // Captura de errores inesperados del servidor
        return res.status(500).json({
            estado: 'error',
            mensaje: 'Error interno en el servidor durante la autenticación.'
        });
    }
});

// 5. Encendido del servidor en el puerto configurado
app.listen(PORT, () => {
    console.log(`Servidor de autenticación ejecutándose en http://localhost:${PORT}`);
});
