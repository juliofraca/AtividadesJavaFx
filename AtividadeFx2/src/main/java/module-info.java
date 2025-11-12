module com.example.atividadefx2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.atividadefx2 to javafx.fxml;
    exports com.example.atividadefx2;
}