-- Q1. List Asha's courses and grades.
SELECT
    s.name AS student_name,
    c.title AS course_title,
    e.grade
FROM enrollments AS e
INNER JOIN students AS s ON s.id = e.student_id
INNER JOIN courses AS c ON c.id = e.course_id
WHERE s.email = 'asha@uni.edu'
ORDER BY c.code;


-- Q2. List every student, including those with no enrollments.
SELECT
    s.name AS student_name,
    c.title AS course_title,
    e.grade
FROM students AS s
LEFT JOIN enrollments AS e ON e.student_id = s.id
LEFT JOIN courses AS c ON c.id = e.course_id
ORDER BY s.name, c.code;

-- Q3. Find courses with no enrollments.
SELECT
    c.code AS course_code,
    c.title AS course_title
FROM courses AS c
LEFT JOIN enrollments AS e ON e.course_id = c.id
WHERE e.id IS NULL
ORDER BY c.code;
