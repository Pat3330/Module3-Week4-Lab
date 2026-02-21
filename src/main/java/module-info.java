module com.example.module3week4lab {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.module3week4lab to javafx.fxml;
    exports com.example.module3week4lab;
}