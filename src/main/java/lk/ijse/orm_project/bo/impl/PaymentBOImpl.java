package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.PaymentBO;
import lk.ijse.orm_project.bo.custom.SuperBO;
import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.DAOFactory;
import lk.ijse.orm_project.dao.custom.PaymentDAO;
import lk.ijse.orm_project.dto.PaymentDTO;
import lk.ijse.orm_project.entity.Patient;
import lk.ijse.orm_project.entity.Payment;
import lk.ijse.orm_project.entity.TherapySession;
import lk.ijse.orm_project.exception.PaymentProcessingException;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class PaymentBOImpl implements PaymentBO {

    private final PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getInstance() .getDAO(DAOFactory.DAOTypes.PAYMENT);

    @Override
    public boolean savePayment(PaymentDTO dto) throws Exception {

        if (dto == null) {
            throw new PaymentProcessingException(
                    "Payment data is missing"
            );
        }

        if (dto.getAmount() <= 0) {
            throw new PaymentProcessingException(
                    "Invalid payment amount"
            );
        }

        if (dto.getPatientId() == null) {
            throw new PaymentProcessingException(
                    "Patient is required"
            );
        }

        if (dto.getSessionId() == null) {
            throw new PaymentProcessingException(
                    "Therapy session is required"
            );
        }

        try {

            Payment payment = Payment.builder()
                    .amount(dto.getAmount())
                    .paymentDate(dto.getPaymentDate())
                    .patient(
                            Patient.builder()
                                    .patientId(dto.getPatientId())
                                    .build()
                    )
                    .therapySession(
                            TherapySession.builder()
                                    .session_id(dto.getSessionId())
                                    .build()
                    )
                    .build();

            boolean isSaved = paymentDAO.save(payment);

            if (!isSaved) {
                throw new PaymentProcessingException(
                        "Failed to process payment"
                );
            }

            return true;

        } catch (Exception e) {
            throw new PaymentProcessingException(
                    "Payment processing failed: "
                            + e.getMessage()
            );
        }
    }



    @Override
    public boolean updatePayment(PaymentDTO dto)
            throws Exception {

        if (dto.getPaymentId() == null) {
            throw new PaymentProcessingException(
                    "Payment ID is required"
            );
        }

        if (dto.getAmount() <= 0) {
            throw new PaymentProcessingException(
                    "Invalid payment amount"
            );
        }

        try {

            Payment payment = Payment.builder()
                    .paymentId(dto.getPaymentId())
                    .amount(dto.getAmount())
                    .paymentDate(dto.getPaymentDate())
                    .patient(
                            Patient.builder()
                                    .patientId(dto.getPatientId())
                                    .build()
                    )
                    .therapySession(
                            TherapySession.builder()
                                    .session_id(dto.getSessionId())
                                    .build()
                    )
                    .build();

            boolean updated =
                    paymentDAO.update(payment);

            if (!updated) {
                throw new PaymentProcessingException(
                        "Failed to update payment"
                );
            }

            return true;

        } catch (Exception e) {

            throw new PaymentProcessingException(
                    "Payment update failed: "
                            + e.getMessage()
            );
        }
    }

    @Override
    public boolean deletePayment(Long id)
            throws Exception {

        if (id == null) {
            throw new PaymentProcessingException(
                    "Payment ID is required"
            );
        }

        boolean deleted =
                paymentDAO.delete(id);

        if (!deleted) {
            throw new PaymentProcessingException(
                    "Payment deletion failed"
            );
        }

        return true;
    }

    @Override
    public PaymentDTO searchPayment(Long id) throws Exception {

        Payment payment = paymentDAO.search(id);

        if (payment == null) {
            return null;
        }

        return PaymentDTO.builder()
                .paymentId(payment.getPaymentId())
                .amount(payment.getAmount())
                .paymentDate(payment.getPaymentDate())
                .patientId(payment.getPatient().getPatientId())
                .sessionId(payment.getTherapySession().getSession_id())
                .build();
    }

    @Override
    public List<PaymentDTO> getAllPayments() throws Exception {

        List<Payment> paymentList = paymentDAO.getAll();
        List<PaymentDTO> dtoList = new ArrayList<>();

        for (Payment payment : paymentList) {

            dtoList.add(
                    PaymentDTO.builder()
                            .paymentId(payment.getPaymentId())
                            .amount(payment.getAmount())
                            .paymentDate(payment.getPaymentDate())
                            .patientId(payment.getPatient().getPatientId())
                            .patientName(payment.getPatient().getFullName())
                            .sessionId(payment.getTherapySession().getSession_id())
                            .build()
            );
        }

        return dtoList;
    }


    @Override
    public List<Long> getTodaySessionIdsByPatient(Long patientId)
            throws Exception {

        return paymentDAO.getTodaySessionIdsByPatient(patientId);
    }

    public int countPaidPayments() {

        Session session = FactoryConfiguration.getInstance().getSession();

        Long count = session.createQuery(
                "SELECT COUNT(p.id) FROM Payment p WHERE p.amount > 0",
                Long.class
        ).uniqueResult();

        session.close();
        return count != null ? count.intValue() : 0;
    }

    public int countPendingPayments() {

        Session session = FactoryConfiguration.getInstance().getSession();

        Long count = session.createQuery(
                "SELECT COUNT(p.id) FROM Payment p WHERE p.amount IS NULL OR p.amount = 0",
                Long.class
        ).uniqueResult();

        session.close();
        return count != null ? count.intValue() : 0;
    }

    public int countFailedPayments() {

        Session session = FactoryConfiguration.getInstance().getSession();

        Long count = session.createQuery(
                "SELECT COUNT(p.id) FROM Payment p WHERE p.amount IS NULL",
                Long.class
        ).uniqueResult();

        session.close();
        return count != null ? count.intValue() : 0;
    }
}
