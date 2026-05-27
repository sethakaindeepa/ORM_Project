module com.example.orm_project {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    requires net.sf.jasperreports.core;


    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;
    requires javafx.graphics;
    requires javafx.base;
    requires jbcrypt;



    opens lk.ijse.orm_project.entity to org.hibernate.orm.core;
    opens lk.ijse.orm_project to javafx.fxml;
    exports lk.ijse.orm_project;
    exports lk.ijse.orm_project.controller;
    opens lk.ijse.orm_project.controller to javafx.fxml;
    opens lk.ijse.orm_project.dto to javafx.base;
}