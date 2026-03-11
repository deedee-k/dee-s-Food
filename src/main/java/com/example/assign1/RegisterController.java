package com.example.assign1;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField     nameField;
    @FXML private TextField     usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label         errorLabel;
    @FXML private Label         successLabel;
    @FXML private Button        registerButton;


    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    public void initialize() {
        addButtonEffects();
    }

    @FXML
    private void handleRegister() {

        String name     = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String confirm  = confirmPasswordField.getText().trim();

        if (name.isEmpty() || username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            showError("Please fill in all fields.");
            return;
        }

        if (username.contains(" ")) {
            showError("Username cannot contain spaces.");
            return;
        }

        if (password.length() < 6) {
            showError("Password must be at least 6 characters.");
            return;
        }

        if (!password.equals(confirm)) {
            showError("Passwords do not match.");
            confirmPasswordField.clear();
            return;
        }

        if (DatabaseHelper.usernameExists(username)) {
            showError("That username is already taken. Try another.");
            return;
        }

        boolean saved = DatabaseHelper.registerUser(name, username, password);

        if (saved) {
            showSuccess("Account created! You can now log in.");
            nameField.clear();
            usernameField.clear();
            passwordField.clear();
            confirmPasswordField.clear();
        } else {
            showError("Something went wrong. Please try again.");
        }
    }

    @FXML
    private void goToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("Login.fxml")
            );
            Parent root = loader.load();

            LoginController lc = loader.getController();
            lc.setStage(stage);

            stage.setScene(new Scene(root));
            stage.setTitle("Dee's Food – Login");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void showError(String message) {
        successLabel.setVisible(false);
        successLabel.setManaged(false);
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void showSuccess(String message) {
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
        successLabel.setText(message);
        successLabel.setVisible(true);
        successLabel.setManaged(true);
    }

    private void addButtonEffects() {
        registerButton.setOnMouseEntered(e -> { registerButton.setScaleX(1.05); registerButton.setScaleY(1.05); });
        registerButton.setOnMouseExited(e ->  { registerButton.setScaleX(1.0);  registerButton.setScaleY(1.0);  });
        registerButton.setOnMousePressed(e -> { registerButton.setScaleX(0.97); registerButton.setScaleY(0.97); });
        registerButton.setOnMouseReleased(e ->{ registerButton.setScaleX(1.05); registerButton.setScaleY(1.05); });
    }
}