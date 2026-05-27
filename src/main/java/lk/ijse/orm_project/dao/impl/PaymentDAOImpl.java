package lk.ijse.orm_project.dao.impl;

import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.custom.PaymentDAO;
import lk.ijse.orm_project.entity.Payment;
import lk.ijse.orm_project.entity.TherapySession;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean save(Payment entity) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();

        Transaction transaction =session.beginTransaction();

        try {


            session.persist(entity);


            TherapySession therapySession = session.get(
                    TherapySession.class,
                    entity.getTherapySession().getSession_id()
            );


            therapySession.setIsPaid("YES");

            session.merge(therapySession);

            transaction.commit();

            return true;

        } catch (Exception e) {

            transaction.rollback();
            e.printStackTrace();
            return false;

        } finally {
            session.close();
        }
    }





    @Override
    public boolean update(Payment entity) throws Exception {

        Session session =  FactoryConfiguration.getInstance().getSession();



        Transaction transaction = session.beginTransaction();


        try {

            session.merge(entity);

            transaction.commit();
            return true;

        } catch (Exception e) {

            transaction.rollback();
            e.printStackTrace();
            return false;

        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Long id) throws Exception {

        Session session =FactoryConfiguration.getInstance().getSession();



        Transaction transaction =  session.beginTransaction();


        try {

            Payment payment = session.get(Payment.class, id);


            if (payment != null) {
                session.remove(payment);
            }

            transaction.commit();

            return true;

        } catch (Exception e) {

            transaction.rollback();
            e.printStackTrace();
            return false;

        } finally {
            session.close();
        }
    }

    @Override
    public Payment search(Long id) throws Exception {

        Session session =FactoryConfiguration.getInstance().getSession();

        return session.get(Payment.class, id);


    }

    @Override
    public List<Payment> getAll() throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();



        return session.createQuery(
                "FROM Payment",
                Payment.class
        ).list();
    }


    @Override
    public List<Long> getTodaySessionIdsByPatient(Long patientId) throws Exception{

        Session session =
                FactoryConfiguration.getInstance()
                        .getSession();

        try {

            String hql = """
                SELECT ts.session_id
                FROM TherapySession ts
                WHERE ts.patient.patientId = :patientId
                AND ts.date = :today
                AND ts.isPaid = 'NO'
                """;

            Query<Long> query = session.createQuery(
                    hql,
                    Long.class
            );

            query.setParameter("patientId", patientId);
            query.setParameter("today", LocalDate.now());

            return query.getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;

        } finally {
            session.close();
        }
    }
}
