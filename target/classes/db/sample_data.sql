-- Sample data for users table
INSERT INTO users (username, email, passwordhash) VALUES ('john_doe', 'john@example.com', 'hashed_password_1');
INSERT INTO users (username, email, passwordhash) VALUES ('jane_smith', 'jane@example.com', 'hashed_password_2');
INSERT INTO users (username, email, passwordhash) VALUES ('alex_jones', 'alex@example.com', 'hashed_password_3');

-- Sample data for workouts table (linked to users)
INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (1, TO_DATE('2023-10-01', 'YYYY-MM-DD'), 'Running', 30, 300.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (1, TO_DATE('2023-10-03', 'YYYY-MM-DD'), 'Weightlifting', 45, 250.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (2, TO_DATE('2023-10-02', 'YYYY-MM-DD'), 'Cycling', 60, 400.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (2, TO_DATE('2023-10-04', 'YYYY-MM-DD'), 'Yoga', 50, 150.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (3, TO_DATE('2023-10-05', 'YYYY-MM-DD'), 'Swimming', 40, 350.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (3, TO_DATE('2023-10-07', 'YYYY-MM-DD'), 'Running', 25, 250.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (1, TO_DATE('2023-10-08', 'YYYY-MM-DD'), 'HIIT', 20, 200.0);

INSERT INTO workouts (user_id, workout_date, workout_type, duration_minutes, calories_burned) 
VALUES (2, TO_DATE('2023-10-09', 'YYYY-MM-DD'), 'Pilates', 35, 180.0);

-- Sample data for body_measurements table (linked to users)
INSERT INTO body_measurements (user_id, measurement_date, weight_kg, height_cm, bmi) 
VALUES (1, TO_DATE('2023-10-01', 'YYYY-MM-DD'), 75.0, 180.0, 23.15);

INSERT INTO body_measurements (user_id, measurement_date, weight_kg, height_cm, bmi) 
VALUES (1, TO_DATE('2023-10-10', 'YYYY-MM-DD'), 74.5, 180.0, 23.00);

INSERT INTO body_measurements (user_id, measurement_date, weight_kg, height_cm, bmi) 
VALUES (2, TO_DATE('2023-10-02', 'YYYY-MM-DD'), 65.0, 165.0, 23.88);

INSERT INTO body_measurements (user_id, measurement_date, weight_kg, height_cm, bmi) 
VALUES (2, TO_DATE('2023-10-11', 'YYYY-MM-DD'), 64.8, 165.0, 23.81);

INSERT INTO body_measurements (user_id, measurement_date, weight_kg, height_cm, bmi) 
VALUES (3, TO_DATE('2023-10-05', 'YYYY-MM-DD'), 80.0, 175.0, 26.12);

INSERT INTO body_measurements (user_id, measurement_date, weight_kg, height_cm, bmi) 
VALUES (3, TO_DATE('2023-10-12', 'YYYY-MM-DD'), 79.5, 175.0, 25.96);

-- Commit the changes
COMMIT;