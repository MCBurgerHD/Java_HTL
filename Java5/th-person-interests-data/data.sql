INSERT INTO interests (description)VALUES ('Reading');
INSERT INTO interests (description) VALUES ('Trains');
INSERT INTO interests (description) VALUES ('Soccer');
INSERT INTO interests (description) VALUES ('Gaming');
INSERT INTO interests (description) VALUES ('Programming');
INSERT INTO interests (description) VALUES ('Crypto');


INSERT INTO persons (first_name, last_name, date_of_birth, sex) VALUES ('Alfred', 'Adler', '1999-03-27', 'MALE');
INSERT INTO persons (first_name, last_name, date_of_birth, sex) VALUES ('Birgit', 'Bauer', '1999-03-27', 'FEMALE');
INSERT INTO persons (first_name, last_name, date_of_birth, sex) VALUES ('Claudia', 'Christ', '1999-03-27', 'DIVERSE');


INSERT INTO persons_interests (person_id, interest_id) VALUES (1, 1);
INSERT INTO persons_interests (person_id, interest_id) VALUES (1, 5);

INSERT INTO persons_interests (person_id, interest_id) VALUES (2, 1);
INSERT INTO persons_interests (person_id, interest_id) VALUES (2, 2);
INSERT INTO persons_interests (person_id, interest_id) VALUES (2, 6);