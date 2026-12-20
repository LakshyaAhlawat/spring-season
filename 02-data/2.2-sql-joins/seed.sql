INSERT INTO students (name, email, year) VALUES
    ('Asha Rao',      'asha@uni.edu',  3),
    ('Rohan Mehta',   'rohan@uni.edu', 2),
    ('Priya Singh',   'priya@uni.edu', 3),
    ('Kabir Das',     'kabir@uni.edu', 1),
    ('Meera Iyer',    'meera@uni.edu', 4),
    ('Dev Malhotra',  'dev@uni.edu',   1);

INSERT INTO courses (code, title, credits) VALUES
    ('ECE301', 'Signals and Systems', 4),
    ('CSE201', 'Data Structures',     4),
    ('CSE305', 'Databases',           3),
    ('MTH101', 'Calculus',            4),
    ('HUM110', 'Technical Writing',   2);

INSERT INTO enrollments (student_id, course_id, grade) VALUES
    (1, 1, 85), (1, 3, 92), (1, 2, 78),   -- Asha
    (2, 2, 64), (2, 4, NULL),             -- Rohan
    (3, 1, 71), (3, 3, 88),               -- Priya
    (4, 4, 55), (4, 2, NULL),             -- Kabir
    (5, 3, 95);                           -- Meera
