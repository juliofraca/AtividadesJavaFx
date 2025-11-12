module com.example.atividadefx3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.atividadefx3 to javafx.fxml;
    exports com.example.atividadefx3;
}