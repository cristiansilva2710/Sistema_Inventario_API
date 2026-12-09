<%@page import="java.util.List"%>
<%@page import="com.inventario.modelo.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Inventario - JSP</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f6f9; }
        .contenedor { max-width: 850px; margin: auto; background: #fff; padding: 25px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h1 { color: #1e3a8a; }
        .alerta { padding: 12px; background-color: #dbeafe; color: #1e40af; border-radius: 4px; margin-bottom: 18px; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #1e3a8a; color: white; }
        tr:nth-child(even) { background-color: #f9fafb; }
        .enlace { display: inline-block; margin-top: 20px; padding: 10px 15px; background: #1e3a8a; color: #fff; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="contenedor">
        <h1>Inventario Registrado (Vista JSP)</h1>

        <%
            String mensaje = (String) request.getAttribute("mensaje");
            if (mensaje != null) {
        %>
            <div class="alerta"><%= mensaje %></div>
        <%
            }
        %>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Código</th>
                    <th>Nombre</th>
                    <th>Categoría</th>
                    <th>Cantidad</th>
                    <th>Precio Unitario</th>
                    <th>Valor Total</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
                    if (productos != null && !productos.isEmpty()) {
                        for (Producto p : productos) {
                            double total = p.getCantidad() * p.getPrecioUnitario();
                %>
                <tr>
                    <td><%= p.getId() %></td>
                    <td><%= p.getCodigo() %></td>
                    <td><%= p.getNombre() %></td>
                    <td><%= p.getCategoria() %></td>
                    <td><%= p.getCantidad() %></td>
                    <td>$ <%= String.format("%,.2f", p.getPrecioUnitario()) %></td>
                    <td>$ <%= String.format("%,.2f", total) %></td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="7">No se encontraron productos registrados.</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>

        <a href="index.html" class="enlace">← Volver al Formulario</a>
    </div>
</body>
</html>
