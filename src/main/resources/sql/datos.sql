-- =====================================================================
--  SGCHV · Datos de ejemplo (INSERT)
--  Correr DESPUÉS de esquema.sql, en SQL Developer / Database Actions.
--  El orden importa: usuarios, clientes, vehiculos (necesitan su cliente) y ordenes (necesitan su vehículo).
--  Sistemas/testigos: 1 = funciona / encendido. Daños y neumáticos: posición en su catálogo.
-- =====================================================================

-- USUARIOS (4)
INSERT INTO usuarios (usuario, contrasena, nombre, puesto, rol)
VALUES ('gerente', 'gerente123', 'Gerencia', 'Gerente', 'ADMIN');
INSERT INTO usuarios (usuario, contrasena, nombre, puesto, rol)
VALUES ('recepcion', 'recepcion123', 'Recepción', 'Recepcionista', 'ADMIN');
INSERT INTO usuarios (usuario, contrasena, nombre, puesto, rol)
VALUES ('mecanico1', 'mecanico123', 'Mecánico 1', 'Mecánico', 'MECANICO');
INSERT INTO usuarios (usuario, contrasena, nombre, puesto, rol)
VALUES ('mecanico2', 'mecanico123', 'Mecánico 2', 'Mecánico', 'MECANICO');

-- CLIENTES (10)
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0001', 'María Fernanda López Hernández', 'Av. Morelos 214, Col. Centro, Cuernavaca, Mor.', '62000', '777 123 4567', '777 987 6543', '04/10/2025');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0002', 'José Luis Ramírez Torres', 'Calle Galeana 58, Col. Lomas de la Selva, Cuernavaca, Mor.', '62270', '777 234 5678', '777 345 6789', '04/02/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0003', 'Ana Sofía Castillo Mendoza', 'Privada Los Pinos 12, Col. Civac, Jiutepec, Mor.', '62578', '777 456 7890', '777 567 8901', '04/06/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0004', 'Roberto Carlos Jiménez Ortega', 'Av. Emiliano Zapata 1020, Col. Centro, Temixco, Mor.', '62580', '777 678 9012', '777 789 0123', '04/10/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0005', 'Luis Fernando Gómez Salgado', 'Calle Hidalgo 45, Col. Centro, Cuernavaca, Mor.', '62000', '777 111 2233', '777 333 4455', '15/07/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0006', 'Guadalupe Martínez Ríos', 'Av. Plan de Ayala 870, Col. Teopanzolco, Cuernavaca, Mor.', '62350', '777 222 3344', '777 444 5566', '02/08/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0007', 'Diego Alejandro Navarro Cruz', 'Calle Morelos Sur 132, Col. Las Palmas, Cuernavaca, Mor.', '62050', '777 555 6677', '777 666 7788', '21/08/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0008', 'Karla Patricia Ruiz Domínguez', 'Privada Jacarandas 8, Col. Burgos, Temixco, Mor.', '62584', '777 888 9900', '777 999 0011', '10/09/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0009', 'Miguel Ángel Herrera Vázquez', 'Av. Universidad 1001, Col. Chamilpa, Cuernavaca, Mor.', '62209', '777 123 9876', '777 456 1230', '03/10/2026');
INSERT INTO clientes (id, nombre_completo, direccion, codigo_postal, telefono_celular, telefono_emergencia, fecha_registro)
VALUES ('CLI-0010', 'Fernanda Torres Aguilar', 'Calle Zapata 27, Col. Centro, Emiliano Zapata, Mor.', '62760', '777 987 6501', '777 654 3210', '25/10/2026');

-- VEHICULOS (14)
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PRM-123-A', '3N1CN7AD5KL812345', 'Nissan', 'Versa', 2019, 'CVT', 'Gris plata', '1.6 L, 4 cilindros, gasolina', 'CLI-0001');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PRV-987-F', '3KPA24AD5NE678901', 'Kia', 'Rio', 2022, 'Automática', 'Rojo', '1.6 L, 4 cilindros, gasolina', 'CLI-0001');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PRN-456-B', '3VWDB7AJ8GM234567', 'Volkswagen', 'Jetta', 2016, 'Automática', 'Blanco', '2.0 L, 4 cilindros, gasolina', 'CLI-0002');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PRS-789-C', 'MR0EX8CB1L0345678', 'Toyota', 'Hilux', 2020, 'Manual', 'Rojo', '2.4 L turbo, diésel', 'CLI-0002');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PRT-321-D', '3G1TB5CF2JL456789', 'Chevrolet', 'Aveo', 2018, 'Manual', 'Azul', '1.6 L, 4 cilindros, gasolina', 'CLI-0003');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PRU-654-E', '7FARW1H85ME567890', 'Honda', 'CR-V', 2021, 'CVT', 'Negro', '1.5 L turbo, gasolina', 'CLI-0004');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSA-102-G', '3MZBPACL4LM123456', 'Mazda', 'Mazda 3', 2020, 'Automática', 'Azul marino', '2.5 L, 4 cilindros, gasolina', 'CLI-0005');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSB-203-H', '8AFAR22L7HJ234567', 'Ford', 'Ranger', 2017, 'Manual', 'Blanco', '2.5 L, 4 cilindros, gasolina', 'CLI-0005');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSC-304-J', 'MALA841CAMM345678', 'Hyundai', 'Grand i10', 2021, 'Manual', 'Plata', '1.2 L, 4 cilindros, gasolina', 'CLI-0006');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSD-405-K', 'MEX5H2603KT456789', 'Volkswagen', 'Vento', 2019, 'Automática', 'Gris oxford', '1.6 L, 4 cilindros, gasolina', 'CLI-0007');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSE-506-L', '5YFB4MDE2NP567890', 'Toyota', 'Corolla', 2022, 'CVT', 'Rojo', '1.8 L híbrido, gasolina', 'CLI-0008');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSF-607-M', 'MA6CC6CD2LT678901', 'Chevrolet', 'Beat', 2020, 'Manual', 'Negro', '1.2 L, 4 cilindros, gasolina', 'CLI-0009');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSG-708-N', '3N1CK3CD9JL789012', 'Nissan', 'March', 2018, 'Manual', 'Blanco perla', '1.6 L, 4 cilindros, gasolina', 'CLI-0010');
INSERT INTO vehiculos (placas, vin, marca, modelo, anio, transmision, color, tipo_motor, id_cliente)
VALUES ('PSH-809-P', 'KNDPU3AF5P7890123', 'Kia', 'Sportage', 2023, 'Automática', 'Gris acero', '2.0 L, 4 cilindros, gasolina', 'CLI-0010');

-- ORDENES (18)
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0001', 'PRM-123-A', 'Servicio de mantenimiento de los 40,000 km.', 'Terminada', 'mecanico1', 'Mecánico 1', 'Cambio de aceite y filtro, rotación de llantas y revisión de frenos. Todo en buen estado.', '04/11/2025 10:00', '04/11/2025 13:00', 38500, 3, '11111', '0000000', '00000000000000000', '0000', NULL, '04/11/2025 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0002', 'PRN-456-B', 'Ruido metálico al frenar en las llantas delanteras.', 'Terminada', 'mecanico2', 'Mecánico 2', 'Se cambiaron las balatas delanteras y se rectificaron los discos. Prueba de manejo correcta.', '04/03/2026 10:00', '04/03/2026 13:00', 92300, 2, '11111', '0000000', '01000000000000000', '0000', NULL, '04/03/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0003', 'PRM-123-A', 'El aire acondicionado no enfría.', 'Terminada', 'mecanico1', 'Mecánico 1', 'Recarga de gas refrigerante y cambio del filtro de cabina. Se revisó que no hubiera fugas.', '04/05/2026 10:00', '04/05/2026 13:00', 45800, 2, '11111', '0000000', '00000000000000000', '0000', NULL, '04/05/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0004', 'PRT-321-D', 'Testigo de check engine encendido.', 'Terminada', 'mecanico2', 'Mecánico 2', 'Escaneo con computadora: falla en el sensor de oxígeno. Se reemplazó el sensor y se borraron los códigos.', '04/07/2026 10:00', '04/07/2026 13:00', 61200, 1, '11111', '0000000', '00000000000000000', '0000', NULL, '04/07/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0005', 'PRS-789-C', 'Servicio mayor.', 'Terminada', 'mecanico1', 'Mecánico 1', 'Cambio de aceite y filtros (aire, combustible y aceite), ajuste de frenos y revisión de suspensión.', '04/09/2026 10:00', '04/09/2026 13:00', 54000, 4, '11111', '0000000', '00000000000000000', '0000', NULL, '04/09/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0006', 'PRU-654-E', 'Vibración en el volante a más de 90 km/h.', 'Terminada', 'mecanico2', 'Mecánico 2', 'Balanceo y alineación de las cuatro ruedas. Se corrigió la vibración.', '04/11/2026 10:00', '04/11/2026 13:00', 18400, 3, '11111', '0000000', '00000000000000000', '0000', NULL, '04/11/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0007', 'PRM-123-A', 'Golpeteo en la suspensión delantera al pasar topes.', 'En proceso', 'mecanico1', 'Mecánico 1', NULL, '09/12/2026 07:35', NULL, 52340, 2, '11111', '0000000', '00000020000010000', '1100', 'El cliente dejó una silla para bebé en el asiento trasero.', '09/12/2026 07:05', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0008', 'PRN-456-B', 'El motor se calienta en el tráfico y la aguja de temperatura sube al rojo.', 'En cola', NULL, NULL, NULL, NULL, NULL, 101250, 1, '11111', '0001000', '01000000000000000', '1111', NULL, '09/12/2026 08:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0009', 'PRV-987-F', 'Servicio de mantenimiento de los 12,000 km.', 'En cola', NULL, NULL, NULL, NULL, NULL, 12100, 4, '11111', '0000000', '00000000000000000', '0000', NULL, '09/12/2026 08:55', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0010', 'PRT-321-D', 'Las luces traseras no encienden.', 'En cola', NULL, NULL, NULL, NULL, NULL, 67900, 2, '11011', '0000000', '00000000040000030', '1122', 'El espejo izquierdo ya venía roto (el cliente lo confirma).', '09/12/2026 09:15', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0011', 'PSA-102-G', 'Servicio de mantenimiento de los 30,000 km.', 'Terminada', 'mecanico1', 'Mecánico 1', 'Cambio de aceite sintético y filtros, revisión de frenos y niveles. Todo en orden.', '05/08/2026 10:00', '05/08/2026 14:00', 28400, 3, '11111', '0000000', '00000000000000000', '0000', NULL, '05/08/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0012', 'PSB-203-H', 'Ruido en la suspensión trasera al cargar peso.', 'Terminada', 'mecanico2', 'Mecánico 2', 'Se cambiaron los bujes de las hojas de muelle y los amortiguadores traseros.', '12/09/2026 10:00', '12/09/2026 14:00', 110500, 2, '11111', '0000000', '00000000000000000', '0000', NULL, '12/09/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0013', 'PSD-405-K', 'La batería se descarga en las mañanas.', 'Terminada', 'mecanico1', 'Mecánico 1', 'Se reemplazó la batería y se revisó el alternador; la carga es correcta.', '20/10/2026 10:00', '20/10/2026 14:00', 64300, 1, '11111', '0000000', '00000000000000000', '0000', NULL, '20/10/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0014', 'PSE-506-L', 'Servicio de los 15,000 km.', 'Terminada', 'mecanico2', 'Mecánico 2', 'Cambio de aceite y filtro de aire, rotación de llantas y revisión del sistema híbrido.', '02/11/2026 10:00', '02/11/2026 14:00', 15200, 4, '11111', '0000000', '00000000000000000', '0000', NULL, '02/11/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0015', 'PSG-708-N', 'El clutch patina al subir pendientes.', 'Terminada', 'mecanico1', 'Mecánico 1', 'Cambio de kit de clutch (disco, plato y collarín) y ajuste del pedal.', '18/11/2026 10:00', '18/11/2026 14:00', 88900, 2, '11111', '0000000', '00000000000000000', '0000', NULL, '18/11/2026 09:00', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0016', 'PSC-304-J', 'Las luces delanteras parpadean al encender el motor.', 'En cola', NULL, NULL, NULL, NULL, NULL, 9800, 2, '10111', '0000000', '00000000000000000', '0000', NULL, '09/12/2026 09:23', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0017', 'PSF-607-M', 'Ruido al girar el volante hacia la derecha.', 'En cola', NULL, NULL, NULL, NULL, NULL, 45600, 1, '11111', '0000000', '10000000000000000', '0011', 'La defensa delantera ya traía un rayón.', '09/12/2026 09:28', 'Recepción');
INSERT INTO ordenes (folio, placas, falla_reportada, estado, usuario_mecanico, nombre_mecanico, trabajo_realizado, fecha_inicio, fecha_termino, kilometraje, nivel_combustible, sistemas, testigos, danos, neumaticos, observaciones, fecha_ingreso, registrado_por)
VALUES ('OT-0018', 'PSH-809-P', 'Revisión de garantía y cambio de aceite de los 5,000 km.', 'En cola', NULL, NULL, NULL, NULL, NULL, 6200, 4, '11111', '0000000', '00000000000000000', '0000', NULL, '09/12/2026 09:33', 'Recepción');

COMMIT;
