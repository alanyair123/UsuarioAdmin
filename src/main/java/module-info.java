module com.example.ventanas {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.ventanas to javafx.fxml;
    exports com.example.ventanas;
}