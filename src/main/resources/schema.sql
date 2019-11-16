create table if not exists places (
    id serial primary key,
    title varchar(200) not null,
    city varchar(60) not null,
    category varchar(40) not null,
    tags varchar(200) not null,
    description text not null,
    lat double precision not null,
    lon double precision not null,
    visit_minutes int not null default 40,
    popularity int not null default 50
);

create unique index if not exists places_title_city on places (title, city);
