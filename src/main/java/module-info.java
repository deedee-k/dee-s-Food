module com.example.assign1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens com.example.assign1 to javafx.fxml;
    exports com.example.assign1;
}