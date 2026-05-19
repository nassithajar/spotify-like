-- ============================================================
-- SCRIPT: Correccion de Stored Procedures y Triggers para destroy-spotify
-- Ejecutar en MySQL Workbench sobre la base de datos del proyecto
-- ============================================================

USE spotify_reto3;

-- ============================================================
-- ELIMINAR trigger que bloqueaba canciones/podcasts por playlist
-- (ahora no hay limite de audios por playlist para ningun usuario)
-- ============================================================
DROP TRIGGER IF EXISTS trg_free_max_3_canciones_por_playlist;


DELIMITER $$

-- ============================================================
-- insertar_artista: acepta 7 parametros (incluye tipo_musico)
-- ============================================================
DROP PROCEDURE IF EXISTS insertar_artista$$
CREATE PROCEDURE insertar_artista(
    p_nombre      VARCHAR(255),
    p_imagen      VARCHAR(255),
    p_genero      VARCHAR(100),
    p_anio_inicio INT,
    p_descripcion TEXT,
    p_tipo        VARCHAR(20),
    p_tipo_musico VARCHAR(20)
)
BEGIN
    INSERT INTO artista (nombre, imagen, genero, anio_inicio, descripcion, tipo, tipo_musico)
    VALUES (p_nombre, p_imagen, p_genero, p_anio_inicio, p_descripcion, p_tipo, p_tipo_musico);
END$$

-- ============================================================
-- modificar_artista: acepta 7 parametros (incluye tipo_musico)
-- ============================================================
DROP PROCEDURE IF EXISTS modificar_artista$$
CREATE PROCEDURE modificar_artista(
    p_id_artista  INT,
    p_nombre      VARCHAR(255),
    p_imagen      VARCHAR(255),
    p_genero      VARCHAR(100),
    p_anio_inicio INT,
    p_descripcion TEXT,
    p_tipo_musico VARCHAR(20)
)
BEGIN
    UPDATE artista
    SET nombre      = p_nombre,
        imagen      = p_imagen,
        genero      = p_genero,
        anio_inicio = p_anio_inicio,
        descripcion = p_descripcion,
        tipo_musico = p_tipo_musico
    WHERE id_artista = p_id_artista;
END$$

DELIMITER ;
