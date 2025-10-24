package com.example.fitnesstracker.ui;

import com.example.fitnesstracker.model.BodyMeasurement;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.service.BodyMeasurementService;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.time.LocalDate;

public class BodyMeasurementForm extends GridPane {
    private final BodyMeasurementService measurementService = new BodyMeasurementService();
    private User currentUser;

    public BodyMeasurementForm() {
        setPadding(new Insets(10));
        setHgap(10);
        setVgap(10);

        // Date Picker for measurement date
        Label dateLabel = new Label("Measurement Date:");
        DatePicker datePicker = new DatePicker(LocalDate.now());

        // Weight input
        Label weightLabel = new Label("Weight (kg):");
        TextField weightField = new TextField();
        weightField.setPromptText("e.g., 70.5");

        // Height input
        Label heightLabel = new Label("Height (cm):");
        TextField heightField = new TextField();
        heightField.setPromptText("e.g., 175.0");

        // BMI display (calculated automatically)
        Label bmiLabel = new Label("BMI (calculated):");
        TextField bmiField = new TextField();
        bmiField.setEditable(false);  // Read-only, calculated on save

        // Save button
        Button saveButton = new Button("Save Measurement");
        saveButton.setOnAction(e -> {
            try {
                // Check if user is set
                if (currentUser == null) {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "No user is logged in.");
                    alert.showAndWait();
                    return;
                }

                // Parse inputs
                double weight = Double.parseDouble(weightField.getText());
                double height = Double.parseDouble(heightField.getText());
                double bmi = (weight / (height / 100 * height / 100));  // BMI formula: weight / (height in meters)^2

                // Create and populate BodyMeasurement object
                BodyMeasurement measurement = new BodyMeasurement();
                measurement.setUser(currentUser);
                measurement.setMeasurementDate(datePicker.getValue());
                measurement.setWeightKg(weight);
                measurement.setHeightCm(height);
                measurement.setBmi(bmi);

                // Save via service
                measurementService.saveMeasurement(measurement);

                // Update BMI field for display and clear inputs
                bmiField.setText(String.format("%.2f", bmi));
                weightField.clear();
                heightField.clear();
                datePicker.setValue(LocalDate.now());

                // Show success alert
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Measurement saved successfully!");
                alert.showAndWait();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter valid numbers for weight and height.");
                alert.showAndWait();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error saving measurement: " + ex.getMessage());
                alert.showAndWait();
            }
        });

        // Add components to grid
        add(dateLabel, 0, 0);
        add(datePicker, 1, 0);
        add(weightLabel, 0, 1);
        add(weightField, 1, 1);
        add(heightLabel, 0, 2);
        add(heightField, 1, 2);
        add(bmiLabel, 0, 3);
        add(bmiField, 1, 3);
        add(saveButton, 1, 4);
    }

    // Method to set the current user (call this from Main or a login controller)
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }
}