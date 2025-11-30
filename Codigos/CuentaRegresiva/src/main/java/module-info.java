module com.briansystems.cuentaregresiva {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.cuentaregresiva to javafx.fxml;
    exports com.briansystems.cuentaregresiva;
    exports com.briansystems.cuentaregresiva.controller;
    opens com.briansystems.cuentaregresiva.controller to javafx.fxml;
}