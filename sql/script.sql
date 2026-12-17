CREATE DATABASE IF NOT EXISTS gimnasio_fx;
USE gimnasio_fx;

CREATE TABLE IF NOT EXISTS cliente (
    id_cliente INT PRIMARY KEY AUTO_INCREMENT,
    rut VARCHAR(10) NOT NULL UNIQUE,
    nombre VARCHAR(80) NOT NULL,
    telefono VARCHAR(9) NOT NULL
);

CREATE TABLE IF NOT EXISTS inscripcion (
    codigo VARCHAR(8) PRIMARY KEY,
    id_cliente INT NOT NULL,
    meses INT NOT NULL,
    estado VARCHAR(10) NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
);

CREATE TABLE IF NOT EXISTS musculacion (
    codigo VARCHAR(8) PRIMARY KEY,
    horario VARCHAR(10) NOT NULL,
    dias_semana INT NOT NULL,
    FOREIGN KEY (codigo) REFERENCES inscripcion(codigo)
);

CREATE TABLE IF NOT EXISTS clase_grupal (
    codigo VARCHAR(8) PRIMARY KEY,
    disciplina VARCHAR(10) NOT NULL,
    clases_semana INT NOT NULL,
    FOREIGN KEY (codigo) REFERENCES inscripcion(codigo)
);

CREATE TABLE IF NOT EXISTS personalizado (
    codigo VARCHAR(8) PRIMARY KEY,
    nivel VARCHAR(12) NOT NULL,
    sesiones_semana INT NOT NULL,
    FOREIGN KEY (codigo) REFERENCES inscripcion(codigo)
);
