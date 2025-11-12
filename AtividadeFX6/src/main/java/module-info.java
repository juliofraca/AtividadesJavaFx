module com.example.atividadefx6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.atividadefx6 to javafx.fxml;
    exports com.example.atividadefx6;
}