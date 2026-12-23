IF DB_ID('disneymovies') IS NULL CREATE DATABASE disneymovies;
GO
USE disneymovies;
GO
IF OBJECT_ID('movies') IS NULL
CREATE TABLE movies (
    id           int         NOT NULL PRIMARY KEY,
    title        varchar(50) NOT NULL,
    director     varchar(50) NULL,
    release_year int         NULL,
    studio       varchar(50) NULL
);
GO
IF NOT EXISTS (SELECT 1 FROM movies)
INSERT INTO movies (id, title, director, release_year, studio) VALUES
    (1,  'Snow White and the Seven Dwarfs', 'David Hand',                    1937, 'Walt Disney Animation Studios'),
    (2,  'The Little Mermaid',              'Ron Clements, John Musker',     1989, 'Walt Disney Animation Studios'),
    (3,  'Beauty and the Beast',            'Gary Trousdale, Kirk Wise',     1991, 'Walt Disney Animation Studios'),
    (4,  'Aladdin',                         'Ron Clements, John Musker',     1992, 'Walt Disney Animation Studios'),
    (5,  'The Lion King',                   'Roger Allers, Rob Minkoff',     1994, 'Walt Disney Animation Studios'),
    (6,  'Toy Story',                       'John Lasseter',                 1995, 'Pixar'),
    (7,  'Finding Nemo',                    'Andrew Stanton',                2003, 'Pixar'),
    (8,  'Up',                              'Pete Docter',                   2009, 'Pixar'),
    (9,  'Tangled',                         'Nathan Greno, Byron Howard',    2010, 'Walt Disney Animation Studios'),
    (10, 'Frozen',                          'Chris Buck, Jennifer Lee',      2013, 'Walt Disney Animation Studios'),
    (11, 'Inside Out',                      'Pete Docter',                   2015, 'Pixar'),
    (12, 'Zootopia',                        'Byron Howard, Rich Moore',      2016, 'Walt Disney Animation Studios'),
    (13, 'Moana',                           'Ron Clements, John Musker',     2016, 'Walt Disney Animation Studios'),
    (14, 'Coco',                            'Lee Unkrich',                   2017, 'Pixar'),
    (15, 'Encanto',                         'Byron Howard, Jared Bush',      2021, 'Walt Disney Animation Studios');
GO
