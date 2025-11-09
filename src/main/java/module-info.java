module com.example.aang {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aang to javafx.fxml;
    exports com.example.aang;
}