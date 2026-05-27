package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.PatientBO;
import lk.ijse.orm_project.bo.custom.TherapyProgramBO;
import lk.ijse.orm_project.dao.DAOFactory;
import lk.ijse.orm_project.dao.custom.PatientDAO;
import lk.ijse.orm_project.dto.PatientDTO;
import lk.ijse.orm_project.dto.PatientProgramDTO;
import lk.ijse.orm_project.entity.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientBOImpl implements PatientBO {

    PatientDAO patientDAO = (PatientDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PATIENT);

    @Override
    public boolean savePatient(PatientDTO patientDTO)throws Exception{
        return patientDAO.save(
                Patient.builder()
                        .fullName(patientDTO.getFullName())
                        .gender(patientDTO.getGender())
                        .dob(patientDTO.getDob())
                        .address(patientDTO.getAddress())
                        .contact(patientDTO.getContact())
                        .build()
        );
    }

    @Override
    public boolean updatePatient(PatientDTO patientDTO)throws Exception{
        return patientDAO.update(
                Patient.builder()
                        .patientId(patientDTO.getPatientId())
                        .fullName(patientDTO.getFullName())
                        .gender(patientDTO.getGender())
                        .dob(patientDTO.getDob())
                        .address(patientDTO.getAddress())
                        .contact(patientDTO.getContact())
                        .build()
        );
    }

    @Override
    public boolean deletePatient(Long id)throws Exception{
        return patientDAO.delete(id);
    }

    @Override
    public PatientDTO searchPatient(Long id)throws Exception{
        Patient patient = patientDAO.search(id);

        if(patient == null){
            return null;
        }

        return new PatientDTO(
                patient.getPatientId(),
                patient.getFullName(),
                patient.getGender(),
                patient.getDob(),
                patient.getAddress(),
                patient.getContact()
        );
    }

    @Override
    public List<PatientDTO> getAllPatients() throws Exception{
        List<Patient> patientList = patientDAO.getAll();

        List<PatientDTO> dtoList = new ArrayList<>();

        for(Patient patient : patientList){
            dtoList.add(new PatientDTO(
                            patient.getPatientId(),
                            patient.getFullName(),
                            patient.getGender(),
                            patient.getDob(),
                            patient.getAddress(),
                            patient.getContact()
            )
            );
        }
        return dtoList;
    }

    @Override
    public List<PatientDTO>getPatientsEnrolledInAllPrograms()throws Exception {



        List<Patient> patients =patientDAO.getPatientsEnrolledInAllPrograms();



        List<PatientDTO> dtoList =new ArrayList<>();


        for (Patient patient : patients) {

            dtoList.add(
                    PatientDTO.builder()
                            .patientId(
                                    patient.getPatientId()
                            )
                            .fullName(
                                    patient.getFullName()
                            )
                            .gender(
                                    patient.getGender()
                            )
                            .dob(
                                    patient.getDob()
                            )
                            .address(
                                    patient.getAddress()
                            ).contact(
                                    patient.getContact()
                            )
                            .build()
            );
        }

        return dtoList;
    }

    @Override
    public List<PatientProgramDTO>getPatientsWithPrograms()throws Exception {



        List<Object[]> result =patientDAO.getPatientsWithPrograms();



        List<PatientProgramDTO>dtoList =new ArrayList<>();



        for (Object[] row : result) {

            dtoList.add(
                    PatientProgramDTO
                            .builder()
                            .patientId(
                                    (Long) row[0]
                            )
                            .patientName(
                                    (String) row[1]
                            )
                            .programId(
                                    (String) row[2]
                            )
                            .programName(
                                    (String) row[3]
                            )
                            .build()
            );
        }

        return dtoList;
    }
}
