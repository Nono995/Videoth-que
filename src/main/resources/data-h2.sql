use videotheque_schema;

/* Categories */
insert into category(id, name) values(1, 'Action');
insert into category(id, name) values(2, 'Drame');
insert into category(id, name) values(3, 'Science-Fiction');
insert into category(id, name) values(4, 'Comedie');
insert into category(id, name) values(5, 'Animation');

/* Acteurs */
insert into actor(id, name, bio) values(1, 'Leonardo DiCaprio', 'Acteur americain ne le 11 novembre 1974 a Los Angeles.');
insert into actor(id, name, bio) values(2, 'Brad Pitt', 'Acteur americain ne le 18 decembre 1963.');
insert into actor(id, name, bio) values(3, 'Keanu Reeves', 'Acteur canadien ne le 2 septembre 1964.');
insert into actor(id, name, bio) values(4, 'Tom Hanks', 'Acteur americain ne le 9 juillet 1956.');
insert into actor(id, name, bio) values(5, 'Meryl Streep', 'Actrice americaine nee le 22 juin 1949.');
insert into actor(id, name, bio) values(6, 'Robert De Niro', 'Acteur americain ne le 17 aout 1943.');
insert into actor(id, name, bio) values(7, 'Scarlett Johansson', 'Actrice americaine nee le 22 novembre 1984.');
insert into actor(id, name, bio) values(8, 'Chris Hemsworth', 'Acteur australien ne le 11 aout 1983.');
insert into actor(id, name, bio) values(9, 'Margot Robbie', 'Actrice australienne nee le 2 juillet 1990.');
insert into actor(id, name, bio) values(10, 'Timothee Chalamet', 'Acteur franco-americain ne le 27 decembre 1995.');

/* Films */
insert into film(id, title, release_year, description, release_date, duration, category_id) values(1, 'Titanic', 1997, 'Histoire damour tragique sur le paquebot Titanic.', '1997-12-19', 194, 2);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(2, 'Inception', 2010, 'Un voleur penetre les reves pour voler des secrets.', '2010-07-16', 148, 3);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(3, 'The Matrix', 1999, 'Neo decouvre que sa realite est une simulation.', '1999-03-31', 136, 3);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(4, 'Fight Club', 1999, 'Un homme cree un club de combat clandestin.', '1999-10-15', 139, 1);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(5, 'Forrest Gump', 1994, 'Vie extraordinaire de Forrest Gump.', '1994-07-06', 142, 2);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(6, 'The Dark Knight', 2008, 'Batman affronte le Joker dans Gotham.', '2008-07-18', 152, 1);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(7, 'La La Land', 2016, 'Histoire damour musicale a Los Angeles.', '2016-12-07', 128, 4);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(8, 'Avengers Endgame', 2019, 'Les heros Marvel contre Thanos.', '2019-04-24', 181, 1);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(9, 'Parasite', 2019, 'Une famille pauvre infiltre une famille riche.', '2019-05-30', 132, 2);
insert into film(id, title, release_year, description, release_date, duration, category_id) values(10, 'Dune', 2021, 'Paul Atreides lutte pour Arrakis.', '2021-09-15', 155, 3);

/* Relations film_actor */
insert into film_actor (film_id, actor_id) values (1,1);
insert into film_actor (film_id, actor_id) values (2,1);
insert into film_actor (film_id, actor_id) values (3,3);
insert into film_actor (film_id, actor_id) values (4,2);
insert into film_actor (film_id, actor_id) values (5,4);
insert into film_actor (film_id, actor_id) values (6,2);
insert into film_actor (film_id, actor_id) values (7,5);
insert into film_actor (film_id, actor_id) values (8,8);
insert into film_actor (film_id, actor_id) values (9,10);
insert into film_actor (film_id, actor_id) values (10,10);

