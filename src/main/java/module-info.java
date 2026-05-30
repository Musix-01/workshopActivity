module com.example.topic7 {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.topic7 to javafx.fxml;
    exports com.example.topic7;
}