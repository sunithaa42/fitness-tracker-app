package com.example.fitnesstracker.ui;

import com.example.fitnesstracker.model.BodyMeasurement;
import com.example.fitnesstracker.model.Workout;
import com.example.fitnesstracker.service.BodyMeasurementService;
import com.example.fitnesstracker.service.WorkoutService;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

import java.util.List;

public class ProgressGraph extends LineChart<Number, Number> {
    private final WorkoutService workoutService = new WorkoutService();
    private final BodyMeasurementService measurementService = new BodyMeasurementService();
    private Long currentUserId;

    public ProgressGraph() {
        super(new NumberAxis(), new NumberAxis());
        setTitle("Fitness Progress");
        getXAxis().setLabel("Days");
        getYAxis().setLabel("Value");
        setAnimated(false);  // Disable animation for better performance
    }

    /**
     * Sets the current user ID and updates the graph with their data.
     * @param userId The ID of the user to display progress for.
     */
    public void setCurrentUserId(Long userId) {
        this.currentUserId = userId;
        updateGraph();
    }

    /**
     * Updates the graph with the latest data for workouts and measurements.
     * Clears existing data and adds new series for calories burned, weight, and BMI.
     */
    public void updateGraph() {
        if (currentUserId == null) return;

        getData().clear();

        // Series for calories burned from workouts
        XYChart.Series<Number, Number> caloriesSeries = new XYChart.Series<>();
        caloriesSeries.setName("Calories Burned");
        List<Workout> workouts = workoutService.getWorkoutsByUser(currentUserId);
        for (int i = 0; i < workouts.size(); i++) {
            caloriesSeries.getData().add(new XYChart.Data<>(i + 1, workouts.get(i).getCaloriesBurned()));
        }

        // Series for weight from body measurements
        XYChart.Series<Number, Number> weightSeries = new XYChart.Series<>();
        weightSeries.setName("Weight (kg)");
        List<BodyMeasurement> measurements = measurementService.getMeasurementsByUser(currentUserId);
        for (int i = 0; i < measurements.size(); i++) {
            Double weight = measurements.get(i).getWeightKg();
            if (weight != null) {
                weightSeries.getData().add(new XYChart.Data<>(i + 1, weight));
            }
        }

        // Series for BMI from body measurements
        XYChart.Series<Number, Number> bmiSeries = new XYChart.Series<>();
        bmiSeries.setName("BMI");
        for (int i = 0; i < measurements.size(); i++) {
            Double bmi = measurements.get(i).getBmi();
            if (bmi != null) {
                bmiSeries.getData().add(new XYChart.Data<>(i + 1, bmi));
            }
        }

        // Add all series to the chart
        getData().addAll(caloriesSeries, weightSeries, bmiSeries);
    }
}