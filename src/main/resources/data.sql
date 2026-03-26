CREATE TABLE producto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion VARCHAR(255),
    precio DOUBLE,
    stock INT
);
INSERT INTO producto (nombre, descripcion, precio, stock) VALUES ('Teclado', 'Teclado mecánico RGB', 49.99, 15);
INSERT INTO producto (nombre, descripcion, precio, stock) VALUES ('Mouse', 'Mouse gamer con DPI ajustable', 29.99, 25);
INSERT INTO producto (nombre, descripcion, precio, stock) VALUES ('Monitor', 'Monitor 24 pulgadas Full HD', 149.99, 10);
INSERT INTO producto (nombre, descripcion, precio, stock) VALUES ('Auriculares', 'Auriculares con cancelación de ruido', 79.99, 20);
INSERT INTO producto (nombre, descripcion, precio, stock) VALUES ('Micrófono', 'Micrófono USB condensador', 59.99, 8);
