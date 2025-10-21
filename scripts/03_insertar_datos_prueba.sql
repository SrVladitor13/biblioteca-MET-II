-- Script para insertar datos de prueba en el sistema de biblioteca

USE biblioteca_db;

-- Insertar libros de prueba
INSERT INTO libro (isbn, autor, titulo, estado) VALUES
('9780140449136', 'Miguel de Cervantes', 'Don Quijote de la Mancha', 'DISPONIBLE'),
('9780141439518', 'Jane Austen', 'Orgullo y Prejuicio', 'DISPONIBLE'),
('9780743273565', 'F. Scott Fitzgerald', 'El Gran Gatsby', 'DISPONIBLE'),
('9780451524935', 'George Orwell', '1984', 'DISPONIBLE'),
('9780060935467', 'Harper Lee', 'Matar un Ruiseñor', 'DISPONIBLE'),
('9780316769174', 'J.D. Salinger', 'El Guardián entre el Centeno', 'DISPONIBLE'),
('9780547928227', 'J.R.R. Tolkien', 'El Señor de los Anillos', 'DISPONIBLE'),
('9780439708180', 'J.K. Rowling', 'Harry Potter y la Piedra Filosofal', 'DISPONIBLE'),
('9780345391803', 'Douglas Adams', 'Guía del Autoestopista Galáctico', 'DISPONIBLE'),
('9780679783268', 'Gabriel García Márquez', 'Cien Años de Soledad', 'DISPONIBLE'),
('9788420412146', 'Julio Cortázar', 'Rayuela', 'DISPONIBLE'),
('9788437604947', 'Jorge Luis Borges', 'Ficciones', 'DISPONIBLE'),
('9788420674148', 'Isabel Allende', 'La Casa de los Espíritus', 'DISPONIBLE'),
('9788466331579', 'Carlos Ruiz Zafón', 'La Sombra del Viento', 'DISPONIBLE'),
('9788408043645', 'Paulo Coelho', 'El Alquimista', 'DISPONIBLE');

-- Insertar socios de prueba
INSERT INTO socio (nombre, dni, email, telefono) VALUES
('Juan Pérez', '12345678', 'juan.perez@email.com', '1145678901'),
('María González', '23456789', 'maria.gonzalez@email.com', '1156789012'),
('Carlos Rodríguez', '34567890', 'carlos.rodriguez@email.com', '1167890123'),
('Ana Martínez', '45678901', 'ana.martinez@email.com', '1178901234'),
('Luis Fernández', '56789012', 'luis.fernandez@email.com', '1189012345'),
('Laura Sánchez', '67890123', 'laura.sanchez@email.com', '1190123456'),
('Pedro López', '78901234', 'pedro.lopez@email.com', '1101234567'),
('Sofía Ramírez', '89012345', 'sofia.ramirez@email.com', '1112345678');

-- Insertar algunos préstamos de prueba (algunos activos, algunos devueltos)
INSERT INTO prestamo (isbn_libro, nro_socio, fecha_inicio, fecha_devolucion, estado_devolucion, multa) VALUES
('9780140449136', 1, '2025-01-15', '2025-02-01', 'BUENAS_CONDICIONES', 0.00),
('9780141439518', 2, '2025-01-20', '2025-02-05', 'CON_IMPERFECCIONES', 500.00),
('9780743273565', 3, '2025-02-01', NULL, NULL, 0.00),
('9780451524935', 4, '2025-02-10', NULL, NULL, 0.00);

-- Actualizar estado de libros prestados
UPDATE libro SET estado = 'PRESTADO' WHERE isbn IN ('9780743273565', '9780451524935');
