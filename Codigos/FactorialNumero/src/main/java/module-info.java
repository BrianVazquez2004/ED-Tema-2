module com.briansystems.factorialnumero {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.factorialnumero to javafx.fxml;
    exports com.briansystems.factorialnumero;
    exports com.briansystems.factorialnumero.controller;
    opens com.briansystems.factorialnumero.controller to javafx.fxml;
}