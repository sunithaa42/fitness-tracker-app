package com.example.fitnesstracker;

import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.ui.BodyMeasurementForm;
import com.example.fitnesstracker.ui.ProgressGraph;
import com.example.fitnesstracker.ui.WorkoutForm;
import com.example.fitnesstracker.util.HibernateUtil;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.hibernate.Session;

public class HelloApplication extends Application {

    private User currentUser; // Logged-in user
    private VBox root; // Main layout
    private BodyMeasurementForm measurementForm;
    private WorkoutForm workoutForm;
    private ProgressGraph progressGraph;
    private Label userIdLabel;
    private TextField userIdField;
    private Button loginButton;
    private Label errorLabel;
    private Label titleLabel;
    private Button logoutButton;

    @Override
    public void start(Stage primaryStage) {
        // Create UI components for user ID input
        userIdLabel = new Label("Enter User ID:");
        userIdField = new TextField();
        userIdField.setPromptText("e.g., 1");
        loginButton = new Button("Login");
        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        // Create main UI components (initially disabled)
        titleLabel = new Label("Fitness Tracker");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        workoutForm = new WorkoutForm();
        workoutForm.setDisable(true); // Disable until user logs in

        measurementForm = new BodyMeasurementForm();
        measurementForm.setDisable(true); // Disable until user logs in

        progressGraph = new ProgressGraph();
        progressGraph.setDisable(true); // Disable until user logs in

        // Create logout button (not added yet)
        logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> handleLogout());

        // Layout: VBox with padding and spacing
        root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(userIdLabel, userIdField, loginButton, errorLabel);

        // Login button action
        loginButton.setOnAction(e -> {
            try {
                String userIdText = userIdField.getText().trim();
                if (userIdText.isEmpty()) {
                    errorLabel.setText("Please enter a User ID.");
                    return;
                }
                Long userId = Long.parseLong(userIdText);
                if (userId <= 0) {
                    errorLabel.setText("User ID must be a positive number.");
                    return;
                }

                // Attempt to log in with the entered userId
                simulateLogin(userId);
                if (currentUser != null) {
                    // Create HBox for title and logout button
                    HBox headerBox = new HBox(10);
                    headerBox.setAlignment(Pos.CENTER_RIGHT);
                    headerBox.getChildren().add(logoutButton);

                    // Update UI: Show only title, logout button, and forms
                    root.getChildren().clear();
                    root.getChildren().addAll(titleLabel, headerBox, workoutForm, measurementForm, progressGraph);

                    // Enable forms and set user
                    workoutForm.setCurrentUser(currentUser);
                    measurementForm.setCurrentUser(currentUser);
                    progressGraph.setCurrentUserId(currentUser.getUserId());
                    workoutForm.setDisable(false);
                    measurementForm.setDisable(false);
                    progressGraph.setDisable(false);
                    errorLabel.setText(""); // Clear error
                } else {
                    errorLabel.setText("User with USERID " + userId + " not found. Please run sample_data.sql.");
                }
            } catch (NumberFormatException ex) {
                errorLabel.setText("Please enter a valid User ID (numeric).");
            } catch (Exception ex) {
                errorLabel.setText("Error logging in: " + ex.getMessage());
            }
        });

        // Scene and stage setup
        Scene scene = new Scene(root, 900, 700);
        primaryStage.setTitle("Fitness Tracker Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Fetches a user from the database based on the provided userId.
     * @param userId The ID of the user to log in as.
     */
    private void simulateLogin(Long userId) {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            try {
                currentUser = session.find(User.class, userId);
                if (currentUser == null) {
                    System.err.println("User with USERID " + userId + " not found. Please run sample_data.sql first.");
                } else {
                    System.out.println("User logged in: " + currentUser.getUsername());
                }
            } finally {
                session.close();
            }
        } catch (Exception e) {
            System.err.println("Error simulating login: " + e.getMessage());
            currentUser = null;
        }
    }

    /**
     * Handles logout by resetting the UI to show only user ID input and login button.
     */
    private void handleLogout() {
        // Clear current user
        currentUser = null;

        // Reset forms
        workoutForm.setCurrentUser(null);
        measurementForm.setCurrentUser(null);
        progressGraph.setCurrentUserId(null);
        workoutForm.setDisable(true);
        measurementForm.setDisable(true);
        progressGraph.setDisable(true);

        // Reset UI to login screen with only user ID input and login button
        root.getChildren().clear();
        root.getChildren().addAll(userIdLabel, userIdField, loginButton, errorLabel);
        userIdField.setText("");
        userIdField.setDisable(false);
        loginButton.setDisable(false);
        errorLabel.setText("");
    }

    @Override
    public void stop() {
        // Clean up Hibernate resources on app close
        HibernateUtil.shutdown();
    }

    public static void main(String[] args) {
        launch(args);
    }
}