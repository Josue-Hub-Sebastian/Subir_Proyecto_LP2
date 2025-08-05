use aplicacionweb;

-- Tabla de tipos de habitación
CREATE TABLE IF NOT EXISTS tipo_habitacion (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT
);

-- Tabla de habitaciones
CREATE TABLE IF NOT EXISTS habitacion (
    id_hab BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    fecha_registro DATE NOT NULL,
    precio_dia DECIMAL(10, 2) NOT NULL,
    max_personas INT NOT NULL,
    cantidad_noches INT NOT NULL,

    tipo_id BIGINT,
    FOREIGN KEY (tipo_id) REFERENCES tipo_habitacion(id)
);

-- Insertar tipos de habitación
INSERT INTO tipo_habitacion(nombre, descripcion) VALUES
('Simple', 'Cama individual, baño privado'),
('Doble', 'Cama doble, baño privado'),
('Suite', 'Cama king, sala, baño privado y jacuzzi');

-- Insertar habitaciones
INSERT INTO habitacion(nombre, fecha_registro, precio_dia, max_personas, cantidad_noches, tipo_id) VALUES
('101', CURDATE(), 150.00, 1, 3, 1),
('102', CURDATE(), 250.00, 2, 2, 2),-- prueba pero no borrar
('201', CURDATE(), 400.00, 4, 5, 3);-- ojo wbn aqui ya esta la 201 no la cagues xd

-- Tabla de reservas (olvide el total ya lo puse xdddd)
CREATE TABLE IF NOT EXISTS reserva (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_entrada DATE NOT NULL,
    fecha_salida DATE NOT NULL,
    numero_personas INT NOT NULL,
    total DECIMAL(10, 2) NOT NULL,
 -- aqui podrias añadir los servicios y ya solo lo pones en la entidad de java 
    usuario_id BIGINT,
    habitacion_id BIGINT,

    FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    FOREIGN KEY (habitacion_id) REFERENCES habitacion(id_hab)
);

-- agregar img a la tabla 
	ALTER TABLE habitacion ADD imagen VARCHAR(255);
    
-- enlazar img p 
UPDATE habitacion SET imagen = 'habitacion101.jpg' WHERE id_hab = 1;
UPDATE habitacion SET imagen = 'habitacion102.jpg' WHERE id_hab = 2;
UPDATE habitacion SET imagen = 'habitacion103.jpg' WHERE id_hab = 3;
 --
 
 -- insert 2 piso
INSERT INTO habitacion(nombre, fecha_registro, precio_dia, max_personas, cantidad_noches, tipo_id, imagen) VALUES
('202', CURDATE(), 250.00, 2, 3, 2, 'habitacion202.jpg'),  -- Doble
('203', CURDATE(), 400.00, 4, 3, 3, 'habitacion203.jpg'),  -- Suite
('204', CURDATE(), 250.00, 2, 3, 2, 'habitacion204.jpg'),  -- Doble
('205', CURDATE(), 150.00, 1, 3, 1, 'habitacion205.jpg');  -- Simple

-- 3 piso
INSERT INTO habitacion(nombre, fecha_registro, precio_dia, max_personas, cantidad_noches, tipo_id, imagen) VALUES
('301', CURDATE(), 150.00, 1, 3, 1, 'habitacion301.jpg'),  -- Simple
('302', CURDATE(), 250.00, 2, 3, 2, 'habitacion302.jpg'),  -- Doble
('303', CURDATE(), 400.00, 4, 3, 3, 'habitacion303.jpg'),  -- Suite
('304', CURDATE(), 250.00, 2, 3, 2, 'habitacion304.jpg'),  -- Doble
('305', CURDATE(), 150.00, 1, 3, 1, 'habitacion305.jpg');  -- Simple

-- cuarto piso
INSERT INTO habitacion(nombre, fecha_registro, precio_dia, max_personas, cantidad_noches, tipo_id, imagen) VALUES
('401', CURDATE(), 250.00, 2, 3, 2, 'habitacion401.jpg'),  -- Doble
('402', CURDATE(), 400.00, 4, 3, 3, 'habitacion402.jpg'),  -- Suite
('403', CURDATE(), 150.00, 1, 3, 1, 'habitacion403.jpg'),  -- Simple
('404', CURDATE(), 400.00, 4, 3, 3, 'habitacion404.jpg'),  -- Suite
('405', CURDATE(), 250.00, 2, 3, 2, 'habitacion405.jpg');  -- Doble

-- 5 piso
INSERT INTO habitacion(nombre, fecha_registro, precio_dia, max_personas, cantidad_noches, tipo_id, imagen) VALUES
('501', CURDATE(), 400.00, 4, 3, 3, 'habitacion501.jpg'),  -- Suite
('502', CURDATE(), 250.00, 2, 3, 2, 'habitacion502.jpg'),  -- Doble
('503', CURDATE(), 150.00, 1, 3, 1, 'habitacion503.jpg'),  -- Simple
('504', CURDATE(), 250.00, 2, 3, 2, 'habitacion504.jpg'),  -- Doble
('505', CURDATE(), 400.00, 4, 3, 3, 'habitacion505.jpg');  -- Suite




