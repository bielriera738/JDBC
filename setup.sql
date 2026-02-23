-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS C2526_M0486_RA2;

-- Usar la base de datos
USE C2526_M0486_RA2;

-- Crear la tabla VisitaMedica
CREATE TABLE IF NOT EXISTS VisitaMedica (
    IdVisita INT AUTO_INCREMENT PRIMARY KEY,
    nomPacient VARCHAR(100) NOT NULL,
    nomMetge VARCHAR(100) NOT NULL,
    data DATE NOT NULL,
    diagnostic TEXT NOT NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insertar datos de ejemplo
INSERT INTO VisitaMedica (nomPacient, nomMetge, data, diagnostic) VALUES
('Joan Garcia', 'Dr. Josep Martín', '2026-02-20', 'Grip');

-- Verificar los datos
SELECT * FROM VisitaMedica;
