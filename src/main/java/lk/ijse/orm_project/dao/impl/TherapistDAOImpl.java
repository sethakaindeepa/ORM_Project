package lk.ijse.orm_project.dao.impl;


import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.custom.TherapistDAO;
import lk.ijse.orm_project.entity.Patient;
import lk.ijse.orm_project.entity.Therapist;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class TherapistDAOImpl implements TherapistDAO {


    @Override
    public boolean save(Therapist entity) throws Exception {


        Transaction transaction = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {


            transaction = session.beginTransaction();

            session.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

            throw new RuntimeException("Failed to save therapist", e);
        }
    }

        @Override
        public boolean update(Therapist entity) throws Exception{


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
                throw new RuntimeException("Failed to update therapist",e);
            }
        }

    @Override
    public boolean delete(Long id)  throws Exception{

        Transaction transaction = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()){

            transaction = session.beginTransaction();

            Therapist therapist = session.get(Therapist.class,id);

            if(therapist!=null){
                session.remove(therapist);
            }

            transaction.commit();

            return true;
        }catch (Exception e){

            if(transaction!=null){
                transaction.rollback();
            }

            e.printStackTrace();

            throw new RuntimeException("Failed to delete therapist",e);
        }
    }

    @Override
    public Therapist search(Long id)  throws Exception{

        try(Session session = FactoryConfiguration.getInstance().getSession()){
            return  session.get(Therapist.class,id);
        }catch (Exception e){

            e.printStackTrace();

            throw new RuntimeException("Failed to search therapist",e);
        }
    }

    @Override
    public List<Therapist> getAll()  throws Exception{

        try(Session session = FactoryConfiguration.getInstance().getSession()){

            return  session.createQuery("FROM Therapist ", Therapist.class).list();
        }catch (Exception e){

            e.printStackTrace();

            throw new RuntimeException("Failed to retrieve therapists",e);
        }
    }


}
