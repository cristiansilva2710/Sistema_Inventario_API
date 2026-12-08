# Documentación Técnica de Servicios Web (API REST)
**Proyecto:** Sistema de Gestión de Inventario  
**Evidencia:** GA7-220501096-AA5-EV03 – Diseño y desarrollo de servicios web – proyecto  
**Aprendiz:** Cristian Duvan Silva Montenegro  

---

## 1. Información General
- **Arquitectura:** RESTful sobre HTTP/1.1
- **URL Base (Local):** `http://localhost:8080/InventarioWeb/api/v1`
- **Formato de Intercambio:** `application/json; charset=UTF-8`
- **Base de Datos:** MySQL (`inventario_db`, tabla `productos`)

---

## 2. Catálogo de Servicios (Endpoints)

### 2.1. Listar todos los productos
- **Método:** `GET`
- **Ruta:** `/productos`
- **Descripción:** Obtiene el listado completo de productos registrados en el inventario.
- **Parámetros:** Ninguno.
- **Respuesta Exitosa (`200 OK`):**
```json
[
  {
    "id": 1,
    "nombre": "Teclado",
    "cantidad": 15,
    "precio": 45000.00,
    "creadoEn": "2026-12-08 10:15:00.0"
  },
  {
    "id": 2,
    "nombre": "Mouse",
    "cantidad": 20,
    "precio": 28000.00,
    "creadoEn": "2026-12-08 10:15:00.0"
  }
]
```

---

### 2.2. Consultar producto por ID
- **Método:** `GET`
- **Ruta:** `/productos/{id}`
- **Descripción:** Consulta el detalle de un producto específico mediante su identificador numérico.
- **Parámetros de Ruta:**
  - `id` (integer, requerido): Identificador único del producto.
- **Respuesta Exitosa (`200 OK`):**
```json
{
  "id": 1,
  "nombre": "Teclado",
  "cantidad": 15,
  "precio": 45000.00,
  "creadoEn": "2026-12-08 10:15:00.0"
}
```
- **Respuestas de Error:**
  - `400 Bad Request`: `{"error": "El ID del producto debe ser un número entero válido", "status": 400}`
  - `404 Not Found`: `{"error": "Producto con ID 99 no encontrado", "status": 404}`

---

### 2.3. Registrar un nuevo producto
- **Método:** `POST`
- **Ruta:** `/productos`
- **Descripción:** Crea un nuevo registro de producto en la base de datos.
- **Cabeceras:** `Content-Type: application/json`
- **Cuerpo de Solicitud (Request Body):**
```json
{
  "nombre": "Monitor 24 pulgadas",
  "cantidad": 8,
  "precio": 620000.00
}
```
- **Validaciones:**
  - `nombre`: Obligatorio, texto de máximo 120 caracteres.
  - `cantidad`: Entero mayor o igual a `0`.
  - `precio`: Decimal mayor o igual a `0`.
- **Respuesta Exitosa (`201 Created`):**
```json
{
  "mensaje": "Producto registrado exitosamente",
  "producto": {
    "id": 3,
    "nombre": "Monitor 24 pulgadas",
    "cantidad": 8,
    "precio": 620000.00
  }
}
```
- **Respuesta de Error (`400 Bad Request`):**
```json
{
  "error": "El campo 'nombre' es obligatorio",
  "status": 400
}
```

---

### 2.4. Actualizar un producto existente
- **Método:** `PUT`
- **Ruta:** `/productos/{id}`
- **Descripción:** Modifica los datos de un producto existente según su ID.
- **Parámetros de Ruta:** `id` (integer, requerido).
- **Cuerpo de Solicitud (Request Body):**
```json
{
  "nombre": "Monitor 24 pulgadas IPS",
  "cantidad": 10,
  "precio": 650000.00
}
```
- **Respuesta Exitosa (`200 OK`):**
```json
{
  "mensaje": "Producto actualizado correctamente",
  "producto": {
    "id": 3,
    "nombre": "Monitor 24 pulgadas IPS",
    "cantidad": 10,
    "precio": 650000.00
  }
}
```
- **Respuestas de Error:**
  - `400 Bad Request`: ID ausente o datos inválidos.
  - `404 Not Found`: No existe un producto con el ID indicado.

---

### 2.5. Eliminar un producto
- **Método:** `DELETE`
- **Ruta:** `/productos/{id}`
- **Descripción:** Elimina permanentemente un producto del inventario.
- **Parámetros de Ruta:** `id` (integer, requerido).
- **Respuesta Exitosa (`200 OK`):**
```json
{
  "mensaje": "Producto eliminado correctamente",
  "id": 3
}
```
- **Respuestas de Error:**
  - `400 Bad Request`: ID ausente o no numérico.
  - `404 Not Found`: Producto no encontrado.

---

## 3. Ejemplos de Pruebas con cURL

```bash
# Listar productos
curl -X GET http://localhost:8080/InventarioWeb/api/v1/productos

# Crear producto
curl -X POST http://localhost:8080/InventarioWeb/api/v1/productos   -H "Content-Type: application/json"   -d '{"nombre":"Diadema USB","cantidad":12,"precio":85000.00}'

# Actualizar producto ID 1
curl -X PUT http://localhost:8080/InventarioWeb/api/v1/productos/1   -H "Content-Type: application/json"   -d '{"nombre":"Teclado Mecánico","cantidad":18,"precio":120000.00}'

# Eliminar producto ID 2
curl -X DELETE http://localhost:8080/InventarioWeb/api/v1/productos/2
```
