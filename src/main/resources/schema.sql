CREATE SCHEMA videotheque_schema AUTHORIZATION SA;

use videotheque_schema;

CREATE TABLE actor (
    id bigint PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    bio VARCHAR(255)
);

CREATE TABLE category (
    id bigint PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE film (
    id bigint PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(70) NOT NULL UNIQUE,
    release_year INTEGER,
    description VARCHAR(255),
    release_date DATE,
    duration INTEGER,
    category_id bigint,
    foreign key (category_id) references category(id)
);


CREATE TABLE film_actor (
    film_id bigint,
    actor_id bigint,
    primary key (film_id, actor_id),
    foreign key (film_id) references film(id),
    foreign key (actor_id) references actor(id)
);
