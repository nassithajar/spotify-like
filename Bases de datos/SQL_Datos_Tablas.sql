-- =====================================================
-- DATOS DE PRUEBA PARA spotify_reto3
-- Respeta los triggers:
--   - FREE: max 3 playlists, max 3 canciones por playlist
--   - Album solo de MUSICO, Podcast solo de PODCASTER
--   - Artistas invitados solo MUSICOS
-- =====================================================

USE spotify_reto3;

-- Limpiar datos previos (en orden inverso a las FK)
DELETE FROM cancion_artista_invitado;
DELETE FROM reproduccion;
DELETE FROM favoritos;
DELETE FROM playlist_cancion;
DELETE FROM playlist;
DELETE FROM podcast;
DELETE FROM cancion;
DELETE FROM audio;
DELETE FROM album;
DELETE FROM artista;
DELETE FROM usuario;

ALTER TABLE usuario AUTO_INCREMENT = 1;
ALTER TABLE artista AUTO_INCREMENT = 1;
ALTER TABLE album AUTO_INCREMENT = 1;
ALTER TABLE audio AUTO_INCREMENT = 1;
ALTER TABLE playlist AUTO_INCREMENT = 1;
ALTER TABLE reproduccion AUTO_INCREMENT = 1;

-- =====================================================
-- USUARIOS (1 ADMIN, 3 PREMIUM, 4 FREE)
-- =====================================================
INSERT INTO usuario
(nombre, apellido, idioma, username, password, fecha_nacimiento, fecha_registro, tipo, fecha_renovacion_premium)
VALUES
('Nerea','Admin','Castellano','admin','admin123','1990-03-15','2026-01-10','ADMIN', NULL),
('Oier','Iturralde','Euskera','oier','1234','2000-07-22','2026-02-05','PREMIUM','2026-12-01'),
('Maria','Lopez','Castellano','marial','pass1234','1998-11-30','2026-02-15','PREMIUM','2026-11-15'),
('Jon','Etxebarria','Euskera','jone','jone2026','1995-04-08','2026-03-01','PREMIUM','2027-03-01'),
('Ane','Garcia','Castellano','ane','12345','2001-05-10','2026-03-10','FREE', NULL),
('Iker','Mendoza','Euskera','iker','ikerpass','2003-09-18','2026-03-20','FREE', NULL),
('Laura','Sanz','Castellano','laura','laura1','1999-12-25','2026-04-01','FREE', NULL),
('Mikel','Aranzabal','Euskera','mikel','mikel99','1997-06-14','2026-04-10','FREE', NULL);

-- =====================================================
-- ARTISTAS (musicos + podcasters)
-- =====================================================
INSERT INTO artista
(nombre, imagen, genero, descripcion, tipo, tipo_musico)
VALUES
-- Musicos GRUPO
('Berri Txarrak','berritxarrak.jpg','Rock','Grupo de rock vasco','MUSICO','GRUPO'),
('Su Ta Gar','sutagar.jpg','Heavy Metal','Banda de heavy metal en euskera','MUSICO','GRUPO'),
('Ken Zazpi','kenzazpi.jpg','Pop Rock','Grupo de pop rock vasco','MUSICO','GRUPO'),
-- Musicos SOLISTAS
('Mikel Erentxun','erentxun.jpg','Pop','Cantante solista','MUSICO','SOLISTA'),
('Izaro','izaro.jpg','Indie','Cantante indie','MUSICO','SOLISTA'),
('Rozalen','rozalen.jpg','Pop','Cantautora','MUSICO','SOLISTA'),
('Aitana','aitana.jpg','Pop','Cantante pop','MUSICO','SOLISTA'),
-- PODCASTERS
('Tech Podcast','techpod.jpg','Tecnologia','Podcast sobre tecnologia','PODCASTER', NULL),
('Historias en Euskera','histeu.jpg','Cultura','Historias contadas en euskera','PODCASTER', NULL),
('La Hora Cinefila','cinefila.jpg','Cine','Podcast sobre cine','PODCASTER', NULL);

-- =====================================================
-- ALBUMES (solo de MUSICOS)
-- =====================================================
INSERT INTO album
(titulo, genero, descripcion, anio_publicacion, imagen_portada, id_artista)
VALUES
('Libre','Rock','Album de rock energico',2018,'libre.jpg', 1),         -- Berri Txarrak
('Haria','Rock','Septimo album de estudio',2017,'haria.jpg', 1),       -- Berri Txarrak
('Jaiotze Basatia','Heavy Metal','Album clasico',2002,'jb.jpg', 2),    -- Su Ta Gar
('Bidean','Pop Rock','Album debut',2002,'bidean.jpg', 3),              -- Ken Zazpi
('Detalles','Pop','Album solista',1992,'detalles.jpg', 4),             -- Mikel Erentxun
('Limones en invierno','Indie','Album de Izaro',2018,'limones.jpg', 5),-- Izaro
('Matriz','Pop','Album premiado',2017,'matriz.jpg', 6),                -- Rozalen
('Alpha','Pop','Album debut Aitana',2020,'alpha.jpg', 7);              -- Aitana

-- =====================================================
-- AUDIOS (canciones y podcasts mezclados)
-- =====================================================
INSERT INTO audio
(titulo, duracion, imagen, tipo)
VALUES
-- Canciones (id 1..15)
('Maravillas',230,'maravillas.jpg','CANCION'),         -- 1  album Libre
('Forever Young',195,'forever.jpg','CANCION'),         -- 2  album Libre
('Oreka',210,'oreka.jpg','CANCION'),                   -- 3  album Haria
('Gora Herria',240,'gora.jpg','CANCION'),              -- 4  album Jaiotze Basatia
('Sarri Sarri',180,'sarri.jpg','CANCION'),             -- 5  album Jaiotze Basatia
('Ilargia',220,'ilargia.jpg','CANCION'),               -- 6  album Bidean
('Esan Gabe Doa',200,'esan.jpg','CANCION'),            -- 7  album Bidean
('Aunque tu no lo sepas',215,'aunque.jpg','CANCION'),  -- 8  album Detalles
('Tatuaje',225,'tatuaje.jpg','CANCION'),               -- 9  album Detalles
('Limones en invierno',205,'lim.jpg','CANCION'),       -- 10 album Limones
('Eskuak',190,'eskuak.jpg','CANCION'),                 -- 11 album Limones
('La puerta violeta',235,'puerta.jpg','CANCION'),      -- 12 album Matriz
('Vivir',218,'vivir.jpg','CANCION'),                   -- 13 album Matriz
('Mon Amour',196,'monamour.jpg','CANCION'),            -- 14 album Alpha
('Telefono',212,'telefono.jpg','CANCION'),             -- 15 album Alpha
-- Podcasts (id 16..20)
('Inteligencia Artificial 2026',1800,'pod1.jpg','PODCAST'),-- 16
('El futuro de Java',1500,'pod2.jpg','PODCAST'),           -- 17
('Euskal Mitologia',2100,'pod3.jpg','PODCAST'),            -- 18
('Bertsolaritza eta gaur egungo gizartea',1950,'pod4.jpg','PODCAST'),-- 19
('Las mejores peliculas de 2025',2400,'pod5.jpg','PODCAST');         -- 20

-- =====================================================
-- CANCION (relacion audio - album)
-- =====================================================
INSERT INTO cancion (id_audio, id_album) VALUES
(1, 1), (2, 1),                  -- Libre
(3, 2),                          -- Haria
(4, 3), (5, 3),                  -- Jaiotze Basatia
(6, 4), (7, 4),                  -- Bidean
(8, 5), (9, 5),                  -- Detalles
(10, 6), (11, 6),                -- Limones en invierno
(12, 7), (13, 7),                -- Matriz
(14, 8), (15, 8);                -- Alpha

-- =====================================================
-- PODCAST (relacion audio - podcaster)
-- =====================================================
INSERT INTO podcast (id_audio, id_podcaster, colaboradores) VALUES
(16, 8, 'Pedro Garcia, Lucia Ruiz'),         -- Tech Podcast
(17, 8, 'Carlos Devs'),                       -- Tech Podcast
(18, 9, 'Itziar Aranguren'),                  -- Historias en Euskera
(19, 9, 'Andoni, Itziar'),                    -- Historias en Euskera
(20, 10, 'Marina Diaz, Pablo Cinema');        -- La Hora Cinefila

-- =====================================================
-- ARTISTAS INVITADOS (solo MUSICOS)
-- =====================================================
INSERT INTO cancion_artista_invitado (id_cancion, id_artista) VALUES
(1, 4),    -- Maravillas (Berri Txarrak) feat. Mikel Erentxun
(7, 5),    -- Esan Gabe Doa (Ken Zazpi) feat. Izaro
(12, 7);   -- La puerta violeta (Rozalen) feat. Aitana

-- =====================================================
-- PLAYLISTS (respetando limite FREE: max 3 playlists)
-- =====================================================
INSERT INTO playlist (titulo, fecha_creacion, id_usuario) VALUES
-- Oier (PREMIUM) - puede tener varias
('Mi mix rock','2026-03-01', 2),
('Para entrenar','2026-03-05', 2),
('Para dormir','2026-03-10', 2),
('Euskal kantak','2026-03-15', 2),
-- Maria (PREMIUM)
('Pop favoritos','2026-03-12', 3),
('Indie nights','2026-03-20', 3),
-- Jon (PREMIUM)
('Coche','2026-03-22', 4),
-- Ane (FREE) - max 3
('Mis hits','2026-03-15', 5),
('Estudio','2026-03-18', 5),
-- Iker (FREE)
('Heavy','2026-03-25', 6),
-- Laura (FREE)
('Chill','2026-04-02', 7);

-- =====================================================
-- PLAYLIST_CANCION (FREE max 3 canciones por playlist)
-- =====================================================
INSERT INTO playlist_cancion (id_playlist, id_cancion) VALUES
-- Mi mix rock (Oier PREMIUM): 5 canciones
(1, 1), (1, 2), (1, 3), (1, 6), (1, 7),
-- Para entrenar (Oier PREMIUM): 4 canciones
(2, 4), (2, 5), (2, 1), (2, 14),
-- Para dormir (Oier PREMIUM)
(3, 10), (3, 11),
-- Euskal kantak (Oier PREMIUM)
(4, 3), (4, 4), (4, 5), (4, 6), (4, 7),
-- Pop favoritos (Maria PREMIUM)
(5, 8), (5, 12), (5, 14), (5, 15),
-- Indie nights (Maria PREMIUM)
(6, 10), (6, 11), (6, 12),
-- Coche (Jon PREMIUM)
(7, 1), (7, 6), (7, 14),
-- Mis hits (Ane FREE): max 3
(8, 12), (8, 14), (8, 15),
-- Estudio (Ane FREE): max 3
(9, 10), (9, 11), (9, 13),
-- Heavy (Iker FREE)
(10, 4), (10, 5),
-- Chill (Laura FREE)
(11, 10), (11, 13);

-- =====================================================
-- FAVORITOS
-- =====================================================
INSERT INTO favoritos (id_usuario, id_cancion) VALUES
(2, 1), (2, 3), (2, 6), (2, 14),     -- Oier
(3, 8), (3, 12), (3, 14),            -- Maria
(4, 1), (4, 6),                       -- Jon
(5, 14), (5, 15),                     -- Ane
(6, 4), (6, 5),                       -- Iker
(7, 10), (7, 13);                     -- Laura

-- =====================================================
-- REPRODUCCIONES (datos para estadisticas)
-- =====================================================
INSERT INTO reproduccion (id_usuario, id_audio, fecha) VALUES
-- Oier
(2, 1, '2026-04-01 10:00:00'),
(2, 1, '2026-04-02 11:15:00'),
(2, 3, '2026-04-02 12:00:00'),
(2, 6, '2026-04-03 09:30:00'),
(2, 14, '2026-04-04 18:00:00'),
(2, 16, '2026-04-05 08:00:00'),
(2, 17, '2026-04-06 08:15:00'),
-- Maria
(3, 12, '2026-04-01 19:20:00'),
(3, 12, '2026-04-02 19:25:00'),
(3, 14, '2026-04-03 20:00:00'),
(3, 8, '2026-04-04 21:00:00'),
(3, 20, '2026-04-05 22:00:00'),
-- Jon
(4, 1, '2026-04-02 14:00:00'),
(4, 6, '2026-04-03 15:30:00'),
(4, 7, '2026-04-04 16:00:00'),
(4, 18, '2026-04-05 17:00:00'),
-- Ane (FREE)
(5, 14, '2026-04-01 12:00:00'),
(5, 14, '2026-04-02 12:30:00'),
(5, 15, '2026-04-03 13:00:00'),
(5, 12, '2026-04-04 13:30:00'),
-- Iker (FREE)
(6, 4, '2026-04-01 09:00:00'),
(6, 5, '2026-04-02 09:30:00'),
(6, 4, '2026-04-03 10:00:00'),
-- Laura (FREE)
(7, 10, '2026-04-01 22:00:00'),
(7, 13, '2026-04-02 22:30:00'),
(7, 10, '2026-04-03 23:00:00'),
-- Mikel (FREE) - sin playlists pero con escuchas
(8, 1, '2026-04-04 11:00:00'),
(8, 6, '2026-04-05 12:00:00'),
(8, 19, '2026-04-06 13:00:00');

-- =====================================================
-- COMPROBACIONES
-- =====================================================
SELECT 'Usuarios' AS tabla, COUNT(*) AS total FROM usuario
UNION ALL SELECT 'Artistas', COUNT(*) FROM artista
UNION ALL SELECT 'Albumes', COUNT(*) FROM album
UNION ALL SELECT 'Audios', COUNT(*) FROM audio
UNION ALL SELECT 'Canciones', COUNT(*) FROM cancion
UNION ALL SELECT 'Podcasts', COUNT(*) FROM podcast
UNION ALL SELECT 'Playlists', COUNT(*) FROM playlist
UNION ALL SELECT 'Playlist canciones', COUNT(*) FROM playlist_cancion
UNION ALL SELECT 'Favoritos', COUNT(*) FROM favoritos
UNION ALL SELECT 'Reproducciones', COUNT(*) FROM reproduccion
UNION ALL SELECT 'Invitados', COUNT(*) FROM cancion_artista_invitado;

-- Ver estadisticas
SELECT * FROM vista_top_canciones LIMIT 5;
SELECT * FROM vista_top_podcasts LIMIT 5;
SELECT * FROM vista_top_artistas LIMIT 5;
SELECT * FROM vista_top_playlists LIMIT 5;
