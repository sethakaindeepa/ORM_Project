package lk.ijse.orm_project.dao.custom;

import lk.ijse.orm_project.dao.CrudDAO;
import lk.ijse.orm_project.entity.Patient;

import java.util.List;

public interface PatientDAO extends CrudDAO<Patient,Long> {

    public List<Patient> getPatientsEnrolledInAllPrograms()throws Exception;
    public List<Object[]>getPatientsWithPrograms()throws Exception;
}
