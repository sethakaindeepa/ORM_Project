package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.PaymentDTO;

import java.util.List;

public interface PaymentBO extends SuperBO{

    public boolean savePayment(PaymentDTO dto) throws Exception;
    public boolean updatePayment(PaymentDTO dto) throws Exception;
    public boolean deletePayment(Long id) throws Exception;
    public PaymentDTO searchPayment(Long id) throws Exception;
    public List<PaymentDTO> getAllPayments() throws Exception;
    public List<Long> getTodaySessionIdsByPatient(Long patientId)throws Exception;
    public int countPaidPayments();
    public int countPendingPayments();
    public int countFailedPayments();

}
