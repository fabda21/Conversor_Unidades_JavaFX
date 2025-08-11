module com.example.conversorunidades {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.conversorunidades to javafx.fxml;
    exports com.example.conversorunidades;
}