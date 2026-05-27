package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.TherapySessionsBO;
import lk.ijse.orm_project.dao.DAOFactory;
import lk.ijse.orm_project.dao.custom.PatientDAO;
import lk.ijse.orm_project.dao.custom.TherapistDAO;
import lk.ijse.orm_project.dao.custom.TherapySessionsDAO;
import lk.ijse.orm_project.dao.custom.TherapyProgramDAO;
import lk.ijse.orm_project.dto.TherapySessionTableDTO;
import lk.ijse.orm_project.dto.TherapySessionsDTO;
import lk.ijse.orm_project.entity.Patient;
import lk.ijse.orm_project.entity.Therapist;
import lk.ijse.orm_project.entity.TherapyProgram;
import lk.ijse.orm_project.entity.TherapySession;

import java.util.ArrayList;
import java.util.List;

public class TherapySessionsBOImpl implements TherapySessionsBO {

    private final TherapySessionsDAO therapySessionsDAO = (TherapySessionsDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPY_SESSIONS);
    private final PatientDAO patientDAO =  (PatientDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PATIENT);
    private final TherapistDAO therapistDAO = (TherapistDAO)  DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPIST);
    private final TherapyProgramDAO therapy_programDAO = (TherapyProgramDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPY_PROGRAM);

    @Override
    public boolean saveSession(TherapySessionsDTO dto) throws Exception{

        Patient patient = patientDAO.search(dto.getPatientId());
        Therapist therapist = therapistDAO.search(dto.getTherapistId());
        TherapyProgram program = therapy_programDAO.search(dto.getProgramId());

        TherapySession therapySession = TherapySession.builder()
                .date(dto.getDate())
                .time(dto.getTime())
                .status(dto.getStatus())
                .isPaid(dto.getIsPaid())
                .patient(patient)
                .therapist(therapist)
                .therapyProgram(program)
                .build();

        return therapySessionsDAO.save(therapySession);
    }

    @Override
    public boolean updateSession(TherapySessionsDTO dto) throws Exception{

        Patient patient = patientDAO.search(dto.getPatientId());
        Therapist therapist = therapistDAO.search(dto.getTherapistId());
        TherapyProgram program = therapy_programDAO.search(dto.getProgramId());

        TherapySession session = TherapySession.builder()
                .session_id(dto.getSessionId())
                .date(dto.getDate())
                .time(dto.getTime())
                .status(dto.getStatus())
                .isPaid(dto.getIsPaid())
                .patient(patient)
                .therapist(therapist)
                .therapyProgram(program)
                .build();

        return therapySessionsDAO.update(session);
    }


    @Override
    public boolean deleteSession(Long id) throws Exception{

        TherapySession session = therapySessionsDAO.search(id);

        if(session!=null){
            return therapySessionsDAO.delete(id);
        }

        return false;
    }

    @Override
    public TherapySessionsDTO searchSession(Long id) throws Exception{

        TherapySession session = therapySessionsDAO.search(id);

        if(session!=null){

            return new TherapySessionsDTO(
                    session.getSession_id(),
                    session.getDate(),
                    session.getTime(),
                    session.getStatus(),
                    session.getIsPaid(),
                    session.getPatient().getPatientId(),
                    session.getTherapist().getTherapistId(),
                    session.getTherapyProgram().getProgramId()
            );
        }

        return null;
    }

    @Override
    public List<TherapySessionsDTO> getAllSessions() throws Exception{

        List<TherapySession> sessions = therapySessionsDAO.getAll();

        List<TherapySessionsDTO> dtoList = new ArrayList<>();

        for(TherapySession session : sessions){

            dtoList.add(new TherapySessionsDTO(
                    session.getSession_id(),
                    session.getDate(),
                    session.getTime(),
                    session.getStatus(),
                    session.getIsPaid(),
                    session.getPatient().getPatientId(),
                    session.getTherapist().getTherapistId(),
                    session.getTherapyProgram().getProgramId()
            ));
        }
        return dtoList;
    }

    @Override
    public List<TherapySessionTableDTO> getAllSessionsWithNames() throws Exception {

        return therapySessionsDAO.getAllSessionsWithNames();
    }
}
