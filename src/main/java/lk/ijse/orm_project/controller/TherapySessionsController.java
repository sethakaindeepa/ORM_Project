package lk.ijse.orm_project.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.PatientBO;
import lk.ijse.orm_project.bo.custom.TherapistBO;
import lk.ijse.orm_project.bo.custom.TherapyProgramBO;
import lk.ijse.orm_project.bo.custom.TherapySessionsBO;
import lk.ijse.orm_project.dto.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TherapySessionsController {

    @FXML
    private TextField txtIsPaid;

    @FXML
    private TextField txtSearchSessionId;

    @FXML
    private TextField txtSessionId;

    @FXML
    private DatePicker dpDate;

    @FXML
    private TextField txtTime;

    @FXML
    private ComboBox<PatientDTO> cmbPatient;

    @FXML
    private ComboBox<TherapyProgramDTO> cmbProgram;

    @FXML
    private ComboBox<String> cmbStatus;



    @FXML
    private ComboBox<TherapistDTO> cmbTherapist;

    @FXML
    private TableView<TherapySessionTableDTO> tblSession;

    @FXML
    private TableColumn<TherapySessionTableDTO, String> colIsPaid;

    @FXML
    private TableColumn<TherapySessionTableDTO, String> colPatient;

    @FXML
    private TableColumn<TherapySessionTableDTO, String> colProgram;

    @FXML
    private TableColumn<TherapySessionTableDTO, Long> colSessionId;

    @FXML
    private TableColumn<TherapySessionTableDTO, String> colStatus;

    @FXML
    private TableColumn<TherapySessionTableDTO, String> colTherapist;

    private final String SESSION_ID_REGEX = "^[0-9]+$";
    private final String TIME_REGEX = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$";
    private final String IS_PAID_REGEX ="(?i)^(YES|NO)$";

    TherapySessionsBO therapySessionBO = (TherapySessionsBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPY_SESSIONS);
    PatientBO patientBO =(PatientBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PATIENT);
    TherapistBO therapistBO =(TherapistBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPIST);
    TherapyProgramBO therapyProgramBO =(TherapyProgramBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPY_PROGRAM);


    @FXML
    public void initialize() {
        loadPatients();
        loadTherapists();
        loadPrograms();
        loadStatuses();
        loadSessionTable();
        autoFillCurrentTime();
    }

    private void loadStatuses() {
        cmbStatus.setItems(FXCollections.observableArrayList(
                "Pending",
                "Confirmed",
                "Completed",
                "Cancelled"
        ));
    }

    private void autoFillCurrentTime() {
        LocalTime now = LocalTime.now().withSecond(0).withNano(0);
        txtTime.setText(now.toString()); // format HH:mm
    }


    private void loadPatients() {
        try {

            List<PatientDTO> patients =
                    patientBO.getAllPatients();

            cmbPatient.setItems(
                    FXCollections.observableArrayList(patients)
            );

            cmbPatient.setCellFactory(param -> new ListCell<>() {
                @Override
                protected void updateItem(PatientDTO item,
                                          boolean empty) {
                    super.updateItem(item, empty);

                    setText(empty || item == null ? null :
                            item.getPatientId()
                                    + " - "
                                    + item.getFullName());
                }
            });

            cmbPatient.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(PatientDTO item,
                                          boolean empty) {
                    super.updateItem(item, empty);

                    setText(empty || item == null ? null :
                            item.getPatientId()
                                    + " - "
                                    + item.getFullName());
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void loadTherapists() {
        try {

            List<TherapistDTO> therapists =
                    therapistBO.getAllTherapists();

            cmbTherapist.setItems(
                    FXCollections.observableArrayList(therapists)
            );

            cmbTherapist.setCellFactory(param -> new ListCell<>() {
                @Override
                protected void updateItem(TherapistDTO item,
                                          boolean empty) {
                    super.updateItem(item, empty);

                    setText(empty || item == null ? null :
                            item.getTherapistId()
                                    + " - "
                                    + item.getName());
                }
            });

            cmbTherapist.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(TherapistDTO item,
                                          boolean empty) {
                    super.updateItem(item, empty);

                    setText(empty || item == null ? null :
                            item.getTherapistId()
                                    + " - "
                                    + item.getName());
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadPrograms() {
        try {
            List<TherapyProgramDTO> programs = therapyProgramBO.getAllPrograms();

            cmbProgram.setItems(FXCollections.observableArrayList(programs));

            cmbProgram.setCellFactory(param -> new ListCell<>() {
                @Override
                protected void updateItem(TherapyProgramDTO item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? null :
                            item.getProgramId() + " - " + item.getProgramName());
                }
            });

            cmbProgram.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(TherapyProgramDTO item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty || item == null ? null :
                            item.getProgramId() + " - " + item.getProgramName());
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSaveSession() {

        try {

            String timeText = txtTime.getText().trim();
            LocalDate date = dpDate.getValue();
            String status = cmbStatus.getValue();
            String isPaid = txtIsPaid.getText().trim();

            PatientDTO selectedPatient = cmbPatient.getValue();
            TherapistDTO selectedTherapist = cmbTherapist.getValue();
            TherapyProgramDTO selectedProgram = cmbProgram.getValue();



            if (date == null) {
                new Alert(Alert.AlertType.ERROR, "Select Date").show();
                return;
            }

            if (!timeText.matches(TIME_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Time (HH:mm)").show();
                return;
            }

            LocalTime time = LocalTime.parse(timeText);

            if (status == null) {
                new Alert(Alert.AlertType.ERROR, "Select Status").show();
                return;
            }

            if (!isPaid.matches(IS_PAID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "isPaid must be YES or NO").show();
                return;
            }

            if (selectedPatient == null || selectedTherapist == null || selectedProgram == null) {
                new Alert(Alert.AlertType.ERROR, "Select all dropdown values").show();
                return;
            }

            TherapySessionsDTO therapySession = new TherapySessionsDTO(
                    null,
                    date,
                    time,
                    status,
                    isPaid,
                    selectedPatient.getPatientId(),
                    selectedTherapist.getTherapistId(),
                    selectedProgram.getProgramId()
            );

            boolean result = therapySessionBO.saveSession(therapySession);

            new Alert(result ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
                    result ? "Session saved successfully!" : "Failed to save session"
            ).show();
            cleanFields();
            loadSessionTable();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }


    @FXML
    private void handleSearchSession(){

        try{
            String searchIdText = txtSearchSessionId.getText().trim();

            if(!searchIdText.matches(SESSION_ID_REGEX)){
                new Alert(Alert.AlertType.ERROR, "Invalid Session ID").show();
                return;
            }

            Long sessionId = Long.parseLong(searchIdText);

            TherapySessionsDTO dto = therapySessionBO.searchSession(sessionId);

            if(dto == null){
                new Alert(Alert.AlertType.WARNING, "Session not found").show();
                return;
            }

            txtSessionId.setText(String.valueOf(dto.getSessionId()));
            txtTime.setText(dto.getTime().toString());
            dpDate.setValue(dto.getDate());
            txtIsPaid.setText(dto.getIsPaid());
            cmbStatus.setValue(dto.getStatus());

            for (PatientDTO p : cmbPatient.getItems()){
                if (p.getPatientId().equals(dto.getPatientId())){
                    cmbPatient.setValue(p);
                    break;
                }
            }

            for (TherapistDTO t : cmbTherapist.getItems()){
                if (t.getTherapistId().equals(dto.getTherapistId())){
                    cmbTherapist.setValue(t);
                    break;
                }
            }

            for (TherapyProgramDTO p : cmbProgram.getItems()){
                if (p.getProgramId().equals(dto.getProgramId())){
                    cmbProgram.setValue(p);
                    break;
                }
            }
        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error while searching session").show();

        }
    }

   @FXML
   private void handleUpdateSession() {

       try {
           String sessionId = txtSessionId.getText().trim();
           String timeText = txtTime.getText().trim();
           LocalDate date = dpDate.getValue();
           String status = cmbStatus.getValue();
           String isPaid = txtIsPaid.getText().trim();

           PatientDTO selectedPatient = cmbPatient.getValue();
           TherapistDTO selectedTherapist = cmbTherapist.getValue();
           TherapyProgramDTO selectedProgram = cmbProgram.getValue();

           if (!sessionId.matches(SESSION_ID_REGEX)) {
               new Alert(Alert.AlertType.ERROR, "Invalid Session ID").show();
               return;
           }

           if (date == null) {
               new Alert(Alert.AlertType.ERROR, "Select Date").show();
               return;
           }

           if (!timeText.matches(TIME_REGEX)) {
               new Alert(Alert.AlertType.ERROR, "Invalid Time (HH:mm)").show();
               return;
           }

           LocalTime time = LocalTime.parse(timeText);

           if (status == null) {
               new Alert(Alert.AlertType.ERROR, "Select Status").show();
               return;
           }

           if (!isPaid.matches(IS_PAID_REGEX)) {
               new Alert(Alert.AlertType.ERROR, "isPaid must be YES or NO").show();
               return;
           }

           if (selectedPatient == null || selectedTherapist == null || selectedProgram == null) {
               new Alert(Alert.AlertType.ERROR, "Select all dropdown values").show();
               return;
           }

           TherapySessionsDTO therapySession = new TherapySessionsDTO(
                   Long.parseLong(sessionId),
                   date,
                   time,
                   status,
                   isPaid,
                   selectedPatient.getPatientId(),
                   selectedTherapist.getTherapistId(),
                   selectedProgram.getProgramId()
           );

           boolean result = therapySessionBO.updateSession(therapySession);

           new Alert(result ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
                   result ? "Session updated successfully!" : "Failed to update session"
           ).show();
           cleanFields();
           loadSessionTable();
       } catch (Exception e) {
           e.printStackTrace();
           new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
       }
   }


    private void cleanFields() {


        txtSessionId.clear();
        txtTime.clear();
        txtIsPaid.clear();
        txtSearchSessionId.clear();


        dpDate.setValue(null);


        cmbPatient.getSelectionModel().clearSelection();
        cmbTherapist.getSelectionModel().clearSelection();
        cmbProgram.getSelectionModel().clearSelection();
        cmbStatus.getSelectionModel().clearSelection();


        txtSessionId.requestFocus();
    }


    @FXML
    private void handleResetSession(){
        cleanFields();
    }


    @FXML
    private void handleDeleteSession(){
        try{
           String searchIdText = txtSearchSessionId.getText().trim();

           if(!searchIdText.matches(SESSION_ID_REGEX)){
               new Alert(Alert.AlertType.ERROR, "Invalid Session ID").show();
               return;
           }

           Long sessionId = Long.parseLong(searchIdText);

           boolean result = therapySessionBO.deleteSession(sessionId);

           if(result){
               new Alert(Alert.AlertType.INFORMATION, "Session deleted successfully").show();
               cleanFields();
               loadSessionTable();
           }else {
               new Alert(Alert.AlertType.ERROR, "Failed to delete session").show();
           }
        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }



    private void loadSessionTable(){

        try {

            List<TherapySessionTableDTO> sessionList = therapySessionBO.getAllSessionsWithNames();

            ObservableList<TherapySessionTableDTO> obList =
                    FXCollections.observableArrayList(sessionList);

            tblSession.setItems(obList);



            colSessionId.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleObjectProperty<>(
                            data.getValue().getSessionId()
                    )
            );

            colIsPaid.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            data.getValue().getIsPaid()
                    )
            );

            colStatus.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            data.getValue().getStatus()
                    )
            );


            colPatient.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            String.valueOf(data.getValue().getPatientName())
                    )
            );

            colTherapist.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            String.valueOf(data.getValue().getTherapistName())
                    )
            );

            colProgram.setCellValueFactory(data ->
                    new javafx.beans.property.SimpleStringProperty(
                            String.valueOf(data.getValue().getProgramName())
                    )
            );

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load session table").show();
        }
    }



}
