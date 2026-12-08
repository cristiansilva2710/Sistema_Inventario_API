package com.sena.inventario.api;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.sena.inventario.dao.ProductoDAO;
import com.sena.inventario.model.Producto;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet(urlPatterns = {"/api/v1/productos/*", "/api/productos/*"})
public class ProductoApiServlet extends HttpServlet {

    private final ProductoDAO dao = new ProductoDAO();
    private final Gson gson = new Gson();

    private void configurarCabeceras(HttpServletResponse resp) {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.setHeader("Access-Control-Allow-Origin", "*");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
    }

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) {
        configurarCabeceras(resp);
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        configurarCabeceras(resp);
        String pathInfo = req.getPathInfo();

        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write(gson.toJson(dao.listarTodos()));
            } else {
                int id = Integer.parseInt(pathInfo.substring(1));
                Producto producto = dao.buscarPorId(id);
                if (producto != null) {
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.getWriter().write(gson.toJson(producto));
                } else {
                    enviarError(resp, HttpServletResponse.SC_NOT_FOUND, "Producto con ID " + id + " no encontrado");
                }
            }
        } catch (NumberFormatException e) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "El ID del producto debe ser un número entero válido");
        } catch (SQLException e) {
            enviarError(resp, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en base de datos: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        configurarCabeceras(resp);
        try {
            Producto nuevo = leerCuerpoJson(req, Producto.class);
            String errorValidacion = validarProducto(nuevo);
            if (errorValidacion != null) {
                enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, errorValidacion);
                return;
            }

            int idGenerado = dao.insertar(nuevo);
            if (idGenerado > 0) {
                nuevo.setId(idGenerado);
                Map<String, Object> respuesta = new LinkedHashMap<>();
                respuesta.put("mensaje", "Producto registrado exitosamente");
                respuesta.put("producto", nuevo);
                resp.setStatus(HttpServletResponse.SC_CREATED);
                resp.getWriter().write(gson.toJson(respuesta));
            } else {
                enviarError(resp, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "No fue posible registrar el producto");
            }
        } catch (JsonSyntaxException e) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "Formato JSON inválido");
        } catch (SQLException e) {
            enviarError(resp, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en base de datos: " + e.getMessage());
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        configurarCabeceras(resp);
        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "Debe especificar el ID del producto en la URL (/api/v1/productos/{id})");
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            Producto actualizado = leerCuerpoJson(req, Producto.class);
            String errorValidacion = validarProducto(actualizado);
            if (errorValidacion != null) {
                enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, errorValidacion);
                return;
            }

            actualizado.setId(id);
            if (dao.actualizar(actualizado)) {
                Map<String, Object> respuesta = new LinkedHashMap<>();
                respuesta.put("mensaje", "Producto actualizado correctamente");
                respuesta.put("producto", actualizado);
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write(gson.toJson(respuesta));
            } else {
                enviarError(resp, HttpServletResponse.SC_NOT_FOUND, "No existe un producto con ID " + id);
            }
        } catch (NumberFormatException e) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "El ID del producto debe ser un número entero válido");
        } catch (JsonSyntaxException e) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "Formato JSON inválido");
        } catch (SQLException e) {
            enviarError(resp, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en base de datos: " + e.getMessage());
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        configurarCabeceras(resp);
        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "Debe especificar el ID del producto en la URL (/api/v1/productos/{id})");
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            if (dao.eliminar(id)) {
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().write(gson.toJson(Map.of("mensaje", "Producto eliminado correctamente", "id", id)));
            } else {
                enviarError(resp, HttpServletResponse.SC_NOT_FOUND, "Producto con ID " + id + " no encontrado");
            }
        } catch (NumberFormatException e) {
            enviarError(resp, HttpServletResponse.SC_BAD_REQUEST, "El ID del producto debe ser un número entero válido");
        } catch (SQLException e) {
            enviarError(resp, HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error en base de datos: " + e.getMessage());
        }
    }

    private String validarProducto(Producto p) {
        if (p == null) return "El cuerpo de la petición está vacío";
        if (p.getNombre() == null || p.getNombre().trim().isEmpty()) {
            return "El campo 'nombre' es obligatorio";
        }
        if (p.getNombre().trim().length() > 120) {
            return "El campo 'nombre' no puede superar 120 caracteres";
        }
        if (p.getCantidad() < 0) {
            return "El campo 'cantidad' debe ser mayor o igual a 0";
        }
        if (p.getPrecio() == null || p.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
            return "El campo 'precio' es obligatorio y debe ser mayor o igual a 0";
        }
        return null;
    }

    private void enviarError(HttpServletResponse resp, int estado, String mensaje) throws IOException {
        resp.setStatus(estado);
        resp.getWriter().write(gson.toJson(Map.of("error", mensaje, "status", estado)));
    }

    private <T> T leerCuerpoJson(HttpServletRequest req, Class<T> clase) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = req.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        return gson.fromJson(sb.toString(), clase);
    }
}
