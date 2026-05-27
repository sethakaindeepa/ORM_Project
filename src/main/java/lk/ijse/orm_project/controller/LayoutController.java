package lk.ijse.orm_project.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import lk.ijse.orm_project.App;
import lk.ijse.orm_project.dto.UserDTO;

import java.net.URL;
import java.util.ResourceBundle;

public class LayoutController implements Initializable {

    @FXML
    private AnchorPane mainContent;

    @FXML
    private BorderPane mainPane;

    @FXML
    private Button homepage;

    @FXML
    private Button patients;

    @FXML
    private Button therapists;

    @FXML
    private Button therapyPrograms;

    @FXML
    private Button sessions;

    @FXML
    private Button payments;

    @FXML
    private Button reports;

    private UserDTO loggedUser;

    @Override
    public void initialize(URL url, ResourceBundle rb) {


        System.out.println("Layout is loaded");


    }

    public void setLoggedUser(UserDTO user) throws Exception {
        this.loggedUser=user;
        System.out.println("Logged user: "+user.getRole());

        applyRoleAccess(String.valueOf(user.getRole()));
    }

    private void applyRoleAccess(String role) throws Exception {

        switch (role.toLowerCase()) {
            case "admin":
                enableAll();
                loadPage("Dashboard1");

                break;

            case "receptionist":
                enableAll();
                therapists.setDisable(true);
                therapyPrograms.setDisable(true);
                loadPage("Dashboard1");

                break;
            default:
                System.out.println("Unknown role: "+role);
        }
    }

    private void enableAll(){

        homepage.setDisable(false);
        patients.setDisable(false);
        therapists.setDisable(false);
        therapyPrograms.setDisable(false);
        sessions.setDisable(false);
        payments.setDisable(false);
        reports.setDisable(false);

    }

    private void disableAll(){

        homepage.setDisable(true);
        patients.setDisable(true);
        therapists.setDisable(true);
        therapyPrograms.setDisable(true);
        sessions.setDisable(true);
        payments.setDisable(true);
        reports.setDisable(true);
    }

    @FXML
    private void openDashboard(ActionEvent event) throws Exception {
        loadPage("Dashboard1");
    }

    @FXML
    private void registerOnhand(ActionEvent event) throws Exception {
        loadPage("Patient1");
    }

    @FXML
    private void manageTherapists(ActionEvent event) throws Exception {
        loadPage("Therapist");
    }

    @FXML
    private void managePrograms(ActionEvent event) throws Exception {
        loadPage("TherapyProgram");
    }

    @FXML
    private void manageSessions(ActionEvent event) throws Exception {
        loadPage("TherapySessions");
    }

    @FXML
    private void managePayments(ActionEvent event) throws Exception {
        loadPage("Payment1");
    }

    @FXML
    private void viewReports(ActionEvent event) throws Exception {
        loadPage("Reports");
    }

    @FXML
    private void loadPage(String fxmlName) throws Exception {

        Parent page = App.loadFXML(fxmlName);
        mainContent.getChildren().setAll(page);

    }
}
