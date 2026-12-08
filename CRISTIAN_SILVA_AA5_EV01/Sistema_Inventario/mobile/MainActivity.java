package com.sena.inventario;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    // Emulador Android: 10.0.2.2 apunta al equipo anfitrión.
    private static final String API_URL = "http://10.0.2.2:8080/InventarioWeb/api/productos";
    private EditText nombre, cantidad, precio, id;
    private TextView resultado;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        id = campo("ID (vacío para crear)");
        nombre = campo("Nombre");
        cantidad = campo("Cantidad");
        precio = campo("Precio");
        Button crear = new Button(this); crear.setText("Crear");
        Button actualizar = new Button(this); actualizar.setText("Actualizar");
        Button consultar = new Button(this); consultar.setText("Consultar");
        Button eliminar = new Button(this); eliminar.setText("Eliminar");
        resultado = new TextView(this);
        layout.addView(id); layout.addView(nombre); layout.addView(cantidad);
        layout.addView(precio); layout.addView(crear); layout.addView(actualizar);
        layout.addView(consultar); layout.addView(eliminar); layout.addView(resultado);
        setContentView(layout);
        crear.setOnClickListener(v -> enviar("POST", false));
        actualizar.setOnClickListener(v -> enviar("PUT", true));
        consultar.setOnClickListener(v -> consultar());
        eliminar.setOnClickListener(v -> eliminar());
    }

    private EditText campo(String pista) {
        EditText e = new EditText(this); e.setHint(pista); return e;
    }
    private void enviar(String metodo, boolean editar) {
        String datos = "nombre="+codificar(nombre.getText().toString())+
            "&cantidad="+codificar(cantidad.getText().toString())+
            "&precio="+codificar(precio.getText().toString());
        if (editar) datos += "&id="+codificar(id.getText().toString());
        ejecutar(metodo, datos, "application/x-www-form-urlencoded");
    }
    private void consultar() { ejecutar("GET", null, null); }
    private void eliminar() {
        String url = API_URL + "?id=" + codificar(id.getText().toString());
        new Thread(() -> solicitud(url, "DELETE", null, null)).start();
    }
    private void ejecutar(String metodo, String datos, String tipo) {
        new Thread(() -> solicitud(API_URL, metodo, datos, tipo)).start();
    }
    private void solicitud(String direccion, String metodo, String datos, String tipo) {
        HttpURLConnection c = null;
        try {
            c = (HttpURLConnection) new URL(direccion).openConnection();
            c.setRequestMethod(metodo); c.setConnectTimeout(8000); c.setReadTimeout(8000);
            if (datos != null) {
                c.setDoOutput(true); c.setRequestProperty("Content-Type", tipo);
                try (OutputStream out = c.getOutputStream()) {
                    out.write(datos.getBytes(StandardCharsets.UTF_8));
                }
            }
            int codigo = c.getResponseCode();
            InputStream in = codigo < 400 ? c.getInputStream() : c.getErrorStream();
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            if (in != null) { in.transferTo(buffer); in.close(); }
            String respuesta = new String(buffer.toByteArray(), StandardCharsets.UTF_8);
            runOnUiThread(() -> resultado.setText("HTTP " + codigo + "\n" + respuesta));
        } catch (Exception e) {
            runOnUiThread(() -> resultado.setText("Error de conexión: " + e.getMessage()));
        } finally { if (c != null) c.disconnect(); }
    }
    private String codificar(String valor) {
        try { return URLEncoder.encode(valor, "UTF-8"); }
        catch (Exception e) { return ""; }
    }
}
