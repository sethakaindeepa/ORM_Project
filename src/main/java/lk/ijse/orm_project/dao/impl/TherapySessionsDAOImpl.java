package lk.ijse.orm_project.dao.impl;

import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.custom.TherapySessionsDAO;
import lk.ijse.orm_project.dto.TherapySessionTableDTO;
import lk.ijse.orm_project.entity.TherapySession;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class TherapySessionsDAOImpl implements TherapySessionsDAO {

    @Override
    public boolean save(TherapySession entity) throws Exception {
        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction = session.beginTransaction();

        try{
            session.persist(entity);

            transaction.commit();
            return true;
        }catch(Exception e){
            transaction.rollback();
            e.printStackTrace();
            return false;
        }finally{
            session.close();
        }
    }

    @Override
    public boolean update(TherapySession entity) throws Exception {
        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction = session.beginTransaction();

        try{

            session.merge(entity);

            transaction.commit();
            return true;
        }catch(Exception e){
            transaction.rollback();
            e.printStackTrace();
            return false;
        }finally{
            session.close();
        }
    }

    @Override
    public boolean delete(Long id) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction = session.beginTransaction();

        try{
            TherapySession therapySession = session.get(
                    TherapySession.class,
                    id);

            if(therapySession != null){

                session.remove(therapySession);

                transaction.commit();
                return true;
            }

            return false;

        }catch(Exception e){
            transaction.rollback();
            e.printStackTrace();
            return false;
        }finally{
            session.close();
        }
    }

    @Override
    public TherapySession search(Long id) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        try {

        TherapySession therapySession = session.get(
                TherapySession.class,
                id);

        if(therapySession != null){

            if (therapySession.getPatient() != null){
                therapySession.getPatient().getPatientId();
            }

            if (therapySession.getTherapist() != null){
                therapySession.getTherapist().getTherapistId();
            }

            if(therapySession.getTherapyProgram() != null){
                therapySession.getTherapyProgram().getProgramId();
            }
        }
        return therapySession;

        }catch(Exception e){

            e.printStackTrace();
            return null;
        }finally{
            session.close();
        }
    }

    @Override
    public List<TherapySession> getAll() throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        try {
            List<TherapySession> sessionList = session.createQuery(
                    "FROM TherapySession",
                    TherapySession.class
                    ).list();

            for(TherapySession therapySession : sessionList){

                if(therapySession.getPatient() != null){
                    therapySession.getPatient().getPatientId();
                }

                if(therapySession.getTherapist() != null){
                    therapySession.getTherapist().getTherapistId();
                }

                if(therapySession.getTherapyProgram() != null){
                    therapySession.getTherapyProgram().getProgramId();
                }
            }

            return sessionList;
        }finally{
            session.close();
        }
    }

    @Override
    public List<TherapySessionTableDTO> getAllSessionsWithNames() throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        try {
            String sql = """
            SELECT 
                ts.session_id,
                ts.date,
                ts.time,
                ts.status,
                ts.isPaid,

                p.fullName,
                t.name,
                tp.programName

            FROM therapy_sessions ts
            INNER JOIN patients p ON ts.patient_id = p.patient_id
            INNER JOIN therapists t ON ts.therapist_id = t.therapist_id
            INNER JOIN therapy_programs tp ON ts.program_id = tp.program_id
        """;

            Query query = session.createNativeQuery(sql);

            List<Object[]> results = query.getResultList();

            List<TherapySessionTableDTO> list = new ArrayList<>();

            for (Object[] row : results) {

                TherapySessionTableDTO dto = new TherapySessionTableDTO(
                        ((Number) row[0]).longValue(),   // session_id
                        row[1].toString(),              // date
                        row[2].toString(),              // time
                        row[3].toString(),              // status
                        row[4].toString(),              // is_paid
                        row[5].toString(),              // patient name
                        row[6].toString(),              // therapist name
                        row[7].toString()               // program name
                );

                list.add(dto);
            }

            return list;

        } catch (Exception e) {
            e.printStackTrace();
            throw e;

        } finally {
            session.close();
        }
    }
}
