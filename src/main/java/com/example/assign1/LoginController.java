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

public class LoginController {

    @FXML private TextField     usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label         errorLabel;
    @FXML private Button        loginButton;
    @FXML private Hyperlink     registerLink;

    private Stage stage;

    private static String loggedInUser = "";

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public static String getLoggedInUser() {
        return loggedInUser;
    }

    @FXML
    public void initialize() {
        addButtonEffects();
    }


    @FXML
    private void handleLogin() {

        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password.");
            return;
        }

        if (username.equals("admin") && password.equals("admin123")) {
            loggedInUser = "Admin";
            openMainScreen();
            return;
        }

        String name = DatabaseHelper.loginUser(username, password);

        if (name != null) {
            loggedInUser = name;
            openMainScreen();
        } else {
            showError("Incorrect username or password. Try again.");
            passwordField.clear();
            passwordField.requestFocus();
        }
    }


    @FXML
    private void goToRegister() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("Register.fxml")
            );
            Parent root = loader.load();

            RegisterController rc = loader.getController();
            rc.setStage(stage);

            stage.setScene(new Scene(root));
            stage.setTitle("Dee's Food – Register");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Open the main POS screen
    private void openMainScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("POSSystem.fxml")
            );
            Parent root = loader.load();

            stage.setScene(new Scene(root));
            stage.setTitle("Dee's Food – POS");
            stage.setResizable(false);

        } catch (Exception e) {
            showError("Could not open main screen.");
            e.printStackTrace();
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void addButtonEffects() {
        loginButton.setOnMouseEntered(e -> { loginButton.setScaleX(1.05); loginButton.setScaleY(1.05); });
        loginButton.setOnMouseExited(e ->  { loginButton.setScaleX(1.0);  loginButton.setScaleY(1.0);  });
        loginButton.setOnMousePressed(e -> { loginButton.setScaleX(0.97); loginButton.setScaleY(0.97); });
        loginButton.setOnMouseReleased(e ->{ loginButton.setScaleX(1.05); loginButton.setScaleY(1.05); });
    }
}