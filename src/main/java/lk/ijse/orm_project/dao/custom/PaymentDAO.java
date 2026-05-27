package lk.ijse.orm_project.dao.custom;

import lk.ijse.orm_project.dao.CrudDAO;
import lk.ijse.orm_project.entity.Payment;

import java.util.List;

public interface PaymentDAO extends CrudDAO<Payment,Long> {

    public List<Long> getTodaySessionIdsByPatient(Long patientId) throws Exception;
}
