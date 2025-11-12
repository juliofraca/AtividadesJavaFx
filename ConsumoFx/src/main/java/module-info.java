module org.example.consumofx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.consumofx to javafx.fxml;
    exports org.example.consumofx;
}