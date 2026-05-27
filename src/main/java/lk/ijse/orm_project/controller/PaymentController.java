package lk.ijse.orm_project.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.PatientBO;
import lk.ijse.orm_project.bo.custom.PaymentBO;
import lk.ijse.orm_project.dto.PatientDTO;
import lk.ijse.orm_project.dto.PaymentDTO;
import lk.ijse.orm_project.dto.PaymentTM;
import lk.ijse.orm_project.exception.PaymentProcessingException;

import java.time.LocalDate;
import java.util.List;

public class PaymentController {

    @FXML
    private TextField txtAmount;

    @FXML
    private ComboBox<PatientDTO> cmbPatient;

    @FXML
    private ComboBox<Long> cmbSessionId;

    @FXML
    private TableColumn<PaymentDTO,Double> colAmount;

    @FXML
    private TableColumn<PaymentDTO, LocalDate> colDate;

    @FXML
    private TableColumn<PaymentDTO,String> colPatName;

    @FXML
    private TableColumn<PaymentDTO,Long> colPaymentId;

    @FXML
    private TableColumn<PaymentDTO,Long> colSessionId;

    @FXML
    private TextField paymentDate;

    @FXML
    private TextField paymentId;

    @FXML
    private TextField txtSearchPayId;

    @FXML
    private TableView<PaymentTM> tblPayment;

    private final PaymentBO paymentBO =
            (PaymentBO) BOFactory.getInstance()
                    .getBO(BOFactory.BOTypes.PAYMENT);

    private final PatientBO patientBO =
            (PatientBO) BOFactory.getInstance()
                    .getBO(BOFactory.BOTypes.PATIENT);

    private final String PAYMENT_ID_REGEX = "^[0-9]+$";
    private final String AMOUNT_REGEX = "^\\d+(\\.\\d{1,2})?$";

    @FXML
    public void initialize() {

        loadPaymentTable();
        colPaymentId.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        colPatName.setCellValueFactory(new PropertyValueFactory<>("patientName"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
        colSessionId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        loadPatients();


        paymentDate.setText(LocalDate.now().toString());

        cmbPatient.setOnAction(event -> {
            loadTodaySessionIds();
        });


    }











    private void loadPatients() {

        try {

            List<PatientDTO> patientList =
                    patientBO.getAllPatients();

            cmbPatient.setItems(
                    FXCollections.observableArrayList(patientList)
            );

            cmbPatient.setCellFactory(param -> new ListCell<>() {
                @Override
                protected void updateItem(PatientDTO item, boolean empty) {
                    super.updateItem(item, empty);

                    setText(empty || item == null
                            ? null
                            : item.getFullName());
                }
            });

            cmbPatient.setButtonCell(new ListCell<>() {
                @Override
                protected void updateItem(PatientDTO item, boolean empty) {
                    super.updateItem(item, empty);

                    setText(empty || item == null
                            ? null
                            : item.getFullName());
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void loadTodaySessionIds() {

        try {

            PatientDTO patient = cmbPatient.getValue();

            if (patient == null) return;

            List<Long> sessionIds =
                    paymentBO.getTodaySessionIdsByPatient(
                            patient.getPatientId()
                    );

            cmbSessionId.setItems(
                    FXCollections.observableArrayList(sessionIds)
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSavePayment() {


        String amount = txtAmount.getText().trim();

        try{
          PatientDTO selectedPatient = cmbPatient.getValue();

          Long selectedSessionId = cmbSessionId.getValue();

          if(!amount.matches(AMOUNT_REGEX)){
              new Alert(Alert.AlertType.ERROR, "Invalid Amount").show();
          }


          else if (selectedPatient == null) {
              new Alert(Alert.AlertType.ERROR, "Please select a Patient").show();
              return;
          }

          else if (selectedSessionId == null) {
              new Alert(Alert.AlertType.ERROR, "Please select a Session Id").show();
              return;
          }else {


              double paymentAmount;

              try {
                  paymentAmount = Double.parseDouble(txtAmount.getText().trim());
              } catch (NumberFormatException e) {
                  new Alert(Alert.AlertType.ERROR, "Invalid amount").show();
                  return;
              }

              PaymentDTO paymentDTO =
                      PaymentDTO.builder()
                              .amount(paymentAmount)
                              .paymentDate(LocalDate.now())
                              .patientId(selectedPatient.getPatientId())
                              .sessionId(selectedSessionId)
                              .build();

              boolean result = paymentBO.savePayment(paymentDTO);

              if (result) {
                  new Alert(Alert.AlertType.INFORMATION, "Payment saved successfully!").show();
                  loadTodaySessionIds();
                  loadPaymentTable();
                  clearFields();
              } else {
                  new Alert(Alert.AlertType.ERROR, "Failed to save payment!").show();
              }
          }

        } catch (PaymentProcessingException e) {

            new Alert(
                    Alert.AlertType.ERROR,
                    e.getMessage()
            ).show();

        } catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }


    @FXML
    private void handleSearchPayment(){

        try {
            String searchIdText = txtSearchPayId.getText().trim();

            if (!searchIdText.matches(PAYMENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid payment Id").show();
                return;
            }

                Long id = Long.parseLong(searchIdText);

                PaymentDTO paymentDTO = paymentBO.searchPayment(id);

                if (paymentDTO == null) {
                    new Alert(Alert.AlertType.ERROR, "Payment not found!").show();
                    return;
                }

                paymentId.setText(String.valueOf(paymentDTO.getPaymentId()));
                txtAmount.setText(String.valueOf(paymentDTO.getAmount()));
                paymentDate.setText(String.valueOf(paymentDTO.getPaymentDate()));

                for (PatientDTO patient : cmbPatient.getItems()) {

                    if (patient.getPatientId().equals(paymentDTO.getPatientId())) {
                        cmbPatient.setValue(patient);
                        break;
                    }
                }

                loadTodaySessionIds();

                cmbSessionId.setValue(paymentDTO.getSessionId());

        }catch (NumberFormatException e){
            new Alert(Alert.AlertType.ERROR, "Invalid payment Id").show();

        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleUpdatePayment() {

        String id = String.valueOf(Long.parseLong(paymentId.getText().trim()));
        String amount = txtAmount.getText().trim();

        try{
            PatientDTO selectedPatient = cmbPatient.getValue();

            Long selectedSessionId = cmbSessionId.getValue();

            if(!id.matches(PAYMENT_ID_REGEX)){
                new Alert(Alert.AlertType.ERROR, "Invalid Payment Id").show();
            }
            else if(!amount.matches(AMOUNT_REGEX)){
                new Alert(Alert.AlertType.ERROR, "Invalid Amount").show();
            }


            else if (selectedPatient == null) {
                new Alert(Alert.AlertType.ERROR, "Please select a Patient").show();
                return;
            }

            else if (selectedSessionId == null) {
                new Alert(Alert.AlertType.ERROR, "Please select a Session Id").show();
                return;
            }else {


                double paymentAmount;

                try {
                    paymentAmount = Double.parseDouble(txtAmount.getText().trim());
                } catch (NumberFormatException e) {
                    new Alert(Alert.AlertType.ERROR, "Invalid amount").show();
                    return;
                }

                PaymentDTO paymentDTO =
                        PaymentDTO.builder()
                                .amount(paymentAmount)
                                .paymentDate(LocalDate.now())
                                .patientId(selectedPatient.getPatientId())
                                .sessionId(selectedSessionId)
                                .build();

                boolean result = paymentBO.updatePayment(paymentDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Payment updated successfully!").show();
                    loadTodaySessionIds();
                    loadPaymentTable();
                    clearFields();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Failed to update payment!").show();
                }
            }

        } catch (PaymentProcessingException e) {

            new Alert(
                    Alert.AlertType.ERROR,
                    e.getMessage()
            ).show();

        } catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleResetPayment() {
        clearFields();
        txtSearchPayId.requestFocus();
    }

    private void clearFields() {
        txtSearchPayId.clear();
        txtAmount.clear();
        paymentDate.clear();
        paymentId.clear();
        cmbPatient.getSelectionModel().clearSelection();
        cmbSessionId.getSelectionModel().clearSelection();

    }


    @FXML
    private void handleDeletePayment() {

        try{
            String searchIdText = txtSearchPayId.getText().trim();

            if(!searchIdText.matches(PAYMENT_ID_REGEX)){
                new Alert(Alert.AlertType.ERROR, "Invalid Payment ID").show();
                return;
            }

            Long id = Long.parseLong(searchIdText);

            boolean result = paymentBO.deletePayment(id);

            if(result){
                new Alert(Alert.AlertType.INFORMATION, "Payment deleted successfully").show();

                loadPaymentTable();
                clearFields();
            }else {
                new Alert(Alert.AlertType.ERROR, "Failed to delete payment").show();
            }
        } catch (PaymentProcessingException e) {

            new Alert(
                    Alert.AlertType.ERROR,
                    e.getMessage()
            ).show();

        } catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }

    private void loadPaymentTable() {

        try {
            tblPayment.getItems().clear();

            List<PaymentDTO> paymentList = paymentBO.getAllPayments();

            ObservableList<PaymentTM> obList =FXCollections.observableArrayList();


            for (PaymentDTO paymentDTO : paymentList) {

                obList.add(new PaymentTM(
                        paymentDTO.getPaymentId(),
                        paymentDTO.getAmount(),
                        paymentDTO.getPaymentDate(),
                        paymentDTO.getPatientId(),
                        paymentDTO.getPatientName(),
                        paymentDTO.getSessionId()
                ));
            }

            tblPayment.setItems(obList);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Failed to load payment table!")
                    .show();
        }
    }
}
