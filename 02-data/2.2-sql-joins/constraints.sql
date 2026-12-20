-- Asha is already enrolled in Databases in the lesson seed data.
BEGIN;

INSERT INTO enrollments (student_id, course_id)
VALUES (1, 3);

ROLLBACK;

-- Test 2. Try deleting a course that still has enrollments.
BEGIN;
DELETE FROM courses WHERE code = 'CSE305';
ROLLBACK;

-- Test 3. Observe what happens to Asha's enrollments when she is deleted.
BEGIN;
SELECT COUNT(*) AS before_delete FROM enrollments WHERE student_id = 1;
DELETE FROM students WHERE id = 1 AND email = 'asha@uni.edu';
SELECT COUNT(*) AS after_delete FROM enrollments WHERE student_id = 1;
ROLLBACK;

SELECT COUNT(*) AS after_rollback FROM enrollments WHERE student_id = 1;

-- Test 2. Try deleting a course that still has enrollments.
BEGIN;
DELETE FROM courses WHERE code = 'CSE305';
ROLLBACK;

-- Test 3. Observe what happens to Asha's enrollments when she is deleted.
BEGIN;
SELECT COUNT(*) AS before_delete FROM enrollments WHERE student_id = 1;
DELETE FROM students WHERE id = 1 AND email = 'asha@uni.edu';
SELECT COUNT(*) AS after_delete FROM enrollments WHERE student_id = 1;
ROLLBACK;

SELECT COUNT(*) AS after_rollback FROM enrollments WHERE student_id = 1;
