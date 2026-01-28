CREATE TABLE users
(
    id     integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre varchar(100) NOT NULL,
    ciudad varchar(100),
    edad   integer
);