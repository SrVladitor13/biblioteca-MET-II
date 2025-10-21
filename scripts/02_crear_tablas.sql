-- Script para crear las tablas del sistema de biblioteca

USE biblioteca_db;

-- Tabla de Libros
CREATE TABLE IF NOT EXISTS libro (
    isbn VARCHAR(13) PRIMARY KEY,
    autor VARCHAR(200) NOT NULL,
    titulo VARCHAR(300) NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE',
    CONSTRAINT chk_estado_libro CHECK (estado IN ('DISPONIBLE', 'PRESTADO'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de Socios
CREATE TABLE IF NOT EXISTS socio (
    nro_socio BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    dni VARCHAR(8) NOT NULL UNIQUE,
    email VARCHAR(100),
    telefono VARCHAR(20),
    CONSTRAINT chk_dni_formato CHECK (dni REGEXP '^[0-9]{7,8}$')
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabla de Préstamos
CREATE TABLE IF NOT EXISTS prestamo (
    id_prestamo BIGINT AUTO_INCREMENT PRIMARY KEY,
    isbn_libro VARCHAR(13) NOT NULL,
    nro_socio BIGINT NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_devolucion DATE,
    estado_devolucion VARCHAR(20),
    multa DECIMAL(10, 2) DEFAULT 0.00,
    CONSTRAINT fk_prestamo_libro FOREIGN KEY (isbn_libro) REFERENCES libro(isbn) ON DELETE CASCADE,
    CONSTRAINT fk_prestamo_socio FOREIGN KEY (nro_socio) REFERENCES socio(nro_socio) ON DELETE CASCADE,
    CONSTRAINT chk_estado_devolucion CHECK (estado_devolucion IN ('BUENAS_CONDICIONES', 'CON_IMPERFECCIONES'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Índices
CREATE INDEX idx_libro_titulo ON libro(titulo);
CREATE INDEX idx_libro_autor ON libro(autor);
CREATE INDEX idx_libro_estado ON libro(estado);
CREATE INDEX idx_socio_dni ON socio(dni);
CREATE INDEX idx_socio_nombre ON socio(nombre);
CREATE INDEX idx_prestamo_fecha_inicio ON prestamo(fecha_inicio);
CREATE INDEX idx_prestamo_fecha_devolucion ON prestamo(fecha_devolucion);
