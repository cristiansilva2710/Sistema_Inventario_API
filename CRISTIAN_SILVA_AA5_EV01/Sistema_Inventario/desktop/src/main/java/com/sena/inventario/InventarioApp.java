package com.sena.inventario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;

public class InventarioApp extends JFrame {
    private final ProductoDAO dao = new ProductoDAO();
    private final JTextField id = new JTextField(5);
    private final JTextField nombre = new JTextField(14);
    private final JTextField cantidad = new JTextField(6);
    private final JTextField precio = new JTextField(8);
    private final DefaultTableModel modelo = new DefaultTableModel(
        new Object[]{"ID", "Nombre", "Cantidad", "Precio"}, 0);
    private final JTable tabla = new JTable(modelo);

    public InventarioApp() {
        super("Sistema de inventario - Escritorio");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 420);
        setLocationRelativeTo(null);
        JPanel formulario = new JPanel(new FlowLayout());
        formulario.add(new JLabel("ID (para editar/eliminar):")); formulario.add(id);
        formulario.add(new JLabel("Nombre:")); formulario.add(nombre);
        formulario.add(new JLabel("Cantidad:")); formulario.add(cantidad);
        formulario.add(new JLabel("Precio:")); formulario.add(precio);
        JButton crear = new JButton("Crear");
        JButton actualizar = new JButton("Actualizar");
        JButton eliminar = new JButton("Eliminar");
        JButton listar = new JButton("Consultar");
        crear.addActionListener(e -> ejecutar(() -> {
            validar();
            dao.crear(new Producto(0, nombre.getText().trim(),
                Integer.parseInt(cantidad.getText()), new BigDecimal(precio.getText())));
        }));
        actualizar.addActionListener(e -> ejecutar(() -> {
            validar();
            if (!dao.actualizar(new Producto(Integer.parseInt(id.getText()),
                nombre.getText().trim(), Integer.parseInt(cantidad.getText()),
                new BigDecimal(precio.getText())))) throw new Exception("No existe ese ID.");
        }));
        eliminar.addActionListener(e -> ejecutar(() -> {
            if (!dao.eliminar(Integer.parseInt(id.getText()))) throw new Exception("No existe ese ID.");
        }));
        listar.addActionListener(e -> cargar());
        formulario.add(crear); formulario.add(actualizar); formulario.add(eliminar); formulario.add(listar);
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        cargar();
    }

    private void validar() {
        if (nombre.getText().trim().isEmpty()) throw new IllegalArgumentException("El nombre es obligatorio.");
        if (Integer.parseInt(cantidad.getText()) < 0) throw new IllegalArgumentException("Cantidad no puede ser negativa.");
        if (new BigDecimal(precio.getText()).signum() < 0) throw new IllegalArgumentException("Precio no puede ser negativo.");
    }
    private void ejecutar(Operacion op) {
        try { op.ejecutar(); limpiar(); cargar(); JOptionPane.showMessageDialog(this, "Operación realizada."); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
    }
    private void cargar() {
        try {
            modelo.setRowCount(0);
            for (Producto p : dao.listar()) modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getCantidad(), p.getPrecio()});
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }
    private void limpiar() { id.setText(""); nombre.setText(""); cantidad.setText(""); precio.setText(""); }
    @FunctionalInterface private interface Operacion { void ejecutar() throws Exception; }
    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new InventarioApp().setVisible(true)); }
}
