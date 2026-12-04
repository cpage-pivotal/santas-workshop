INSERT INTO child (name, city, standing) VALUES
    ('Ada Lovelace', 'London', 'NICE'),
    ('Linus Pauling', 'Portland', 'NICE'),
    ('Grace Hopper', 'New York', 'NICE'),
    ('Tommy Tinkerton', 'Leeds', 'NAUGHTY'),
    ('Mira Okafor', 'Lagos', 'NICE'),
    ('Kenji Watanabe', 'Osaka', 'NICE'),
    ('Pip Mischief', 'Dublin', 'NAUGHTY'),
    ('Sofia Marquez', 'Valencia', 'NICE');

INSERT INTO toy (name, category, stock) VALUES
    ('Rocking horse', 'Classic', 12),
    ('Zebra plush', 'Plush', 40),
    ('yo-yo', 'Classic', 150),
    ('Telescope', 'Science', 3),
    ('Chemistry set', 'Science', 0),
    ('Wooden train', 'Classic', 25),
    ('e-reader', 'Electronics', 8),
    ('Robot kit', 'Electronics', 5),
    ('Kite', 'Outdoor', 60),
    ('Snow sled', 'Outdoor', 0);

INSERT INTO wish (child_id, toy_id, status) VALUES
    (1, 4, 'REQUESTED'),
    (1, 8, 'PACKED'),
    (2, 5, 'REQUESTED'),
    (3, 8, 'REQUESTED'),
    (3, 7, 'PACKED'),
    (4, 10, 'REQUESTED'),
    (5, 2, 'PACKED'),
    (5, 9, 'REQUESTED'),
    (6, 1, 'REQUESTED'),
    (6, 3, 'PACKED'),
    (7, 5, 'REQUESTED'),
    (8, 6, 'REQUESTED'),
    (8, 2, 'REQUESTED');
