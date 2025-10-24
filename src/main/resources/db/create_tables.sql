-- Sequence for auto-incrementing IDs
CREATE SEQUENCE user_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE workout_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE measurement_seq START WITH 1 INCREMENT BY 1;

-- User table
CREATE TABLE users (
    user_id NUMBER DEFAULT user_seq.NEXTVAL CONSTRAINT pk_user PRIMARY KEY,
    username VARCHAR2(50) UNIQUE NOT NULL,
    email VARCHAR2(100) UNIQUE NOT NULL,
    passwordhash VARCHAR2(255) NOT NULL,  -- Store hashed passwords for security
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Workout table
CREATE TABLE workouts (
    workout_id NUMBER DEFAULT workout_seq.NEXTVAL CONSTRAINT pk_workouts PRIMARY KEY,
    user_id NUMBER NOT NULL,
    workout_date DATE NOT NULL,
    workout_type VARCHAR2(50) NOT NULL,  -- e.g., 'Running', 'Weightlifting'
    duration_minutes NUMBER NOT NULL,    -- Duration in minutes
    calories_burned NUMBER NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- BodyMeasurement table
CREATE TABLE body_measurements (
    measurement_id NUMBER DEFAULT measurement_seq.NEXTVAL CONSTRAINT pk_measurements PRIMARY KEY,
    user_id NUMBER NOT NULL,
    measurement_date DATE NOT NULL,
    weight_kg NUMBER(5,2),      -- Weight in kg
    height_cm NUMBER(5,2),      -- Height in cm (static or updated)
    bmi NUMBER(4,2),            -- BMI calculated as weight/(height^2) * 10000
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Indexes for performance (e.g., on dates for progress queries)
CREATE INDEX idx_workouts_user_date ON workouts(user_id, workout_date);
CREATE INDEX idx_measurements_user_date ON body_measurements(user_id, measurement_date);


drop index idx_measurements_user_date;
 drop index idx_workouts_user_date;

drop table users;
drop table body_measurements;
drop table workouts;



SQL> desc users;
 Name                                      Null?    Type
 ----------------------------------------- -------- ----------------------------
 USER_ID                                   NOT NULL NUMBER
 FIRST_NAME                                NOT NULL VARCHAR2(50)
 LAST_NAME                                 NOT NULL VARCHAR2(50)
 EMAIL                                     NOT NULL VARCHAR2(100)
 HIRE_DATE                                          DATE
 SALARY                                             NUMBER(10,2)