module com.example.fitnesstracker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;

    opens com.example.fitnesstracker to javafx.fxml;
    opens com.example.fitnesstracker.model to org.hibernate.orm.core, javafx.base;
    exports com.example.fitnesstracker;
    exports com.example.fitnesstracker.model;
    exports com.example.fitnesstracker.ui;
}
