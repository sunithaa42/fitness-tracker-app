package com.example.fitnesstracker.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "workouts")
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "workout_seq")
    @SequenceGenerator(name = "workout_seq", sequenceName = "workout_seq", allocationSize = 1)
    private Long workoutId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private LocalDate workoutDate; // CORRECTED: Field type changed

    @Column(nullable = false, length = 50)
    private String workoutType;

    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false, name="caloriesBurned")
    private float caloriesBurned;

    // Default constructor (required by Hibernate)
    public Workout() {}

    // Constructor with parameters
    public Workout(User user, LocalDate workoutDate, String workoutType, Integer durationMinutes, Double caloriesBurned) { // CORRECTED: Parameter type changed
        this.user = user;
        this.workoutDate = workoutDate;
        this.workoutType = workoutType;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned.floatValue();
    }

    // Getters and Setters
    public Long getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(Long workoutId) {
        this.workoutId = workoutId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getWorkoutDate() { // CORRECTED: Return type changed
        return workoutDate;
    }

    public void setWorkoutDate(LocalDate localDate) { // CORRECTED: Parameter type changed
        this.workoutDate = localDate;
    }

    public String getWorkoutType() {
        return workoutType;
    }

    public void setWorkoutType(String workoutType) {
        this.workoutType = workoutType;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Double getCaloriesBurned() {
        return Double.valueOf(caloriesBurned);
    }

    public void setCaloriesBurned(Double caloriesBurned) {
        this.caloriesBurned = caloriesBurned.floatValue();
    }

    // toString method for debugging
    @Override
    public String toString() {
        return "Workout{" +
                "workoutId=" + workoutId +
                ", user=" + (user != null ? user.getUsername() : null) +
                ", workoutDate=" + workoutDate +
                ", workoutType='" + workoutType + '\'' +
                ", durationMinutes=" + durationMinutes +
                ", caloriesBurned=" + caloriesBurned +
                '}';
    }
}