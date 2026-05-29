-- 1. إدخال بيانات المسابقات الرسمية في موريتانيا (Concours)
INSERT INTO concours (id, titre, description, date_concours) VALUES (1, 'Concours d d''Entrée Master MIAGE - Mauritanie', 'Concours officiel d d''accès au Master Méthodes Informatiques Appliquées à la Gestion des Entreprises.', '2026-09-15');
INSERT INTO concours (id, titre, description, date_concours) VALUES (2, 'Concours d d''Entrée Licence DAII - Mauritanie', 'Concours d d''accès à la Licence en Développement d d''Applications et Informatique Industrielle.', '2026-09-18');
INSERT INTO concours (id, titre, description, date_concours) VALUES (3, 'Baccalauréat National Mauritanien', 'Examen national officiel du Baccalauréat pour les séries Scientifiques (D) et Mathématiques (C).', '2026-06-22');

-- 2. إدخال المواد والامتحانات المقررة لكل مسابقة (Épreuves)
-- مواد مسابقة ماستر MIAGE (concours_id = 1)
INSERT INTO epreuve (id, nom_matiere, coefficient, concours_id) VALUES (1, 'Base de Données & SQL', 3, 1);
INSERT INTO epreuve (id, nom_matiere, coefficient, concours_id) VALUES (2, 'Algorithmique & Java', 4, 1);

-- مواد مسابقة رخصة DAII (concours_id = 2)
INSERT INTO epreuve (id, nom_matiere, coefficient, concours_id) VALUES (3, 'Architecture des Ordinateurs', 3, 2);
INSERT INTO epreuve (id, nom_matiere, coefficient, concours_id) VALUES (4, 'Programmation C/C++', 4, 2);

-- مواد مسابقة الباكلوريا الوطنية (concours_id = 3)
INSERT INTO epreuve (id, nom_matiere, coefficient, concours_id) VALUES (5, 'Mathématiques', 9, 3);
INSERT INTO epreuve (id, nom_matiere, coefficient, concours_id) VALUES (6, 'Sciences Physiques', 6, 3);