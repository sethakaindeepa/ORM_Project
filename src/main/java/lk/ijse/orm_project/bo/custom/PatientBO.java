package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.PatientDTO;
import lk.ijse.orm_project.dto.PatientProgramDTO;

import java.util.List;

public interface PatientBO extends SuperBO{

    public boolean savePatient(PatientDTO patientDTO)throws Exception;
    public boolean updatePatient(PatientDTO patientDTO)throws Exception;
    public boolean deletePatient(Long id)throws Exception;
    public PatientDTO searchPatient(Long id)throws Exception;
    public List<PatientDTO> getAllPatients() throws Exception;
    public List<PatientDTO>getPatientsEnrolledInAllPrograms()throws Exception;
    public List<PatientProgramDTO>getPatientsWithPrograms()throws Exception;
}
