package lk.ijse.orm_project.dao;

import lk.ijse.orm_project.dao.impl.*;

public class DAOFactory {
    private static DAOFactory instance;
    private DAOFactory(){}
    public static DAOFactory getInstance(){
        return instance == null ? instance = new DAOFactory() : instance;
    }

    public enum DAOTypes{
        PATIENT,
        PAYMENT,
        THERAPIST,
        THERAPY_PROGRAM,
        THERAPY_SESSIONS,
        USER

    }

    public SuperDAO getDAO(DAOTypes daoType){
        switch (daoType){
            case PATIENT:
                return new PatientDAOImpl();
            case PAYMENT:
                return new PaymentDAOImpl();
            case THERAPIST:
                return new TherapistDAOImpl();
            case THERAPY_PROGRAM:
                return new TherapyProgramDAOImpl();
            case THERAPY_SESSIONS:
                return new TherapySessionsDAOImpl();
            case USER:
                return new UserDAOImpl();
            default:
                return null;
        }
    }
}
