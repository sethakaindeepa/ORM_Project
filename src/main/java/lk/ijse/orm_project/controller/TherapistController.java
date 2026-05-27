package lk.ijse.orm_project.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.PatientBO;
import lk.ijse.orm_project.bo.custom.TherapistBO;
import lk.ijse.orm_project.dto.PatientDTO;
import lk.ijse.orm_project.dto.TherapistDTO;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class TherapistController implements Initializable {
    @FXML
    private TextField therapist_email;

    @FXML
    private TextField therapist_id;

    @FXML
    private TextField therapist_name;

    @FXML
    private TextField therapist_availability;

    @FXML
    private TextField contact;



    @FXML
    private TextField searchTherapistId;

    @FXML
    private TextField speciality;

    @FXML
    private TableView<TherapistDTO> tblTherapist;

    @FXML
    private TableColumn<TherapistDTO, String> colAvailability;

    @FXML
    private TableColumn<TherapistDTO, String> colContact;

    @FXML
    private TableColumn<TherapistDTO, String> colEmail;

    @FXML
    private TableColumn<TherapistDTO, String> colSpeciality;

    @FXML
    private TableColumn<TherapistDTO, Long> colTherapistId;

    @FXML
    private TableColumn<TherapistDTO, String> colTherapistName;

    private final String THERAPIST_ID_REGEX = "^[0-9]+$";
    private final String THERAPIST_NAME_REGEX = "^[A-Za-z ]{3,50}$";
    private final String SPECIALIZATION_REGEX = "^[A-Za-z ]{3,50}$";
    private final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private final String PHONE_REGEX = "^07\\d{8}$";
    private final String AVAILABILITY_REGEX ="^[A-Za-z0-9 ,:-]{3,100}$";

    TherapistBO therapistBO = (TherapistBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPIST);

    @Override
    public void initialize(URL url, ResourceBundle rb){
        System.out.println("Therapist is loaded");

        colTherapistId.setCellValueFactory(new PropertyValueFactory<>("therapistId"));
        colTherapistName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSpeciality.setCellValueFactory(new PropertyValueFactory<>("specialization"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colAvailability.setCellValueFactory(new PropertyValueFactory<>("availability"));

        loadTherapistTable();
    }
    @FXML
    private void handleSaveTherapist(){
        String name = therapist_name.getText().trim();
        String specialization = speciality.getText().trim();
        String email = therapist_email.getText().trim();
        String phone = contact.getText().trim();
        String availability = therapist_availability.getText().trim();

        if(!name.matches(THERAPIST_NAME_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid Therapist name !").show();
        }else if(!specialization.matches(SPECIALIZATION_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid specialization !").show();
        }else if(!email.matches(EMAIL_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid email !").show();
        }else if(!phone.matches(PHONE_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid phone !").show();
        }else if(!availability.matches(AVAILABILITY_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid availability !").show();
        }else{
            try{
                TherapistDTO therapistDTO = new TherapistDTO(null, name, specialization, email, phone, availability);

                boolean result = therapistBO.saveTherapist(therapistDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Therapist saved successfully!").show();
                    cleanFields();
                    loadTherapistTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
            }catch(Exception e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR,"Something went wrong!").show();
            }
        }




    }


    @FXML
    private void handleSearchPatient() {

        try {

            String textId =searchTherapistId.getText().trim();


            if (!textId.matches(THERAPIST_ID_REGEX)) {

                new Alert(Alert.AlertType.ERROR,"Invalid ID").show();




                return;
            }

            Long id = Long.valueOf(textId);

            TherapistDTO therapistDTO =therapistBO.searchTherapist(id);


            if (therapistDTO != null) {

                therapist_id.setText(String.valueOf(therapistDTO.getTherapistId() ) );
                therapist_name.setText(therapistDTO.getName());
                speciality.setText(therapistDTO.getSpecialization());
                contact.setText(therapistDTO.getPhone());
                therapist_email.setText(therapistDTO.getEmail());
                therapist_availability.setText(therapistDTO.getAvailability());

            } else {
                new Alert(Alert.AlertType.ERROR,"Therapist not found!").show();

            }

        } catch (Exception e) {

            e.printStackTrace();

            new Alert( Alert.AlertType.ERROR,"Something went wrong!").show();



        }




    }

    @FXML
    private void handleUpdatePatient() {
        try {
            Long id = Long.valueOf(therapist_id.getText().trim());
            String name = therapist_name.getText().trim();
            String specialization = speciality.getText().trim();
            String email = therapist_email.getText().trim();
            String phone = contact.getText().trim();
            String availability = therapist_availability.getText().trim();

            if(!name.matches(THERAPIST_NAME_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid Therapist name !").show();
            }else if(!specialization.matches(SPECIALIZATION_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid specialization !").show();
            }else if(!email.matches(EMAIL_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid email !").show();
            }else if(!phone.matches(PHONE_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid phone !").show();
            }else if(!availability.matches(AVAILABILITY_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid availability !").show();
            }else {


                TherapistDTO therapistDTO = new TherapistDTO(id, name,specialization, email, phone, availability);

                boolean result = therapistBO.updateTherapist(therapistDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Therapist updated successfully!").show();
                    cleanFields();
                    loadTherapistTable();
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
    private void handleDeleteTherapist() {

        try {

            String textId =therapist_id.getText().trim();


            if (!textId.matches(THERAPIST_ID_REGEX))

            {
                new Alert( Alert.AlertType.ERROR,"Invalid Therapist ID" ).show();
                return;
            }

            Long id =Long.valueOf(textId);

            boolean result =therapistBO.deleteTherapist(id);

            if (result) {
                new Alert(Alert.AlertType.INFORMATION,"Therapist deleted successfully!").show();
                cleanFields();
                loadTherapistTable();
            } else {
                new Alert( Alert.AlertType.ERROR,"Therapist not found!" ).show();
            }

        } catch (Exception e) {

            e.printStackTrace();

            new Alert( Alert.AlertType.ERROR,"Something went wrong!" ).show();



        }
    }

    @FXML
    private void handleResetTherapist() {
        cleanFields();


    }

    private void cleanFields(){

        therapist_id.setText("");
        therapist_name.setText("");
        speciality.setText("");
        therapist_email.setText("");
        contact.setText("");
        therapist_availability.setText("");

    }

    private void loadTherapistTable(){
        try{
            List<TherapistDTO> therapistList = therapistBO.getAllTherapists();

            ObservableList<TherapistDTO> obList = FXCollections.observableList(therapistList);

            tblTherapist.setItems(obList);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
