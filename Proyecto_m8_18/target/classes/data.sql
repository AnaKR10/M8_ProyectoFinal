INSERT INTO trabajador(nombre,ap_paterno,ap_materno,turno,area, correo, contrasena) VALUES
('Juan',' Carlos','Bodoque','Maturino','Almacen','demo1@correo.com', 'contrasenia1'),
('Mario','Hernández','Salomon','Maturino','Almacen','demo2@correo.com', 'contrasenia2'),
('Laura','Martínez','Cisneros','Vespertino','Almacen','dem3@correo.com', 'contrasenia3'),
('Carlos','Ramírez','Zapata','Maturino','Mantenimento','dem4@correo.com', 'contrasenia4'),
('Ana','López','Alverez','Maturino','Mantenimento','dem5@correo.com', 'contrasenia5'),
('Pedro','Sánchez','Dolores','Maturino','Mantenimento','dem6@correo.com', 'contrasenia6'),
('Lucía','Torres','Farias','Vespertino','Mantenimento','dem7@correo.com', 'contrasenia7'),
('David','García','Indigo','Vespertino','Mantenimento','dem8@correo.com', 'contrasenia8'),
('Miguel','Díaz','Solano','Vespertino','Mantenimento','dem9@correo.com', 'contrasenia9'),
('Sofía','Romero','Alva','Maturino','Administracion','dem10@correo.com', 'contrasenia10'),
('Ricardo','Flores','Reyes','Maturino','Administracion','dem11@correo.com', 'contrasenia11'),
('Patricia','Vega','Escovedo','Maturino','Administracion','dem12@correo.com', 'contrasenia12'),
('Fernando','Castro', 'Lopez','Vespertino','Administracion','dem13@correo.com', 'contrasenia13'),
('Gabriela','Ruiz','Valencia','Vespertino','Administracion','dem14@correo.com', 'contrasenia14'),
('Luis','Mendoza','Martinez','Vespertino','Administracion','dem15@correo.com', 'contrasenia15');

INSERT INTO producto(nombre,empresa,stock,imagen) VALUES
('Producto 1','Empresa A',21,'imagen1.jpg'),
('Producto 2','Empresa A',43,'imagen2.png'),
('Producto 3','Empresa A',37,'imagen3.png'),
('Producto 4','Empresa A',32,'imagen4.png'),
('Producto 5','Empresa A',93,'imagen5.png'),
('Producto 6','Empresa A',86,'imagen6.png'),
('Producto 7','Empresa A',21,'imagen7.png'),
('Producto 8','Empresa A',27,'imagen8.png'),
('Producto 9','Empresa A',45,'imagen9.png'),
('Producto 10','Empresa A',21,'imagen1.jpg'),
('Producto 11','Empresa B',18,'imagen2.png'),
('Producto 12','Empresa B',68,'imagen3.png'),
('Producto 13','Empresa B',41,'imagen4.png'),
('Producto 14','Empresa B',79,'imagen5.png'),
('Producto 15','Empresa B',56,'imagen15.png'),
('Producto 16','Empresa B',59,'imagen16.png'),
('Producto 17','Empresa B',36,'imagen17.png'),
('Producto 18','Empresa B',73,'imagen18.png'),
('Producto 19','Empresa B',78,'imagen19.png'),
('Producto 20','Empresa B',46,'imagen20.png'),
('Producto 21','Empresa C',76,'imagen21.png'),
('Producto 22','Empresa C',49,'imagen22.png'),
('Producto 23','Empresa C',66,'imagen23.png'),
('Producto 24','Empresa C',33,'imagen24.png'),
('Producto 25','Empresa C',49,'imagen25.png'),
('Producto 26','Empresa C',46,'image26.png'),
('Producto 27','Empresa C',50,'imagen27.png'),
('Producto 28','Empresa C',46,'imagen28.png'),
('Producto 29','Empresa C',35,'imagen29.png'),
('Producto 30','Empresa C',62,'imagen30.png');

INSERT INTO solicitud(id_trabajador,fecha,urgente,preparado,entregada) VALUES
(4,'2025-01-24',false,false,false),
(5,'2025-01-25',true,false,false),
(6,'2025-01-26',false,true,false),
(7,'2025-01-27',true,true,false),
(8,'2025-01-28',false,true,true),
(9,'2025-01-29',false,false,false),
(10,'2025-01-30',true,false,false),
(11,'2025-01-31',false,true,false),
(12,'2025-02-01',false,false,false),
(13,'2025-02-02',true,false,false),
(14,'2025-02-03',false,false,false),
(15,'2025-02-04',true,false,false),
(4,'2025-02-05',false,true,false),
(6,'2025-02-06',true,true,false),
(8,'2025-02-07',false,false,false);


INSERT INTO solicitud_producto(id_detalle,id_solicitud,id_producto,cantidad) VALUES
-- solicitud 1 (3 productos)
(1,1,3,2),
(2,1,5,1),
(3,1,1,4),

-- solicitud 2 (1 producto)
(4,2,8,2),

-- solicitud 3 (2 productos)
(5,3,10,3),
(6,3,12,1),

-- solicitud 4 (4 productos)
(7,4,7,5),
(8,4,15,2),
(9,4,6,1),
(10,4,9,2),

-- solicitud 5 (1 producto)
(11,5,20,1),

-- solicitud 6 (3 productos)
(12,6,2,2),
(13,6,9,4),
(14,6,11,1),

-- solicitud 7 (2 productos)
(15,7,14,1),
(16,7,18,2),

-- solicitud 8 (5 productos)
(17,8,11,3),
(18,8,4,1),
(19,8,7,2),
(20,8,19,1),
(21,8,21,3),

-- solicitud 9 (1 producto)
(22,9,25,2),

-- solicitud 10 (2 productos)
(23,10,30,2),
(24,10,28,3),

-- solicitud 11 (4 productos)
(25,11,3,2),
(26,11,6,1),
(27,11,8,2),
(28,11,17,1),

-- solicitud 12 (1 producto)
(29,12,7,1),

-- solicitud 13 (3 productos)
(30,13,5,2),
(31,13,9,1),
(32,13,18,4),

-- solicitud 14 (2 productos)
(33,14,2,3),
(34,14,11,2),

-- solicitud 15 (5 productos)
(35,15,4,1),
(36,15,8,2),
(37,15,13,3),
(38,15,21,1),
(39,15,29,2);
