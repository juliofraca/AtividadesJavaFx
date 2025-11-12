module com.example.atividadefx5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.atividadefx5 to javafx.fxml;
    exports com.example.atividadefx5;
}