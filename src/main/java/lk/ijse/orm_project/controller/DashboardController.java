package lk.ijse.orm_project.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Duration;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.DashboardBO;
import lk.ijse.orm_project.dto.TodaySessionTM;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML
    private Label lblTotalPatients;

    @FXML
    private Label lblTodaySessions;

    @FXML
    private Label lblActiveTherapists;

    @FXML
    private TableView<TodaySessionTM> tblTodayAppointments;

    @FXML
    private TableColumn<TodaySessionTM, Long> colSessionId;

    @FXML
    private TableColumn<TodaySessionTM, String> colPatient;

    @FXML
    private TableColumn<TodaySessionTM, String> colTherapist;

    @FXML
    private TableColumn<TodaySessionTM, String> colTime;

    @FXML
    private TableColumn<TodaySessionTM, String> colProgram;

    @FXML
    private TableColumn<TodaySessionTM, String> colStatus;

    DashboardBO dashboardBO = (DashboardBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.DASHBOARD);

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        System.out.println("Dashboard is loaded");
        setCellValueFactory();
        loadDashboardData();
        loadTodayAppointmentTable();

        startRealTimeUpdate();
    }

    private void loadDashboardData() {

        lblTotalPatients.setText(
                String.valueOf(
                        dashboardBO.getTotalPatients()
                )
        );

        lblTodaySessions.setText(
                String.valueOf(
                        dashboardBO.getTodayAppointments()
                )
        );

        lblActiveTherapists.setText(
                String.valueOf(
                        dashboardBO.getActiveTherapists()
                )
        );

    }

    private void startRealTimeUpdate() {

        Timeline timeline = new Timeline(
                new KeyFrame(
                        Duration.seconds(3),
                        event -> loadDashboardData()
                )
        );

        timeline.setCycleCount(
                Timeline.INDEFINITE
        );

        timeline.play();
    }

    private void setCellValueFactory() {

        colSessionId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        colPatient.setCellValueFactory(new PropertyValueFactory<>("patientName"));
        colTherapist.setCellValueFactory(new PropertyValueFactory<>("therapistName"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colProgram.setCellValueFactory(new PropertyValueFactory<>("programName"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

    }


    private void loadTodayAppointmentTable() {

        ObservableList<TodaySessionTM> obList =FXCollections.observableArrayList();


        List<TodaySessionTM> list =dashboardBO.getTodaySessions();


        obList.addAll(list);

        tblTodayAppointments.setItems(obList);
    }








}

