package lk.ijse.orm_project.dao.impl;

import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.custom.TherapyProgramDAO;

import lk.ijse.orm_project.entity.TherapyProgram;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;


public class TherapyProgramDAOImpl implements TherapyProgramDAO {

    @Override
    public boolean save(TherapyProgram entity) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();



        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.persist(entity);

            transaction.commit();

            return true;

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;

        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(TherapyProgram entity) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();



        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.merge(entity);

            transaction.commit();

            return true;

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;

        } finally {
            session.close();
        }
    }


    @Override
    public boolean delete(String id) throws Exception {

        Session session = FactoryConfiguration.getInstance().getSession();



        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            TherapyProgram program =session.get(TherapyProgram.class, id);


            if (program != null) {

                session.remove(program);

                transaction.commit();

                return true;
            }

            return false;

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
            return false;

        } finally {
            session.close();
        }
    }

    @Override
    public TherapyProgram search(String id) throws Exception {

        Session session =
                FactoryConfiguration
                        .getInstance()
                        .getSession();

        try {

            TherapyProgram therapyProgram =
                    session.get(
                            TherapyProgram.class,
                            id
                    );


            if (therapyProgram != null) {
                Hibernate.initialize(
                        therapyProgram.getTherapists()
                );
            }

            return therapyProgram;

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        } finally {
            session.close();
        }
    }


    @Override
    public List<TherapyProgram> getAll() throws Exception {

        Session session =
                FactoryConfiguration.getInstance().getSession();

        try {

            List<TherapyProgram> programs =
                    session.createQuery(
                            "FROM TherapyProgram",
                            TherapyProgram.class
                    ).list();


            for (TherapyProgram program : programs) {
                program.getTherapists().size();
            }

            return programs;

        } finally {
            session.close();
        }
    }

    @Override
    public String generateNextId() throws Exception {

        Session session = FactoryConfiguration
                .getInstance()
                .getSession();

        String lastId = session.createQuery(
                "SELECT p.programId FROM TherapyProgram p ORDER BY p.programId DESC",
                String.class
        ).setMaxResults(1).uniqueResult();

        session.close();

        if (lastId == null) {
            return "TP001";
        }

        int num = Integer.parseInt(lastId.substring(2));
        num++;

        return String.format("TP%03d", num);
    }

    @Override
    public TherapyProgram searchByName(String name) throws Exception {

        Session session = FactoryConfiguration
                .getInstance()
                .getSession();

        try {
            Query<TherapyProgram> query = session.createQuery(
                    "FROM TherapyProgram WHERE programName = :name",
                    TherapyProgram.class
            );

            query.setParameter("name", name);

            return query.uniqueResult();

        } finally {
            session.close();
        }
    }


}
