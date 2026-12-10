CREATE DATABASE IF NOT EXISTS limabasics_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE limabasics_db;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255),
    rol VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255),
    categoria VARCHAR(100),
    precio INT,
    precio_anterior INT,
    imagen VARCHAR(500),
    etiqueta VARCHAR(100),
    clase_etiqueta VARCHAR(100),
    colores_str VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS carrito_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    producto_id BIGINT NOT NULL,
    cantidad INT,
    color VARCHAR(100),
    talla VARCHAR(20),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    FOREIGN KEY (producto_id) REFERENCES productos(id)
);

CREATE TABLE IF NOT EXISTS pedidos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    total DOUBLE,
    estado VARCHAR(50),
    fecha_creacion DATETIME,
    tipo_documento VARCHAR(50),
    numero_documento VARCHAR(50),
    nombres VARCHAR(255),
    apellidos VARCHAR(255),
    correo VARCHAR(255),
    celular VARCHAR(50),
    direccion VARCHAR(255),
    distrito VARCHAR(100),
    referencia VARCHAR(255),
    metodo_envio VARCHAR(100),
    costo_envio DOUBLE,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS detalles_pedido (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pedido_id BIGINT,
    producto_id BIGINT,
    cantidad INT,
    color VARCHAR(100),
    talla VARCHAR(20),
    subtotal DOUBLE,
    FOREIGN KEY (pedido_id) REFERENCES pedidos(id),
    FOREIGN KEY (producto_id) REFERENCES productos(id)
);