module com.yazidsystems.sumadedigitos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.yazidsystems.sumadedigitos to javafx.fxml;
    exports com.yazidsystems.sumadedigitos;
    exports com.yazidsystems.sumadedigitos.controller;
    opens com.yazidsystems.sumadedigitos.controller to javafx.fxml;
}