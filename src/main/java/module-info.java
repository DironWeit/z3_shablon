module com.example.de03 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.de03 to javafx.fxml;
    exports com.example.de03;
}