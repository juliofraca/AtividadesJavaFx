module com.example.semafarofx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.semafarofx to javafx.fxml;
    exports com.example.semafarofx;
}