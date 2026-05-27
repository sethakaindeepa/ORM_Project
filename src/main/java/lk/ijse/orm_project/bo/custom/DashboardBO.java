package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.TodaySessionTM;

import java.util.List;

public interface DashboardBO extends SuperBO{

    public long getTotalPatients();
    public long getTodayAppointments();
    public long getActiveTherapists();
    List<TodaySessionTM> getTodaySessions();
}
