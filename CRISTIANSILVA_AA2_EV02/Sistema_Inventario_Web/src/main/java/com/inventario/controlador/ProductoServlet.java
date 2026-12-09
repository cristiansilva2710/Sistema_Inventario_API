package com.inventario.controlador;

import com.inventario.modelo.Producto;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet Controlador para la gestión de productos del Sistema de Inventario.
 * Implementa métodos GET y POST según lineamientos GA7-220501096-AA2-EV02.
 */
@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    private static final List<Producto> listaProductos = new ArrayList<>();
    private static int contadorId = 1;

    @Override
    public void init() throws ServletException {
        super.init();
        if (listaProductos.isEmpty()) {
            listaProductos.add(new Producto(contadorId++, "INV-001", "Teclado Mecánico RGB", "Periféricos", 15, 185000.0));
            listaProductos.add(new Producto(contadorId++, "INV-002", "Monitor 24 Pulgadas IPS", "Pantallas", 8, 620000.0));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String filtro = request.getParameter("filtro");
        List<Producto> resultado = new ArrayList<>();

        if (filtro != null && !filtro.trim().isEmpty()) {
            String busqueda = filtro.toLowerCase();
            for (Producto p : listaProductos) {
                if (p.getNombre().toLowerCase().contains(busqueda) ||
                    p.getCodigo().toLowerCase().contains(busqueda)) {
                    resultado.add(p);
                }
            }
            request.setAttribute("mensaje", "Resultados filtrados para: " + filtro);
        } else {
            resultado = listaProductos;
        }

        request.setAttribute("productos", resultado);
        request.getRequestDispatcher("listarProductos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");

        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        int cantidad = Integer.parseInt(request.getParameter("cantidad"));
        double precio = Double.parseDouble(request.getParameter("precio"));

        Producto nuevoProducto = new Producto(
                contadorId++,
                codigo,
                nombre,
                categoria,
                cantidad,
                precio
        );

        listaProductos.add(nuevoProducto);

        request.setAttribute("mensaje", "Producto '" + nombre + "' registrado exitosamente mediante POST.");
        request.setAttribute("productos", listaProductos);
        request.getRequestDispatcher("listarProductos.jsp").forward(request, response);
    }
}
