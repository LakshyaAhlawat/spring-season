DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name       TEXT NOT NULL,
    email      TEXT NOT NULL,
    year       SMALLINT NOT NULL CHECK (year BETWEEN 1 AND 4),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE UNIQUE INDEX students_email_lower_uk ON students (lower(email));

CREATE TABLE courses (
    id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    code    TEXT NOT NULL UNIQUE CHECK (code ~ '^[A-Z]{2,4}[0-9]{3}$'),
    title   TEXT NOT NULL,
    credits SMALLINT NOT NULL CHECK (credits BETWEEN 1 AND 5)
);

CREATE TABLE enrollments (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    student_id  BIGINT NOT NULL REFERENCES students (id) ON DELETE CASCADE,
    course_id   BIGINT NOT NULL REFERENCES courses (id) ON DELETE RESTRICT,
    grade       SMALLINT CHECK (grade BETWEEN 0 AND 100),
    enrolled_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT enrollments_student_course_uk UNIQUE (student_id, course_id)
);

CREATE INDEX enrollments_course_id_idx ON enrollments (course_id);
