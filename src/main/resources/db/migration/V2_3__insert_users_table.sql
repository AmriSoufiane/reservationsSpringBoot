INSERT INTO users
(login, password, firstname, lastname, email,
 langue, role, created_at)
VALUES
(
    'bob',
    '$2a$12$EyDxX5wWsrJGIyo2MFIRR.LqLmmqssUdPgwasMrG7TvZmjW9ECeLW',
    'Bob',
    'Sull',
    'bob@sull.com',
    'fr',
    'ADMIN',
    NOW()
),
(
    'anna',
    '$2a$12$lfvD1Gd7j/Js8B2b.ajwL.ztcAYRjUOExUI7rr7cxI/jKjha8l73a',
    'Anna',
    'Lyse',
    'anna.lyse@sull.com',
    'en',
    'MEMBER',
    NOW()
);