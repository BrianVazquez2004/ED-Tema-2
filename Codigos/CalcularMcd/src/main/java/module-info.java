module com.briansystems.calcularmcd {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.calcularmcd to javafx.fxml;
    exports com.briansystems.calcularmcd;
    exports com.briansystems.calcularmcd.controller;
    opens com.briansystems.calcularmcd.controller to javafx.fxml;
}