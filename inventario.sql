CREATE DATABASE IF NOT EXISTS inventario_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE inventario_db;

CREATE TABLE IF NOT EXISTS productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    cantidad INT NOT NULL CHECK (cantidad >= 0),
    precio DECIMAL(12,2) NOT NULL CHECK (precio >= 0),
    creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO productos(nombre, cantidad, precio) VALUES
('Teclado', 15, 45000.00),
('Mouse', 20, 28000.00);
