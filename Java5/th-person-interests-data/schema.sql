DROP TABLE persons_interests;
DROP TABLE persons;
DROP TABLE interests;

CREATE TABLE persons
(
    id SERIAL NOT NULL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    date_of_birth DATE NOT NULL,
    sex VARCHAR(10) NOT NULL
);

CREATE TABLE interests
(
    id SERIAL NOT NULL PRIMARY KEY,
    description VARCHAR(255) NOT NULL
);

CREATE TABLE persons_interests (
    person_id BIGINT NOT NULL,
    interest_id BIGINT NOT NULL,
    PRIMARY KEY (person_id, interest_id),
    FOREIGN KEY (person_id) REFERENCES persons(id),
    FOREIGN KEY (interest_id) REFERENCES interests(id)
);