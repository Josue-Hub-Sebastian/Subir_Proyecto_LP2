use AplicacionWeb;

CREATE TABLE tipo_servicio (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT,
    imagen_url TEXT
);

CREATE TABLE IF NOT EXISTS servicio (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10,2) NOT NULL,
    duracion INT NOT NULL COMMENT 'Duración en minutos',
    tipo_servicio_id BIGINT NOT NULL,

    FOREIGN KEY (tipo_servicio_id) REFERENCES tipo_servicio(id)
);

CREATE TABLE IF NOT EXISTS horario_servicio (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    hora_inicio TIME NOT NULL,
    hora_fin TIME NOT NULL,
    servicio_id BIGINT NOT NULL,
	estado VARCHAR(20) DEFAULT 'DISPONIBLE',
    
    FOREIGN KEY (servicio_id) REFERENCES servicio(id)
);

INSERT INTO tipo_servicio (nombre, descripcion, imagen_url) VALUES
('Servicios de atención y comodidad', 'Recepción, asistencia, personal multilingüe', 'https://www.educativo.net/xframework/files/entities/articulos/448/img.jpg'),
('Gastronomía', 'Restaurantes, bares, servicio a la habitación', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTn5heqTP6grrsr3o8I4x-zB-NeJ6TTMNvuJ7d9Tm-TJdhh_MZzQ7ClKMdNVYw3FrLzrQE&usqp=CAU'),
('Bienestar y ocio', 'Spa, gimnasio, piscina, actividades recreativas', 'https://expospa.wordpress.com/wp-content/uploads/2016/11/spa-toulouse-centre.jpg?w=533'),
('Servicios para negocios y eventos', 'Salas de reuniones, Wi-Fi, eventos', 'https://images.unsplash.com/photo-1551836022-d5d88e9218df'),
('Otros servicios exclusivos', 'Valet parking, traslados, guardería', 'https://static.vecteezy.com/system/resources/thumbnails/007/547/691/small/valet-parking-with-ticket-image-and-multiple-cars-on-public-car-park-in-flat-background-cartoon-illustration-vector.jpg');

-- 🛎️ Servicios de atención y comodidad (tipo_servicio_id = 1)
INSERT INTO servicio(nombre, descripcion, precio, duracion, tipo_servicio_id) VALUES
('Recepción 24/7 con personal multilingüe', 'Atención en recepción las 24 horas en varios idiomas', 1000.00, 0, 1),
('Asistencia personalizada para reservas', 'Ayuda para reservas y recomendaciones locales', 500.00, 0, 1);

-- 🍽️ Gastronomía (tipo_servicio_id = 2)
INSERT INTO servicio(nombre, descripcion, precio, duracion, tipo_servicio_id) VALUES
('Restaurante gourmet', 'Comida de autor con chefs reconocidos', 120.00, 90, 2),
('Servicio a la habitación 24h', 'Comidas y bebidas directamente a tu habitación', 35.00, 45, 2),
('Bar de cócteles y vinoteca', 'Selección de bebidas premium y vinos exclusivos', 50.00, 60, 2);

-- 💆 Bienestar y ocio (tipo_servicio_id = 3)
INSERT INTO servicio(nombre, descripcion, precio, duracion, tipo_servicio_id) VALUES
('Spa de lujo', 'Masajes, sauna, jacuzzi, tratamientos faciales', 200.00, 120, 3),
('Gimnasio equipado', 'Acceso al gimnasio con equipamiento moderno', 20.00, 60, 3),
('Piscina climatizada', 'Acceso a piscinas interiores y exteriores', 15.00, 60, 3),
('Clase de yoga', 'Sesiones guiadas de yoga para todos los niveles', 30.00, 45, 3),
('Clase de cocina', 'Aprende recetas locales con chefs profesionales', 80.00, 90, 3);

-- 💼 Servicios para negocios y eventos (tipo_servicio_id = 4)
INSERT INTO servicio(nombre, descripcion, precio, duracion, tipo_servicio_id) VALUES
('Sala de reuniones', 'Alquiler por hora de salas con proyector y Wi-Fi', 100.00, 60, 4),
('Centro de negocios', 'Acceso a computadoras, impresoras y servicios', 60.00, 60, 4),
('Salón para eventos', 'Espacio para conferencias o celebraciones', 500.00, 180, 4),
('Wi-Fi premium', 'Internet de alta velocidad para streaming y reuniones', 10.00, 1440, 4);

-- 🚗 Otros servicios exclusivos (tipo_servicio_id = 5)
INSERT INTO servicio(nombre, descripcion, precio, duracion, tipo_servicio_id) VALUES
('Valet parking', 'Estacionamiento privado con asistencia', 25.00, 1440, 5),
('Traslado en limusina', 'Servicio de transporte de lujo desde/hacia el aeropuerto', 150.00, 60, 5),
('Guardería infantil', 'Cuidado profesional para niños pequeños', 40.00, 120, 5);

-- Horarios en el otro script

CREATE TABLE IF NOT EXISTS reserva_servicio (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cantidad INT NOT NULL DEFAULT 1,
    precio_total DECIMAL(10,2) NOT NULL,

    horario_id BIGINT NOT NULL,
    reserva_id BIGINT NOT NULL,  -- 🔴 RELACIÓN DIRECTA A LA RESERVA DE HABITACIÓN

    FOREIGN KEY (horario_id) REFERENCES horario_servicio(id),
    FOREIGN KEY (reserva_id) REFERENCES reserva(id)  -- ✅ AQUÍ VA EL ENLACE
);

select * from horario_servicio hs
left join servicio s on s.id = hs.servicio_id
where s.id = 4 and hs.fecha = 2025-07-03;

select * from reserva_servicio;