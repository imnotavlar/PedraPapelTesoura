module com.example.ppt {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ppt to javafx.fxml;
    exports com.example.ppt;
}