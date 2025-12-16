-- Script de datos iniciales para pruebas

-- Cliente 1: Activo con CC
INSERT INTO clientes (documento_identidad, tipo_documento, nombres, apellidos, email, telefono, fecha_nacimiento, estado, fecha_creacion, fecha_actualizacion)
VALUES ('1234567890', 'CC', 'Juan Carlos', 'Pérez González', 'juan.perez@banco.com', '+57 310 123 4567', '1990-05-15', 'ACTIVO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Cliente 2: Activa con CE
INSERT INTO clientes (documento_identidad, tipo_documento, nombres, apellidos, email, telefono, fecha_nacimiento, estado, fecha_creacion, fecha_actualizacion)
VALUES ('9876543210', 'CE', 'María Fernanda', 'García López', 'maria.garcia@banco.com', '+57 315 555 6666', '1985-08-20', 'ACTIVO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Cliente 3: Activo con NIT (empresa)
INSERT INTO clientes (documento_identidad, tipo_documento, nombres, apellidos, email, telefono, fecha_nacimiento, estado, fecha_creacion, fecha_actualizacion)
VALUES ('900123456', 'NIT', 'Tecnología', 'Avanzada S.A.S.', 'contacto@tecavanzada.com', '+57 320 777 8888', '1980-01-10', 'ACTIVO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Cliente 4: Inactivo con PASAPORTE
INSERT INTO clientes (documento_identidad, tipo_documento, nombres, apellidos, email, telefono, fecha_nacimiento, estado, fecha_creacion, fecha_actualizacion)
VALUES ('AB1234567', 'PASAPORTE', 'John Michael', 'Smith Anderson', 'john.smith@international.com', '+57 318 999 0000', '1988-12-05', 'INACTIVO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Cliente 5: Bloqueado con CC
INSERT INTO clientes (documento_identidad, tipo_documento, nombres, apellidos, email, telefono, fecha_nacimiento, estado, fecha_creacion, fecha_actualizacion)
VALUES ('1122334455', 'CC', 'Ana Patricia', 'Rodríguez Martínez', 'ana.rodriguez@banco.com', '+57 312 444 5555', '1992-03-25', 'BLOQUEADO', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
