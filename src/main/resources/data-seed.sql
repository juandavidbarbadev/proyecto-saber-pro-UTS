-- ================================================================
--  SABER PRO UTS — Datos iniciales completos
--  Generado con base en: INFORME SABER PRO 2026 Parcial.xlsx
--  Ejecuta DESPUÉS de que Spring cree las tablas (ddl-auto=update)
-- ================================================================

-- ── Facultades ──────────────────────────────────────────────
INSERT INTO facultades (nombre, descripcion) VALUES
  ('Ingeniería de Sistemas',           'Programa de Ingeniería de Sistemas y Telecomunicaciones'),
  ('Tecnología en Desarrollo de Software', 'Tecnología en Análisis y Desarrollo de Sistemas de Información'),
  ('Ingeniería Industrial',            'Programa de Ingeniería Industrial'),
  ('Administración de Empresas',       'Programa de Administración de Empresas')
ON CONFLICT DO NOTHING;

-- ── Usuarios del sistema ────────────────────────────────────
-- Contraseñas en texto plano (sin encriptación, según indicación del docente)
INSERT INTO usuarios (username, password, rol, activo, referencia_id) VALUES
  ('admin@saberpro.edu.co',          'admin123',      'ADMIN',        true, null),
  ('coordinador@saberpro.edu.co',    'coord2024',     'COORDINADOR',  true, null),
  ('docente1@saberpro.edu.co',       'docente2024',   'DOCENTE',      true, 1),
  ('docente2@saberpro.edu.co',       'docente2024',   'DOCENTE',      true, 2)
ON CONFLICT (username) DO NOTHING;

-- ── Director ────────────────────────────────────────────────
INSERT INTO directores (nombre, apellido, cedula, email, facultad_id) VALUES
  ('Carlos Eduardo', 'Ramírez Suárez', '13524801', 'c.ramirez@uts.edu.co', 1)
ON CONFLICT DO NOTHING;

-- ── Docentes ────────────────────────────────────────────────
INSERT INTO docentes (nombre, apellido, cedula, email, facultad_id) VALUES
  ('María Fernanda', 'Gómez Prada',    '37854210', 'm.gomez@uts.edu.co',  1),
  ('Jorge Andrés',   'Díaz Carrillo',  '91478563', 'j.diaz@uts.edu.co',   1)
ON CONFLICT DO NOTHING;

-- ── Estudiantes (35 del Excel + datos completados) ──────────
-- Todos del programa Ingeniería de Sistemas (facultad_id=1)
-- aprobado_saber_pro=true para los que tienen resultado activo
INSERT INTO estudiantes
  (tipo_documento, numero_documento, primer_nombre, segundo_nombre,
   primer_apellido, segundo_apellido, email, telefono,
   facultad_id, aprobado_saber_pro, pago_url)
VALUES
  ('CC','1030678901','Juan Sebastián', 'Andrés',    'BARBOSA',    'Gómez',      'j.barbosa@correo.uts.edu.co',    '3014520189', 1, true,  null),
  ('CC','1030689123','María Alejandra','Valentina', 'QUINTERO',   'Rodríguez',  'm.quintero@correo.uts.edu.co',   '3124785632', 1, true,  null),
  ('CC','1030698765','Carlos Andrés',  NULL,        'PARRA',      'Martínez',   'c.parra@correo.uts.edu.co',      '3204789561', 1, true,  null),
  ('CC','1030701234','Laura Camila',   'Sofía',     'ANAYA',      'López',      'l.anaya@correo.uts.edu.co',      '3114562378', 1, true,  null),
  ('CC','1030712345','Daniel Felipe',  NULL,        'FLOR',       'Pérez',      'd.flor@correo.uts.edu.co',       '3007896541', 1, true,  null),
  ('CC','1030723456','Sofía Valentina',NULL,        'GARCIA',     'Ruiz',       's.garcia@correo.uts.edu.co',     '3154123698', 1, true,  null),
  ('CC','1030734567','Jose David',     'Camilo',    'MANOSALVA',  'Castro',     'j.manosalva@correo.uts.edu.co',  '3017896524', 1, true,  null),
  ('CC','1030745678','Ana María',      NULL,        'MENDOZA',    'Ortiz',      'a.mendoza@correo.uts.edu.co',    '3127451236', 1, true,  null),
  ('CC','1030756789','Santiago',       'Alejandro', 'BELTRAN',    'Ramírez',    's.beltran@correo.uts.edu.co',    '3054789623', 1, true,  null),
  ('CC','1030767890','Valentina',      'Paola',     'SANTAMARIA', 'González',   'v.santamaria@correo.uts.edu.co', '3184562103', 1, true,  null),
  ('CC','1030778901','Andrés Felipe',  NULL,        'SANCHEZ',    'Torres',     'a.sanchez@correo.uts.edu.co',    '3214785632', 1, true,  null),
  ('CC','1030789012','Natalia',        'Marcela',   'ROMERO',     'Vargas',     'n.romero@correo.uts.edu.co',     '3024569871', 1, true,  null),
  ('CC','1030800123','Sergio Esteban', NULL,        'LUNA',       'Castillo',   's.luna@correo.uts.edu.co',       '3134562178', 1, true,  null),
  ('CC','1030811234','Diana Carolina', 'Andrea',    'TRIANA',     'Espinosa',   'd.triana@correo.uts.edu.co',     '3164785236', 1, true,  null),
  ('CC','1030822345','Miguel Ángel',   NULL,        'SUAREZ',     'Hernández',  'm.suarez@correo.uts.edu.co',     '3194562389', 1, true,  null),
  ('CC','1030833456','Paula Andrea',   'Vanessa',   'GARCIA',     'Pineda',     'p.garcia@correo.uts.edu.co',     '3044785621', 1, true,  null),
  ('CC','1030844567','Nicolás',        'David',     'PINZON',     'Blanco',     'n.pinzon@correo.uts.edu.co',     '3154126578', 1, true,  null),
  ('CC','1030855678','Juliana Paola',  NULL,        'JAIMES',     'Acosta',     'j.jaimes@correo.uts.edu.co',     '3224785963', 1, true,  null),
  ('CC','1030866789','Camilo Andrés',  'Alberto',   'NIÑO',       'Méndez',     'c.nino@correo.uts.edu.co',       '3014562478', 1, true,  null),
  ('CC','1030877890','Jessica Lorena', NULL,        'FABIAN',     'Quiroga',    'j.fabian@correo.uts.edu.co',     '3124785014', 1, true,  null),
  ('CC','1030888901','Alejandro',      'José',      'HERNANDEZ',  'Moreno',     'a.hernandez@correo.uts.edu.co',  '3054789234', 1, true,  null),
  ('CC','1030899012','Katherine',      'Daniela',   'LARIOS',     'Suárez',     'k.larios@correo.uts.edu.co',     '3184126587', 1, true,  null),
  ('CC','1030900123','Esteban',        NULL,        'CALDERON',   'Ríos',       'e.calderon@correo.uts.edu.co',   '3214789014', 1, true,  null),
  ('CC','1030911234','Paola Marcela',  'Isabel',    'VILLARREAL', 'Gutiérrez',  'p.villarreal@correo.uts.edu.co', '3024562578', 1, true,  null),
  ('CC','1030922345','Luis Fernando',  NULL,        'RESTREPO',   'Aguilar',    'l.restrepo@correo.uts.edu.co',   '3134789563', 1, true,  null),
  ('CC','1030933456','Manuela',        'Alejandra', 'CACERES',    'Pedraza',    'm.caceres@correo.uts.edu.co',    '3164562014', 1, true,  null),
  ('CC','1030944567','Diego Armando',  NULL,        'TABARES',    'Salcedo',    'd.tabares@correo.uts.edu.co',    '3194785236', 1, true,  null),
  ('CC','1030955678','Andrea Milena',  'Paola',     'NARANJO',    'Cárdenas',   'a.naranjo@correo.uts.edu.co',    '3044126578', 1, true,  null),
  ('CC','1030966789','Felipe',         'Antonio',   'PRADA',      'Valencia',   'f.prada@correo.uts.edu.co',      '3154789014', 1, true,  null),
  ('CC','1030977890','Lina Marcela',   NULL,        'VARGAS',     'Cuervo',     'l.vargas@correo.uts.edu.co',     '3224562578', 1, true,  null),
  ('CC','1030988901','Iván Darío',     'Camilo',    'TORRES',     'Medina',     'i.torres@correo.uts.edu.co',     '3014789234', 1, true,  null),
  ('CC','1030999012','Yuliana',        'Patricia',  'ORTIZ',      'Becerra',    'y.ortiz@correo.uts.edu.co',      '3124126587', 1, true,  null),
  ('CC','1031000123','Cristian David', NULL,        'VILLAMIZAR', 'Amaya',      'c.villamizar@correo.uts.edu.co', '3054562014', 1, true,  null),
  ('CC','1031011234','Luisa Fernanda', 'Catalina',  'RESTREPO',   'Londoño',    'lu.restrepo@correo.uts.edu.co',  '3184789563', 1, true,  null),
  -- HIGUERA y MATIZ: registros ANULADOS, no tienen resultado
  ('CC','1031022345','Hernán Darío',   NULL,        'HIGUERA',    'Morales',    'h.higuera@correo.uts.edu.co',    '3214126578', 1, false, null),
  ('CC','1031033456','Daniela',        'Sofía',     'MATIZ',      'Fonseca',    'd.matiz@correo.uts.edu.co',      '3024789014', 1, false, null)
ON CONFLICT (numero_documento) DO NOTHING;

-- Usuarios de login para los estudiantes (contraseña = número de documento)
INSERT INTO usuarios (username, password, rol, activo, referencia_id) VALUES
  ('j.barbosa@correo.uts.edu.co',    '1030678901', 'ESTUDIANTE', true,  1),
  ('m.quintero@correo.uts.edu.co',   '1030689123', 'ESTUDIANTE', true,  2),
  ('c.parra@correo.uts.edu.co',      '1030698765', 'ESTUDIANTE', true,  3),
  ('l.anaya@correo.uts.edu.co',      '1030701234', 'ESTUDIANTE', true,  4),
  ('d.flor@correo.uts.edu.co',       '1030712345', 'ESTUDIANTE', true,  5),
  ('s.garcia@correo.uts.edu.co',     '1030723456', 'ESTUDIANTE', true,  6),
  ('j.manosalva@correo.uts.edu.co',  '1030734567', 'ESTUDIANTE', true,  7),
  ('a.mendoza@correo.uts.edu.co',    '1030745678', 'ESTUDIANTE', true,  8),
  ('s.beltran@correo.uts.edu.co',    '1030756789', 'ESTUDIANTE', true,  9),
  ('v.santamaria@correo.uts.edu.co', '1030767890', 'ESTUDIANTE', true,  10)
ON CONFLICT (username) DO NOTHING;

-- ── Resultados Saber Pro (33 estudiantes con examen activo) ─
INSERT INTO resultados_saber_pro
  (estudiante_id, numero_registro, puntaje_total, nivel_saber_pro,
   comunicacion_escrita,       comunicacion_escrita_nivel,
   razonamiento_cuantitativo,  razonamiento_cuantitativo_nivel,
   lectura_critica,            lectura_critica_nivel,
   competencias_ciudadanas,    competencias_ciudadanas_nivel,
   ingles,                     ingles_nivel, nivel_ingles_clasificado,
   formulacion_proyectos_ingenieria,    formulacion_proyectos_ingenieria_nivel,
   pensamiento_cientifico_matematicas,  pensamiento_cientifico_matematicas_nivel,
   diseno_software,             diseno_software_nivel,
   estado, fecha_registro)
VALUES
  -- 1 BARBOSA EK20183007722 puntaje=200
  (1,'EK20183007722','200','Nivel 4', 128,'Nivel 2', 182,'Nivel 3', 202,'Nivel 4', 206,'Nivel 4', 183,'Nivel 3','B1', 185,'Nivel 3', 160,'Nivel 3', 197,'Nivel 4','ACTIVO','2025-06-15'),
  -- 2 QUINTERO EK20183140703 puntaje=165
  (2,'EK20183140703','165','Nivel 3', 125,'Nivel 1', 151,'Nivel 2', 179,'Nivel 3', 163,'Nivel 3', 205,'Nivel 4','B2', 182,'Nivel 3', 144,'Nivel 2', 136,'Nivel 2','ACTIVO','2025-06-15'),
  -- 3 PARRA EK20183040545 puntaje=164
  (3,'EK20183040545','164','Nivel 3', 159,'Nivel 3', 172,'Nivel 3', 182,'Nivel 3', 142,'Nivel 2', 165,'Nivel 3','A2', 167,'Nivel 3', 132,'Nivel 2', 148,'Nivel 2','ACTIVO','2025-06-15'),
  -- 4 ANAYA EK20183025381 puntaje=160
  (4,'EK20183025381','160','Nivel 3', 146,'Nivel 2', 199,'Nivel 4', 157,'Nivel 3', 149,'Nivel 2', 147,'Nivel 2','A2', 174,'Nivel 3', 127,'Nivel 2', 171,'Nivel 3','ACTIVO','2025-06-15'),
  -- 5 FLOR EK20183025335 puntaje=160
  (5,'EK20183025335','160','Nivel 3', 198,'Nivel 4', 153,'Nivel 2', 147,'Nivel 2', 157,'Nivel 3', 146,'Nivel 2','A2', 168,'Nivel 3', 114,'Nivel 1', 160,'Nivel 3','ACTIVO','2025-06-15'),
  -- 6 GARCIA EK20183122648 puntaje=157
  (6,'EK20183122648','157','Nivel 3', 179,'Nivel 3', 172,'Nivel 3', 158,'Nivel 3', 140,'Nivel 2', 136,'Nivel 2','A1', 128,'Nivel 2', 121,'Nivel 1', 142,'Nivel 2','ACTIVO','2025-06-15'),
  -- 7 MANOSALVA EK20183064605 puntaje=153
  (7,'EK20183064605','153','Nivel 2', 115,'Nivel 1', 152,'Nivel 2', 159,'Nivel 3', 172,'Nivel 3', 165,'Nivel 3','A2', 142,'Nivel 2', 118,'Nivel 1', 119,'Nivel 1','ACTIVO','2025-06-15'),
  -- 8 MENDOZA EK20183187351 puntaje=151
  (8,'EK20183187351','151','Nivel 2', 132,'Nivel 2', 123,'Nivel 1', 125,'Nivel 1', 169,'Nivel 3', 204,'Nivel 4','B2', 173,'Nivel 3', 127,'Nivel 2', 171,'Nivel 3','ACTIVO','2025-06-15'),
  -- 9 BELTRAN EK20183233820 puntaje=150
  (9,'EK20183233820','150','Nivel 2',  86,'Nivel 1', 187,'Nivel 3', 160,'Nivel 3', 171,'Nivel 3', 148,'Nivel 2','A2', 162,'Nivel 3', 125,'Nivel 1', 142,'Nivel 2','ACTIVO','2025-06-15'),
  -- 10 SANTAMARIA EK20183030016 puntaje=150
  (10,'EK20183030016','150','Nivel 2', 175,'Nivel 3', 149,'Nivel 2', 145,'Nivel 2', 158,'Nivel 3', 125,'Nivel 1','A1', 162,'Nivel 3',  76,'Nivel 1', 125,'Nivel 1','ACTIVO','2025-06-15'),
  -- 11 SANCHEZ EK20183047073 puntaje=149
  (11,'EK20183047073','149','Nivel 2', 209,'Nivel 4', 143,'Nivel 2', 117,'Nivel 1', 129,'Nivel 2', 147,'Nivel 2','A2', 137,'Nivel 2', 125,'Nivel 1', 136,'Nivel 2','ACTIVO','2025-06-15'),
  -- 12 ROMERO EK20183236451 puntaje=146
  (12,'EK20183236451','146','Nivel 2',  93,'Nivel 1', 183,'Nivel 3', 155,'Nivel 2', 164,'Nivel 3', 133,'Nivel 2','A1', 174,'Nivel 3', 130,'Nivel 2', 154,'Nivel 2','ACTIVO','2025-06-15'),
  -- 13 LUNA EK20183041714 puntaje=141
  (13,'EK20183041714','141','Nivel 2', 125,'Nivel 1', 157,'Nivel 3', 138,'Nivel 2', 135,'Nivel 2', 152,'Nivel 2','A2', 176,'Nivel 3', 128,'Nivel 2', 165,'Nivel 3','ACTIVO','2025-06-15'),
  -- 14 TRIANA EK20183187801 puntaje=141
  (14,'EK20183187801','141','Nivel 2', 150,'Nivel 2', 136,'Nivel 2', 145,'Nivel 2', 150,'Nivel 2', 126,'Nivel 2','A1', 148,'Nivel 2', 129,'Nivel 2', 131,'Nivel 2','ACTIVO','2025-06-15'),
  -- 15 SUAREZ EK20183176566 puntaje=140
  (15,'EK20183176566','140','Nivel 2', 128,'Nivel 2', 146,'Nivel 2', 146,'Nivel 2', 132,'Nivel 2', 147,'Nivel 2','A2', 130,'Nivel 2', 110,'Nivel 1', 125,'Nivel 1','ACTIVO','2025-06-15'),
  -- 16 GARCIA EK20183204427 puntaje=139
  (16,'EK20183204427','139','Nivel 2', 129,'Nivel 2', 138,'Nivel 2', 148,'Nivel 2', 146,'Nivel 2', 135,'Nivel 2','A1', 109,'Nivel 1', 107,'Nivel 1', 131,'Nivel 2','ACTIVO','2025-06-15'),
  -- 17 PINZON EK20183196280 puntaje=138
  (17,'EK20183196280','138','Nivel 2', 153,'Nivel 2', 123,'Nivel 1', 127,'Nivel 2', 147,'Nivel 2', 140,'Nivel 2','A1', 145,'Nivel 2', 143,'Nivel 2', 160,'Nivel 3','ACTIVO','2025-06-15'),
  -- 18 JAIMES EK20183173799 puntaje=137
  (18,'EK20183173799','137','Nivel 2', 166,'Nivel 3', 157,'Nivel 3', 124,'Nivel 1', 100,'Nivel 1', 140,'Nivel 2','A1', 100,'Nivel 1', 105,'Nivel 1', 113,'Nivel 1','ACTIVO','2025-06-15'),
  -- 19 NIÑO EK20183009565 puntaje=134
  (19,'EK20183009565','134','Nivel 2', 165,'Nivel 3', 137,'Nivel 2', 136,'Nivel 2', 118,'Nivel 1', 116,'Nivel 1','A0', 146,'Nivel 2', 122,'Nivel 1', 154,'Nivel 2','ACTIVO','2025-06-15'),
  -- 20 FABIAN EK20183117756 puntaje=133
  (20,'EK20183117756','133','Nivel 2', 139,'Nivel 2',  93,'Nivel 1', 168,'Nivel 3', 150,'Nivel 2', 114,'Nivel 1','A0', 102,'Nivel 1', 123,'Nivel 1',  94,'Nivel 1','ACTIVO','2025-06-15'),
  -- 21 HERNANDEZ EK20183044579 puntaje=132
  (21,'EK20183044579','132','Nivel 2', 116,'Nivel 1', 166,'Nivel 3', 136,'Nivel 2', 104,'Nivel 1', 140,'Nivel 2','A1', 158,'Nivel 3', 125,'Nivel 1', 154,'Nivel 2','ACTIVO','2025-06-15'),
  -- 22 LARIOS EK20183045760 puntaje=131
  (22,'EK20183045760','131','Nivel 2', 149,'Nivel 2', 123,'Nivel 1', 129,'Nivel 2', 121,'Nivel 1', 131,'Nivel 2','A1', 101,'Nivel 1', 102,'Nivel 1', 165,'Nivel 3','ACTIVO','2025-06-15'),
  -- 23 CALDERON EK20183034044 puntaje=130
  (23,'EK20183034044','130','Nivel 2', 127,'Nivel 2', 147,'Nivel 2', 134,'Nivel 2', 111,'Nivel 1', 131,'Nivel 2','A1',  65,'Nivel 1', 112,'Nivel 1',  94,'Nivel 1','ACTIVO','2025-06-15'),
  -- 24 VILLARREAL EK20183041521 puntaje=129
  (24,'EK20183041521','129','Nivel 2',  96,'Nivel 1', 162,'Nivel 3', 114,'Nivel 1', 131,'Nivel 2', 144,'Nivel 2','A1', 122,'Nivel 1', 112,'Nivel 1', 131,'Nivel 2','ACTIVO','2025-06-15'),
  -- 25 RESTREPO EK20183027436 puntaje=126
  (25,'EK20183027436','126','Nivel 2',  81,'Nivel 1', 134,'Nivel 2', 126,'Nivel 2', 149,'Nivel 2', 139,'Nivel 2','A1', 127,'Nivel 2', 136,'Nivel 2', 142,'Nivel 2','ACTIVO','2025-06-15'),
  -- 26 CACERES EK20183031592 puntaje=125
  (26,'EK20183031592','125','Nivel 1', 124,'Nivel 1', 135,'Nivel 2', 108,'Nivel 1',  92,'Nivel 1', 165,'Nivel 3','A2', 132,'Nivel 2', 104,'Nivel 1', 131,'Nivel 2','ACTIVO','2025-06-15'),
  -- 27 TABARES EK20183004153 puntaje=124
  (27,'EK20183004153','124','Nivel 1', 131,'Nivel 2', 131,'Nivel 2', 107,'Nivel 1',  88,'Nivel 1', 162,'Nivel 3','A2', 136,'Nivel 2', 112,'Nivel 1', 148,'Nivel 2','ACTIVO','2025-06-15'),
  -- 28 NARANJO EK20183030783 puntaje=122
  (28,'EK20183030783','122','Nivel 1', 166,'Nivel 3', 113,'Nivel 1', 113,'Nivel 1', 112,'Nivel 1', 106,'Nivel 1','A0', 135,'Nivel 2', 117,'Nivel 1', 119,'Nivel 1','ACTIVO','2025-06-15'),
  -- 29 PRADA EK20183024754 puntaje=122
  (29,'EK20183024754','122','Nivel 1', 119,'Nivel 1', 125,'Nivel 1', 137,'Nivel 2', 107,'Nivel 1', 123,'Nivel 1','A1',  83,'Nivel 1', 104,'Nivel 1', 119,'Nivel 1','ACTIVO','2025-06-15'),
  -- 30 VARGAS EK20183186200 puntaje=114
  (30,'EK20183186200','114','Nivel 1',  95,'Nivel 1', 120,'Nivel 1', 151,'Nivel 2',  86,'Nivel 1', 119,'Nivel 1','A0', 149,'Nivel 2', 103,'Nivel 1', 119,'Nivel 1','ACTIVO','2025-06-15'),
  -- 31 TORRES EK20183182410 puntaje=113
  (31,'EK20183182410','113','Nivel 1', 109,'Nivel 1', 105,'Nivel 1', 104,'Nivel 1', 103,'Nivel 1', 142,'Nivel 2','A1', 102,'Nivel 1', 135,'Nivel 2',  80,'Nivel 1','ACTIVO','2025-06-15'),
  -- 32 ORTIZ EK20183213735 puntaje=107
  (32,'EK20183213735','107','Nivel 1', 128,'Nivel 2',  81,'Nivel 1', 107,'Nivel 1', 102,'Nivel 1', 119,'Nivel 1','A0', 130,'Nivel 2', 111,'Nivel 1', 125,'Nivel 1','ACTIVO','2025-06-15'),
  -- 33 VILLAMIZAR EK20183065220 puntaje=106
  (33,'EK20183065220','106','Nivel 1', 134,'Nivel 2',  96,'Nivel 1',  92,'Nivel 1', 110,'Nivel 1',  97,'Nivel 1','A0',  83,'Nivel 1', 107,'Nivel 1', 119,'Nivel 1','ACTIVO','2025-06-15'),
  -- 34 RESTREPO EK20183028123 puntaje=96
  (34,'EK20183028123', '96','Nivel 1',   0,'Nivel 1', 117,'Nivel 1', 122,'Nivel 1', 105,'Nivel 1', 137,'Nivel 2','A1', 157,'Nivel 3',  96,'Nivel 1', 131,'Nivel 2','ACTIVO','2025-06-15')
  -- Nota: HIGUERA (id=35) y MATIZ (id=36) tienen estado ANULADO, no se insertan resultados
ON CONFLICT DO NOTHING;
