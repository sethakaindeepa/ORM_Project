package lk.ijse.orm_project.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.TherapistBO;
import lk.ijse.orm_project.bo.custom.TherapyProgramBO;
import lk.ijse.orm_project.dto.TherapistDTO;
import lk.ijse.orm_project.dto.TherapyProgramDTO;

import java.util.List;

public class TherapyProgramController {
    @FXML
    private TextField txtProgramId;

    @FXML
    private TextField txtProgramName;

    @FXML
    private TextField txtDuration;

    @FXML
    private TextField txtFee;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtSearchProgramId;
    @FXML
    private TableView<TherapyProgramDTO> tblPrograms;

    @FXML
    private TableColumn<TherapyProgramDTO, String> colProgramId;

    @FXML
    private TableColumn<TherapyProgramDTO, String> colProgramName;

    @FXML
    private TableColumn<TherapyProgramDTO, String> colDuration;

    @FXML
    private TableColumn<TherapyProgramDTO, Double> colFee;

    @FXML
    private TableColumn<TherapyProgramDTO, String> colDescription;

    @FXML
    private TableColumn<TherapyProgramDTO, String> colTherapist;

    @FXML
    private ComboBox<TherapistDTO> cmbTherapist;

    private final String PROGRAM_ID_REGEX ="^[A-Z0-9]{2,10}$";
    private final String PROGRAM_NAME_REGEX ="^[A-Za-z ]{3,100}$";
    private final String DURATION_REGEX ="^.{2,50}$";
    private final String FEE_REGEX ="^([0-9]+|[0-9]{1,3}(,[0-9]{3})+)(\\.[0-9]{2})?$";

    TherapyProgramBO therapyProgramBO = (TherapyProgramBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPY_PROGRAM);
    TherapistBO therapistBO = (TherapistBO)  BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPIST);


    @FXML
    public void initialize()throws Exception{
        loadTherapistIds();
        loadTherapyProgramTable();
        try {
            txtProgramId.setText(
                    therapyProgramBO.generateNextId()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void loadTherapistIds() {
        try {
            List<TherapistDTO> therapistList =
                    therapistBO.getAllTherapists();

            ObservableList<TherapistDTO> therapists =
                    FXCollections.observableArrayList(therapistList);

            cmbTherapist.setItems(therapists);

            // Display format: ID - Name
            cmbTherapist.setCellFactory(param -> new ListCell<>() {
                @Override
                protected void updateItem(TherapistDTO item, boolean empty) {
                    super.updateItem(item, empty);

                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(item.getTherapistId()
                                + " - " +
                                item.getName());
                    }
                }
            });

            // Show selected item in ComboBox
            cmbTherapist.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(TherapistDTO item, boolean empty) {
                    super.updateItem(item, empty);

                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(item.getTherapistId()
                                + " - " +
                                item.getName());
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Failed to load therapist IDs.")
                    .show();
        }
    }

    @FXML
    private void handleSaveProgram(){

        try{
            String id =txtProgramId.getText().trim();
            String name =txtProgramName.getText().trim();
            String duration =txtDuration.getText().trim();
            String feeText =txtFee.getText().trim();
            String description =  txtDescription.getText().trim();
            TherapistDTO selectedTherapist =
                    cmbTherapist.getSelectionModel().getSelectedItem();

            Long therapistId = null;

            if (selectedTherapist != null) {
                therapistId = selectedTherapist.getTherapistId();
            }

            if (!id.matches(PROGRAM_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Program ID").show();
            }else if (!name.matches(PROGRAM_NAME_REGEX)) {
                new Alert(Alert.AlertType.ERROR,"Invalid Program Name").show();
            }else if (!duration.matches(DURATION_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Duration").show();
            } else if (!feeText.matches(FEE_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Fee").show();
            } else if (selectedTherapist == null) {
                new Alert(Alert.AlertType.ERROR,"Select Therapist" ).show();
            }else{
                TherapyProgramDTO dto = new TherapyProgramDTO(id,name,duration,Double.parseDouble(feeText.replace(",", "")), description, therapistId);

                boolean result = therapyProgramBO.saveProgram(dto);

                if(result){
                    new Alert(Alert.AlertType.INFORMATION,"Program Saved Successfully!").show();
                    txtProgramId.setText(
                            therapyProgramBO.generateNextId()
                    );
                    cleanFields();
                    loadTherapyProgramTable();
                }else {
                    new Alert(Alert.AlertType.ERROR,"Failed to save Program").show();
                }
            }

        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Something went wrong").show();
        }

    }

    @FXML
    private void handleSearchProgram(){
    try{
        String programId = txtSearchProgramId.getText().trim();

        if(programId.isEmpty()){
            new Alert(Alert.AlertType.ERROR,"Enter Program ID").show();
            return;
        }

        TherapyProgramDTO dto = therapyProgramBO.searchProgram(programId);

        if(dto != null){
            txtProgramId.setText(dto.getProgramId());
            txtProgramName.setText(dto.getProgramName());
            txtDuration.setText(dto.getDuration());
            txtFee.setText(String.valueOf(dto.getFee()));
            txtDescription.setText(dto.getDescription());

            if (dto.getTherapistId() != null) {

                for (TherapistDTO therapist :
                        cmbTherapist.getItems()) {

                    if (therapist.getTherapistId()
                            .equals(dto.getTherapistId())) {

                        cmbTherapist.setValue(therapist);
                        break;
                    }
                }
            }
            new Alert(Alert.AlertType.INFORMATION,"Program Found").show();
        }else {
            new Alert(Alert.AlertType.ERROR,"Program Not Found").show();
        }
    }catch(Exception e){
        e.printStackTrace();
        new Alert(Alert.AlertType.ERROR,"Something went wrong").show();
    }
    }

    @FXML
    private void handleUpdateProgram(){
        try{
            String id =txtProgramId.getText().trim();
            String name = txtProgramName.getText().trim();
            String duration = txtDuration.getText().trim();
            String feeText = txtFee.getText().trim();
            String description = txtDescription.getText().trim();

            TherapistDTO selectedTherapist =
                    cmbTherapist.getSelectionModel().getSelectedItem();

            Long therapistId = null;

            if (selectedTherapist != null) {
                therapistId = selectedTherapist.getTherapistId();
            }

            if (!id.matches(PROGRAM_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Program ID").show();
            }else if (!name.matches(PROGRAM_NAME_REGEX)) {
                new Alert(Alert.AlertType.ERROR,"Invalid Program Name").show();
            }else if (!duration.matches(DURATION_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Duration").show();
            } else if (!feeText.matches(FEE_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Fee").show();
            } else if (selectedTherapist == null) {
                new Alert(Alert.AlertType.ERROR,"Select Therapist" ).show();
            }else{
                TherapyProgramDTO dto = new TherapyProgramDTO(id,name,duration,Double.parseDouble(feeText.replace(",", "")), description, therapistId);

                boolean result = therapyProgramBO.updateProgram(dto);

                if(result){
                    new Alert(Alert.AlertType.INFORMATION,"Program Updated Successfully!").show();
                    txtProgramId.setText(
                            therapyProgramBO.generateNextId()
                    );
                    cleanFields();
                    loadTherapyProgramTable();
                }else {
                    new Alert(Alert.AlertType.ERROR,"Failed to update Program").show();
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }


    private void cleanFields(){

        txtProgramId.clear();
        txtProgramName.clear();
        txtDuration.clear();
        txtFee.clear();
        txtDescription.clear();
        txtSearchProgramId.clear();

        cmbTherapist.getSelectionModel().clearSelection();

        try{
            txtProgramId.setText(
                    therapyProgramBO.generateNextId()
            );
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void handleResetProgram(){
        cleanFields();
    }


    @FXML
    private void handleDeleteProgram() {
        try {
            String programId = txtSearchProgramId.getText().trim();

            if (programId.isEmpty()) {
                new Alert(Alert.AlertType.ERROR,
                        "Enter Program ID").show();
                return;
            }


            Alert confirmAlert = new Alert(
                    Alert.AlertType.CONFIRMATION,
                    "Are you sure you want to delete this program?",
                    ButtonType.YES,
                    ButtonType.NO
            );

            confirmAlert.setHeaderText("Delete Program");

            if (confirmAlert.showAndWait().get() == ButtonType.YES) {

                boolean result = therapyProgramBO.deleteProgram(programId);


                if (result) {
                    new Alert(Alert.AlertType.INFORMATION,
                            "Program Deleted Successfully!")
                            .show();

                    cleanFields();
                    loadTherapyProgramTable();
                    txtProgramId.setText(therapyProgramBO.generateNextId());



                } else {
                    new Alert(Alert.AlertType.ERROR,
                            "Program Not Found or Delete Failed")
                            .show();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

            new Alert(Alert.AlertType.ERROR,
                    "Something went wrong")
                    .show();
        }
    }


    private void loadTherapyProgramTable(){
        try{
            colProgramId.setCellValueFactory(new PropertyValueFactory<>("programId"));
            colProgramName.setCellValueFactory(new PropertyValueFactory<>("programName"));
            colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
            colFee.setCellValueFactory(new PropertyValueFactory<>("fee"));
            colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

            colTherapist.setCellValueFactory(cellData ->{
                Long therapistId = cellData.getValue().getTherapistId();

                try{
                  TherapistDTO therapist = therapistBO.searchTherapist(therapistId);

                  if(therapist!=null){
                      return new javafx.beans.property.SimpleStringProperty(
                              therapist.getTherapistId()
                              + "-"
                              + therapist.getName()
                      );
                  }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                return new javafx.beans.property.SimpleStringProperty("");
                    });

            List<TherapyProgramDTO> programList = therapyProgramBO.getAllPrograms();

            ObservableList<TherapyProgramDTO> observableList = FXCollections.observableList(programList);

            tblPrograms.setItems(observableList);



        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Failed to load Therapy Programs").show();
        }
    }


































}
