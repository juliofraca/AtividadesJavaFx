module com.example.jogoadivinharfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.jogoadivinharfx to javafx.fxml;
    exports com.example.jogoadivinharfx;
}