package lk.ijse.orm_project.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.PatientBO;
import lk.ijse.orm_project.dto.PatientDTO;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class PatientController implements Initializable {

    @FXML
    private TableView<PatientDTO> tblPatient;

    @FXML
    private TableColumn<PatientDTO, String> colAddress;

    @FXML
    private TableColumn<PatientDTO, String> colContact;

    @FXML
    private TableColumn<PatientDTO, String> colDob;

    @FXML
    private TableColumn<PatientDTO, String> colGender;

    @FXML
    private TableColumn<PatientDTO, Long> colPatId;

    @FXML
    private TableColumn<PatientDTO, String> colPatName;

    @FXML
    private TextField patientContact;

    @FXML
    private TextField patientAddress;

    @FXML
    private TextField patientDob;

    @FXML
    private TextField patientGender;

    @FXML
    private TextField patientName;

    @FXML
    private TextField patientID;

    @FXML
    private TextField searchPatID;

    private final String PATIENT_ID_REGEX = "^[0-9]+$";
    private final String PATIENT_NAME_REGEX = "^[A-Za-z ]{3,50}$";
    private final String PATIENT_GENDER_REGEX = "^(Male|Female|Other)$";
    private final String PATIENT_DOB_REGEX = "^\\d{4}-\\d{2}-\\d{2}$";
    private final String PATIENT_ADDRESS_REGEX = "^.{5,200}$";
    private final String PATIENT_CONTACT_REGEX = "^07\\d{8}$";

    PatientBO patientBO = (PatientBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PATIENT);

    @Override
    public void initialize(URL url, ResourceBundle rb){
        System.out.println("Patient is loaded");

        colPatId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        colPatName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        colDob.setCellValueFactory(new PropertyValueFactory<>("dob"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));

        loadPatientTable();
    }

    @FXML
    private void handleSavePatient() {

        String name = patientName.getText().trim();
        String address = patientAddress.getText().trim();
        String gender = patientGender.getText().trim();
        String dob = patientDob.getText().trim();
        String contact = patientContact.getText().trim();


        if (!name.matches(PATIENT_NAME_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient name").show();
        } else if (!address.matches(PATIENT_ADDRESS_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient address").show();
        } else if (!gender.matches(PATIENT_GENDER_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient gender").show();
        } else if (!contact.matches(PATIENT_CONTACT_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient contact").show();
        } else if (!dob.matches(PATIENT_DOB_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "DOB format should be yyyy-MM-dd").show();
        } else {

            try {


                PatientDTO patientDTO = new PatientDTO(null, name, gender, LocalDate.parse(dob), address, contact);

                boolean result = patientBO.savePatient(patientDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Patient saved successfully!").show();
                    cleanFields();
                    loadPatientTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }

            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
            }
        }


    }


    @FXML
    private void handleUpdatePatient() {
        try {
            Long id = Long.valueOf(patientID.getText().trim());
            String name = patientName.getText().trim();
            String address = patientAddress.getText().trim();
            String gender = patientGender.getText().trim();
            String dob = patientDob.getText().trim();
            String contact = patientContact.getText().trim();

            if (!((String.valueOf(id))).matches(PATIENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient ID").show();
            } else if (!name.matches(PATIENT_NAME_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient name").show();
            } else if (!address.matches(PATIENT_ADDRESS_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient address").show();
            } else if (!gender.matches(PATIENT_GENDER_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient gender").show();
            } else if (!contact.matches(PATIENT_CONTACT_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient contact").show();
            } else if (!dob.matches(PATIENT_DOB_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "DOB format should be yyyy-MM-dd").show();
            } else {


                PatientDTO patientDTO = new PatientDTO(id, name, gender, LocalDate.parse(dob), address, contact);

                boolean result = patientBO.updatePatient(patientDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Patient updated successfully!").show();
                    cleanFields();
                    loadPatientTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleSearchPatient() {

        try {

            String textId =searchPatID.getText().trim();


            if (!textId.matches(PATIENT_ID_REGEX)) {

                new Alert(Alert.AlertType.ERROR,"Invalid ID").show();




                return;
            }

            Long id = Long.valueOf(textId);

            PatientDTO patientDTO =patientBO.searchPatient(id);


            if (patientDTO != null) {

                patientID.setText(String.valueOf(patientDTO.getPatientId() ) );
                patientName.setText(patientDTO.getFullName());
                patientAddress.setText(patientDTO.getAddress());
                patientGender.setText(patientDTO.getGender());
                patientContact.setText(patientDTO.getContact());
                patientDob.setText(patientDTO.getDob().toString());
            } else {
                new Alert(Alert.AlertType.ERROR,"Patient not found!").show();
                cleanFields();
            }

        } catch (Exception e) {

            e.printStackTrace();

            new Alert( Alert.AlertType.ERROR,"Something went wrong!").show();



        }




    }

    @FXML
    private void handleDeletePatient() {

        try {

            String textId =patientID.getText().trim();


            if (!textId.matches(PATIENT_ID_REGEX))

             {
                 new Alert( Alert.AlertType.ERROR,"Invalid Patient ID" ).show();
                 return;
             }

             Long id =Long.valueOf(textId);

            boolean result =patientBO.deletePatient(id);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION,"Patient deleted successfully!").show();
                cleanFields();
                loadPatientTable();
            } else {
                new Alert( Alert.AlertType.ERROR,"Patient not found!" ).show();
            }

        } catch (Exception e) {

            e.printStackTrace();

            new Alert( Alert.AlertType.ERROR,"Something went wrong!" ).show();



        }
    }

    @FXML
    private void handleResetPatient() {
        cleanFields();


    }

    private void cleanFields() {

        patientID.setText("");
        patientName.setText("");
        patientAddress.setText("");
        patientGender.setText("");
        patientContact.setText("");
        patientDob.setText("");

    }

    private void loadPatientTable(){
        try{
            List<PatientDTO> patientList = patientBO.getAllPatients();

            ObservableList<PatientDTO> obList = FXCollections.observableList(patientList);

            tblPatient.setItems(obList);
        }catch(Exception e){
            e.printStackTrace();
        }
    }




































}
























