package lk.ijse.orm_project.bo;

import lk.ijse.orm_project.bo.custom.DashboardBO;
import lk.ijse.orm_project.bo.custom.SuperBO;
import lk.ijse.orm_project.bo.impl.*;

public class BOFactory {
    private static BOFactory instance;
    private BOFactory(){}
    public static BOFactory getInstance(){
        return instance==null?instance=new BOFactory():instance;
    }

    public enum BOTypes{
        DASHBOARD,
        PATIENT,
        PAYMENT,
        THERAPIST,
        THERAPY_PROGRAM,
        THERAPY_SESSIONS,
        USER
    }

    public SuperBO getBO(BOTypes boType){
        switch (boType){
            case DASHBOARD:
                return new DashboardBOImpl();
            case PATIENT:
                return new PatientBOImpl();
            case PAYMENT:
                return new PaymentBOImpl();
            case THERAPIST:
                return new TherapistBOImpl();
            case THERAPY_PROGRAM:
                return new TherapyProgramBOImpl();
            case THERAPY_SESSIONS:
                return new TherapySessionsBOImpl();

            case USER:
                return  new UserBOImpl();
            default:
                return null;
        }
    }
}
