insert into addresses (street, city, postal_code, country)
values ('Main Street 12', 'Vienna', '1010', 'Austria'),
       ('Baker Street 221B', 'London', 'NW1 6XE', 'United Kingdom'),
       ('Fifth Avenue 678', 'New York', '10019', 'USA'),
       ('Rue de Rivoli 45', 'Paris', '75001', 'France'),
       ('Rue de Rivoli 46', 'Paris', '75001', 'France'),
       ('Gran Via 34', 'Madrid', '28013', 'Spain'),
       ('Piazza Navona 10', 'Rome', '00186', 'Italy'),
       ('Damrak 1', 'Amsterdam', '1012 LG', 'Netherlands'),
       ('Karlstrasse 89', 'Munich', '80331', 'Germany'),
       ('La Rambla 50', 'Barcelona', '08002', 'Spain');

insert into persons (last_name, first_name, birth_date, email, phone_number, address_id)
values ('Bauer', 'Barbara', '1985-03-12', 'barbara.bauer85@example.com', '0664 1234567', 1),
       ('Bauer', 'Christoph', '1978-09-25', 'christoph.bauer78@example.com', '0676 9876543', 2),
       ('Denk', 'Christian', '1990-05-18', 'christian.denk90@example.com', '0650 1112223', 3),
       ('Hamberger', 'Claudia', '1982-11-02', NULL, '0660 5556677', 4),
       ('Hofer', 'Barbara', '1995-01-22', 'barbara.hofer95@example.com', '0680 2345678', 4),
       ('Imbacher', 'Gustav', '1973-07-10', 'gustav.imbacher73@example.com', '0699 8765432', 5),
       ('Hofer', 'Andreas', '1988-12-15', 'andreas.hofer88@example.com', '0664 7654321', 6),
       ('Langberger', 'Armin', '1993-04-30', NULL, '0677 1231234', 7),
       ('Maurer', 'Daniel', '1980-06-05', 'daniel.maurer80@example.com', '0650 5551122', 8),
       ('Strasser', 'Julia', '1996-09-11', 'julia.strasser96@example.com', '0681 9998887', 9),
       ('Tomanek', 'Florian', '1987-08-20', 'florian.tomanek87@example.com', '0676 3456789', 10),
       ('Schuster', 'Elisabeth', '1975-02-14', 'elisabeth.schuster75@example.com', '0664 5678901', 10);