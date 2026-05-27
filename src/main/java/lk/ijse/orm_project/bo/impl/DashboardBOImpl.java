package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.DashboardBO;
import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dto.TodaySessionTM;
import lk.ijse.orm_project.entity.TherapySession;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DashboardBOImpl implements DashboardBO {

    @Override
    public long getTotalPatients() {

        Session session = FactoryConfiguration.getInstance().getSession();
        return session.createQuery(
                "select count(p.id) from Patient p",
                Long.class
        ).uniqueResult();

    }

    @Override
    public long getTodayAppointments() {

        Session session = FactoryConfiguration.getInstance().getSession();

        return session.createQuery(
                        "select count(t.id) " +
                                "from TherapySession t " +
                                "where t.date = :today",
                        Long.class
                )
                .setParameter(
                        "today",
                        LocalDate.now()
                )
                .uniqueResult();
    }


    @Override
    public long getActiveTherapists() {

        Session session =FactoryConfiguration.getInstance().getSession();

        return session.createQuery(
                "select count(t.id) " +
                        "from Therapist t "
                        ,
                Long.class
        ).uniqueResult();
    }

    @Override
    public List<TodaySessionTM> getTodaySessions() {

        Session session = FactoryConfiguration
                .getInstance()
                .getSession();

        try {

            LocalDate today = LocalDate.now();

            List<TherapySession> sessions =
                    session.createQuery(
                                    "FROM TherapySession ts " +
                                            "WHERE ts.date = :today",
                                    TherapySession.class
                            )
                            .setParameter("today", today)
                            .list();

            List<TodaySessionTM> list =
                    new ArrayList<>();

            for (TherapySession ts : sessions) {

                list.add(new TodaySessionTM(
                        ts.getSession_id(),
                        ts.getPatient().getFullName(),
                        ts.getTherapist().getName(),
                        ts.getTime().toString(),
                        ts.getTherapyProgram().getProgramName(),
                        "Scheduled"
                ));
            }

            return list;

        } finally {
            session.close();
        }
    }







}
