SELECT id, name, email, year
FROM students
WHERE id = 3;

INSERT INTO students (name, email, year)
VALUES ('Dev Patel', 'dev@nsut.ac.in', 1)
RETURNING id;

UPDATE students
SET name = 'Meera I.', year = 2
WHERE id = 3
RETURNING id, name, year;

SELECT COUNT(*) AS student_count
FROM students;

DELETE FROM students
WHERE id = 6 AND email = 'dev@nsut.ac.in'
RETURNING id, name;

INSERT INTO students (name, email, year)
VALUES ('X', 'ASHA@nsut.ac.in', 1);

INSERT INTO students (name, email, year)
VALUES ('Y', 'y@x.com', 5);

INSERT INTO students (email, year)
VALUES ('z@x.com', 1);

INSERT INTO students (id, name, email, year)
VALUES (99, 'Q', 'q@x.com', 1);

SELECT name, email, created_at
FROM students
WHERE email ILIKE '%@gmail.com'
ORDER BY created_at DESC, id DESC;

SELECT id, name, created_at
FROM students
ORDER BY created_at ASC, id ASC
LIMIT 2;

UPDATE students
SET name = 'Rohan M.'
WHERE id = 2
RETURNING id, name;
