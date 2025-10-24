package com.example.fitnesstracker.service;

import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.model.Workout;
import com.example.fitnesstracker.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.List;

public class WorkoutService {

    /**
     * Saves a new workout to the database.
     * @param workout The Workout object to save.
     */
    public void saveWorkout(Workout workout) {
        System.err.println(workout.toString());
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(workout);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw new RuntimeException("Error saving workout: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Retrieves all workouts for a specific user, ordered by workout date.
     * @param userId The ID of the user.
     * @return List of Workout objects for the user.
     */
    public List<Workout> getWorkoutsByUser(Long userId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Workout> workouts = null;
        try {
            workouts = session.createQuery(
                            "FROM Workout WHERE user.userId = :userId ORDER BY workoutDate ASC",
                            Workout.class)
                    .setParameter("userId", userId)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error retrieving workouts: " + e.getMessage());
        } finally {
            session.close();
        }
        return workouts;
    }

public static void main( String[] args ) {
    	
    	WorkoutService service = new WorkoutService();
    	
    	User user = new User();
    	user.setUserId(1L);
    	Workout workout = new Workout();
    	workout.setCaloriesBurned(200d);
    	workout.setDurationMinutes(2000);
    	workout.setWorkoutDate(LocalDate.now());
    	workout.setWorkoutType("running");
    	
    	workout.setUser(user);
    	service.saveWorkout(workout);
    }
    // Optional: Add more methods as needed, e.g., updateWorkout, deleteWorkout
}

