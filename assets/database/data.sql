-- cp "/home/harena/Documents/ITU/S4/Programmation/Gestion stockage/assets/database/data.sql" /tmp/
-- \i '/tmp/data.sql'

-- TYPES DE GESTION
INSERT INTO typeGestions(nom) VALUES
('FIFO'),
('LIFO'),
('CUMP');


-- ARTICLES
INSERT INTO articles(nom, idTypeGestion) VALUES
('Biscuit', 1),
('Bonbon', 2),
('Soda', 3);


-- MOUVEMENTS POUR Biscuit FIFO
INSERT INTO mouvements(idArticle, mouvement, qnt, PU, daty) VALUES
(1, 'entree', 100, 500, '2026-05-01'),
(1, 'entree', 80, 550, '2026-05-03'),
(1, 'entree', 60, 600, '2026-05-05');

-- MOUVEMENTS POUR Bonbon LIFO
INSERT INTO mouvements(idArticle, mouvement, qnt, PU, daty) VALUES
(2, 'entree', 200, 50, '2026-05-01'),
(2, 'entree', 150, 55, '2026-05-03'),
(2, 'entree', 100, 60, '2026-05-05');

-- MOUVEMENTS POUR Soda CUMP
INSERT INTO mouvements(idArticle, mouvement, qnt, PU, daty) VALUES
(3, 'entree', 50, 1200, '2026-05-01'),
(3, 'entree', 40, 1250, '2026-05-03');
