-- Q4. Summarize enrollment and grades for every course.
SELECT
    c.code AS course_code,
    COUNT(e.id) AS enrolled_students,
    COUNT(e.grade) AS recorded_grades,
    ROUND(AVG(e.grade), 2) AS average_grade
FROM courses AS c
LEFT JOIN enrollments AS e ON e.course_id = c.id
GROUP BY c.code
ORDER BY c.code;
