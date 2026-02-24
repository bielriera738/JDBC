-- ================================================================
-- Script de creació de BD per Accés a dades amb JDBC
-- BD: C2526_M0486_RA2
-- Taula: VisitaMedica
-- CHARSET: UTF-8MB4 (suporta accents, símbols especials)
-- ================================================================

-- Establir charset correctament ANTES de crear la BD
SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

-- Crear la base de datos amb la configuració especificada
DROP DATABASE IF EXISTS C2526_M0486_RA2;
CREATE DATABASE C2526_M0486_RA2
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Usar la base de datos
USE C2526_M0486_RA2;

-- Crear la tabla VisitaMedica seguint l'enunciado
CREATE TABLE VisitaMedica (
    IdVisita INT AUTO_INCREMENT PRIMARY KEY,
    nomPacient VARCHAR(100) NOT NULL,
    nomMetge VARCHAR(100) NOT NULL,
    data DATE NOT NULL,
    diagnostic TEXT NOT NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insercio multiple de dades de prova
INSERT INTO VisitaMedica (nomPacient, nomMetge, data, diagnostic) VALUES
('Joan Garcia', 'Dr. Josep Martin', '2026-02-20', 'Grip'),
('Maria Lopez', 'Dra. Laura Gomez', '2026-02-21', 'Migranya cronica'),
('Carlos Ruiz', 'Dr. Josep Martin', '2026-02-22', 'Esquinc de turmell lleu'),
('Ana Puig', 'Dra. Elena Costa', '2026-02-22', 'Revisio general anual'),
('Jordi Vila', 'Dr. Albert Soler', '2026-02-23', 'Infeccio urinaria'),
('Marta Ferrer', 'Dra. Laura Gomez', '2026-02-24', 'Insomni i estres'),
('Lluis Torres', 'Dr. Josep Martin', '2026-02-25', 'Pneumonia lleu, requereix antibiotic'),
('Clara Font', 'Dra. Elena Costa', '2026-02-26', 'Alergia primaveral severa'),
('Marc Navarro', 'Dr. Albert Soler', '2026-02-27', 'Lumbalgia aguda'),
('Sofia Roca', 'Dra. Laura Gomez', '2026-02-28', 'Dermatitis atopica');

-- Verificar que les dades s'han inserit correctament
SELECT * FROM VisitaMedica;
