package lk.ijse.orm_project.dao.impl;

import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.custom.PatientDAO;
import lk.ijse.orm_project.entity.Patient;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class PatientDAOImpl implements PatientDAO {

    @Override
    public boolean save(Patient entity) throws Exception{



        Transaction transaction = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()){


            transaction = session.beginTransaction();

            session.persist(entity);
            transaction.commit();
            return true;
        }catch (Exception e){
            if(transaction!=null){
                transaction.rollback();
            }

            e.printStackTrace();

            throw new RuntimeException("Failed to save patient",e);
        }



    }

    @Override
    public boolean update(Patient entity) throws Exception{


        Transaction transaction = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()){


            transaction = session.beginTransaction();

            session.merge(entity);
            transaction.commit();
            return true;
        }catch (Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Failed to update patient",e);
        }
    }

    @Override
    public boolean delete(Long id)  throws Exception{

        Transaction transaction = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()){

            transaction = session.beginTransaction();

            Patient patient = session.get(Patient.class,id);

            if(patient!=null){
                session.remove(patient);
            }

            transaction.commit();

            return true;
        }catch (Exception e){

            if(transaction!=null){
                transaction.rollback();
            }

            e.printStackTrace();

            throw new RuntimeException("Failed to delete patient",e);
        }
    }


    @Override
    public Patient search(Long id)  throws Exception{

        try(Session session = FactoryConfiguration.getInstance().getSession()){
            return  session.get(Patient.class,id);
        }catch (Exception e){

            e.printStackTrace();

            throw new RuntimeException("Failed to search patient",e);
        }
    }

    @Override
    public List<Patient> getAll()  throws Exception{

        try(Session session = FactoryConfiguration.getInstance().getSession()){

            return  session.createQuery("FROM Patient", Patient.class).list();
        }catch (Exception e){

            e.printStackTrace();

            throw new RuntimeException("Failed to retrieve patients",e);
        }
    }

    @Override
    public List<Patient>getPatientsEnrolledInAllPrograms()throws Exception {

        Session session =FactoryConfiguration.getInstance().getSession();






        try {

            String hql =
                    "SELECT p " +
                            "FROM TherapySession ts " +
                            "JOIN ts.patient p " +
                            "JOIN ts.therapyProgram tp " +
                            "GROUP BY p.patientId " +
                            "HAVING COUNT(DISTINCT tp.programId) = (" +
                            "SELECT COUNT(tp2.programId) " +
                            "FROM TherapyProgram tp2" +
                            ")";

            Query<Patient> query = session.createQuery(
                    hql,
                    Patient.class
            );


            return query.list();

        } finally {
            session.close();
        }
    }

    @Override
    public List<Object[]>getPatientsWithPrograms()throws Exception {



        Session session =FactoryConfiguration.getInstance().getSession();




        try {

            String hql =
                    "SELECT p.patientId, " +
                            "p.fullName, " +
                            "tp.programId, " +
                            "tp.programName " +
                            "FROM TherapySession ts " +
                            "JOIN ts.patient p " +
                            "JOIN ts.therapyProgram tp " +
                            "ORDER BY p.patientId";

            Query<Object[]> query =
                    session.createQuery(
                            hql,
                            Object[].class
                    );

            return query.list();

        } finally {
            session.close();
        }
    }
}
