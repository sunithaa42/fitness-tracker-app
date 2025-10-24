package com.example.fitnesstracker.ui;

import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.model.Workout;
import com.example.fitnesstracker.service.WorkoutService;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.time.LocalDate;

public class WorkoutForm extends GridPane {
    private final WorkoutService workoutService = new WorkoutService();
    private User currentUser;

    public WorkoutForm() {
        setPadding(new Insets(10));
        setHgap(10);
        setVgap(10);

        // Date Picker for workout date
        Label dateLabel = new Label("Workout Date:");
        DatePicker datePicker = new DatePicker(LocalDate.now());

        // Workout type input
        Label typeLabel = new Label("Workout Type:");
        TextField typeField = new TextField();
        typeField.setPromptText("e.g., Running, Weightlifting");

        // Duration input
        Label durationLabel = new Label("Duration (minutes):");
        TextField durationField = new TextField();
        durationField.setPromptText("e.g., 30");

        // Calories burned input
        Label caloriesLabel = new Label("Calories Burned:");
        TextField caloriesField = new TextField();
        caloriesField.setPromptText("e.g., 300.0");

        // Save button
        Button saveButton = new Button("Save Workout");
        saveButton.setOnAction(e -> {
            try {
                // Validate inputs
                if (currentUser == null) {
                    showAlert("Error", "No user is logged in.");
                    return;
                }
                if (typeField.getText().isEmpty() || durationField.getText().isEmpty() || caloriesField.getText().isEmpty()) {
                    showAlert("Error", "Please fill in all fields.");
                    return;
                }

                // Parse inputs
                int duration = Integer.parseInt(durationField.getText());
                double calories = Double.parseDouble(caloriesField.getText());

                // Create and populate Workout object
                Workout workout = new Workout();
                workout.setUser(currentUser);
                workout.setWorkoutDate(datePicker.getValue());
                workout.setWorkoutType(typeField.getText());
                workout.setDurationMinutes(duration);
                workout.setCaloriesBurned(calories);

                // Save via service
                workoutService.saveWorkout(workout);

                // Clear inputs and show success
                typeField.clear();
                durationField.clear();
                caloriesField.clear();
                datePicker.setValue(LocalDate.now());
                showAlert("Success", "Workout saved successfully!");
            } catch (NumberFormatException ex) {
                showAlert("Error", "Please enter valid numbers for duration and calories.");
            } catch (Exception ex) {
                showAlert("Error", "Failed to save workout: " + ex.getMessage());
            }
        });

        // Add components to grid
        add(dateLabel, 0, 0);
        add(datePicker, 1, 0);
        add(typeLabel, 0, 1);
        add(typeField, 1, 1);
        add(durationLabel, 0, 2);
        add(durationField, 1, 2);
        add(caloriesLabel, 0, 3);
        add(caloriesField, 1, 3);
        add(saveButton, 1, 4);
    }

    /**
     * Sets the current user for the form.
     * @param user The logged-in user.
     */
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    /**
     * Helper method to show alerts.
     * @param title Alert title.
     * @param message Alert message.
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}