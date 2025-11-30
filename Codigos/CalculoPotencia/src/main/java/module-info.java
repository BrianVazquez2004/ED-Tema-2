module com.briansystems.calculopotencia {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.calculopotencia to javafx.fxml;
    exports com.briansystems.calculopotencia;
    exports com.briansystems.calculopotencia.controller;
    opens com.briansystems.calculopotencia.controller to javafx.fxml;
}