package com.example.assign1;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RestaurantController {


    @FXML private CheckBox pizzaCheck;
    @FXML private CheckBox chickenCheck;
    @FXML private CheckBox burgerCheck;
    @FXML private CheckBox sandwichCheck;

    @FXML private RadioButton icecream;
    @FXML private RadioButton cake;
    @FXML private RadioButton chococake;

    @FXML private MenuButton drinkMenu;
    @FXML private MenuItem   sprite;
    @FXML private MenuItem   coke;
    @FXML private MenuItem   juice;
    @FXML private MenuItem   noDrink;
    @FXML private Label      drinkLabel;

    // TextFields
    @FXML private TextField total;
    @FXML private TextField cash;
    @FXML private TextField change;

    // Buttons
    @FXML private Button calculate;
    @FXML private Button reset;
    @FXML private Button save;
    @FXML private Button exit;

    // Labels
    @FXML private Label timeLabel;
    @FXML private Label statusLabel;

    private String selectedDrink = "None";


    @FXML
    public void initialize() {
        startClock();
        addButtonEffects();
    }


    private void startClock() {
        Timeline clock = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeLabel.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        }));
        clock.setCycleCount(Animation.INDEFINITE);
        clock.play();
        timeLabel.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }


    @FXML private void selectSprite() {
        selectedDrink = "Sprite";
        drinkMenu.setText("✔  Sprite");
        drinkLabel.setText("Selected: Sprite  –  M15");
        drinkLabel.setStyle("-fx-text-fill: #5C7A3E; -fx-font-size: 11; -fx-font-style: italic;");
        calculateTotal();
    }

    @FXML private void selectCoke() {
        selectedDrink = "Coke";
        drinkMenu.setText("✔  Coke");
        drinkLabel.setText("Selected: Coke  –  M15");
        drinkLabel.setStyle("-fx-text-fill: #5C7A3E; -fx-font-size: 11; -fx-font-style: italic;");
        calculateTotal();
    }

    @FXML private void selectJuice() {
        selectedDrink = "Juice";
        drinkMenu.setText("✔  Juice");
        drinkLabel.setText("Selected: Juice  –  M18");
        drinkLabel.setStyle("-fx-text-fill: #5C7A3E; -fx-font-size: 11; -fx-font-style: italic;");
        calculateTotal();
    }

    @FXML private void selectNoDrink() {
        selectedDrink = "None";
        drinkMenu.setText("Select a Drink");
        drinkLabel.setText("None selected");
        drinkLabel.setStyle("-fx-text-fill: #A08060; -fx-font-size: 11; -fx-font-style: italic;");
        calculateTotal();
    }

    @FXML
    private void calculateTotal() {
        double totalAmount = 0;

        if (pizzaCheck.isSelected())    totalAmount += 70;
        if (chickenCheck.isSelected())  totalAmount += 80;
        if (burgerCheck.isSelected())   totalAmount += 65;
        if (sandwichCheck.isSelected()) totalAmount += 40;

        if (icecream.isSelected())  totalAmount += 25;
        if (cake.isSelected())      totalAmount += 30;
        if (chococake.isSelected()) totalAmount += 35;

        switch (selectedDrink) {
            case "Sprite": totalAmount += 15; break;
            case "Coke":   totalAmount += 15; break;
            case "Juice":  totalAmount += 18; break;
        }

        total.setText(String.format("%.2f", totalAmount));
        calculateChange();
    }

    @FXML
    private void calculateChange() {
        String totalText = total.getText();
        String cashText  = cash.getText().trim();

        if (totalText.isEmpty() || cashText.isEmpty()) {
            change.clear();
            return;
        }

        try {
            double totalValue   = Double.parseDouble(totalText);
            double cashPaid     = Double.parseDouble(cashText);
            double changeAmount = cashPaid - totalValue;

            if (changeAmount < 0) {
                change.setText("Short: " + String.format("%.2f", Math.abs(changeAmount)));
                change.setStyle("-fx-background-color: #FFF0F0; -fx-border-color: #C4A882; " +
                        "-fx-border-radius: 5; -fx-background-radius: 5; " +
                        "-fx-text-fill: #AA1111; -fx-font-size: 13;");
            } else {
                change.setText(String.format("%.2f", changeAmount));
                change.setStyle("-fx-background-color: #FDF6EC; -fx-border-color: #C4A882; " +
                        "-fx-border-radius: 5; -fx-background-radius: 5; " +
                        "-fx-text-fill: #3A6B20; -fx-font-size: 13; -fx-font-weight: bold;");
            }

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid number in the Cash field.");
            alert.show();
        }
    }

    @FXML
    private void resetSystem() {
        pizzaCheck.setSelected(false);
        chickenCheck.setSelected(false);
        burgerCheck.setSelected(false);
        sandwichCheck.setSelected(false);

        icecream.setSelected(false);
        cake.setSelected(false);
        chococake.setSelected(false);

        selectedDrink = "None";
        drinkMenu.setText("Select a Drink");
        drinkLabel.setText("None selected");
        drinkLabel.setStyle("-fx-text-fill: #A08060; -fx-font-size: 11; -fx-font-style: italic;");

        total.clear();
        cash.clear();
        change.clear();
        change.setStyle("-fx-background-color: #FDF6EC; -fx-border-color: #C4A882; " +
                "-fx-border-radius: 5; -fx-background-radius: 5; -fx-font-size: 13;");

        setStatus("Order cleared — ready for new customer.");
    }


    @FXML
    private void saveTransaction() {

        if (total.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Nothing to Save");
            alert.setHeaderText(null);
            alert.setContentText("Please calculate the total before saving.");
            alert.show();
            return;
        }

        calculateChange();

        try {
            double totalValue  = Double.parseDouble(total.getText());
            double cashValue   = cash.getText().isEmpty() ? 0 : Double.parseDouble(cash.getText());
            double changeValue = cashValue - totalValue;

            String dateTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

            String username = LoginController.getLoggedInUser();


            boolean saved = DatabaseHelper.saveTransaction(
                    username,
                    getSelectedFood(),
                    getSelectedDessert(),
                    selectedDrink,
                    totalValue,
                    cashValue,
                    Math.max(0, changeValue),
                    dateTime
            );

            if (saved) {
                setStatus("✔  Transaction saved to database.");
            } else {
                setStatus("⚠  Could not save to database.");
            }

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Could not save: " + e.getMessage());
            alert.show();
        }
    }

    @FXML
    private void exitSystem() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Exit");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to exit?");
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.OK) Platform.exit();
        });
    }

    private String getSelectedFood() {
        StringBuilder sb = new StringBuilder();
        if (pizzaCheck.isSelected())    sb.append("Pizza, ");
        if (chickenCheck.isSelected())  sb.append("Rice+Chicken, ");
        if (burgerCheck.isSelected())   sb.append("Burger+Chips, ");
        if (sandwichCheck.isSelected()) sb.append("Sandwich, ");
        String result = sb.toString();
        return result.isEmpty() ? "None" : result.substring(0, result.length() - 2);
    }

    private String getSelectedDessert() {
        if (icecream.isSelected())  return "Ice Cream";
        if (cake.isSelected())      return "Blackforest Cake";
        if (chococake.isSelected()) return "Chocolate Cake";
        return "None";
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    private void addButtonEffects() {
        Button[] buttons = { calculate, reset, save, exit };
        for (Button btn : buttons) {
            btn.setOnMouseEntered(e -> { btn.setScaleX(1.06); btn.setScaleY(1.06); });
            btn.setOnMouseExited(e ->  { btn.setScaleX(1.0);  btn.setScaleY(1.0);  });
            btn.setOnMousePressed(e -> { btn.setScaleX(0.96); btn.setScaleY(0.96); });
            btn.setOnMouseReleased(e ->{ btn.setScaleX(1.06); btn.setScaleY(1.06); });
        }
    }
}