package lk.ijse.orm_project.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.PaymentBO;
import lk.ijse.orm_project.bo.custom.TherapistBO;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ReportController implements Initializable {

    @FXML
    private BarChart<String, Number> therapistBarChart;

    @FXML
    private PieChart paymentPieChart;

    TherapistBO therapistBO = (TherapistBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.THERAPIST);
    private final PaymentBO paymentBO =(PaymentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PAYMENT);


    public void initialize(URL url, ResourceBundle rb) {

        loadTherapistBarChart();
        loadPaymentPieChart();
    }

    public void loadTherapistBarChart() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Therapist Performance");

        List<Object[]> data = therapistBO.getTherapistSessionCounts();

        for (Object[] row : data) {
            String name = (String) row[0];
            Long count = (Long) row[1];

            series.getData().add(new XYChart.Data<>(name, count));
        }

        therapistBarChart.getData().clear();
        therapistBarChart.getData().add(series);
    }

    public void loadPaymentPieChart() {

        int paid = paymentBO.countPaidPayments();
        int pending = paymentBO.countPendingPayments();
        int failed = paymentBO.countFailedPayments();

        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList(
                new PieChart.Data("Paid", paid),
                new PieChart.Data("Pending", pending),
                new PieChart.Data("Failed", failed)
        );

        paymentPieChart.setData(pieData);
        paymentPieChart.setTitle("Payment Status Overview");
    }
}
