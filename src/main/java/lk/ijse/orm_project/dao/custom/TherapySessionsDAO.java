package lk.ijse.orm_project.dao.custom;

import lk.ijse.orm_project.dao.CrudDAO;
import lk.ijse.orm_project.dto.TherapySessionTableDTO;
import lk.ijse.orm_project.entity.TherapySession;

import java.util.List;

public interface TherapySessionsDAO extends CrudDAO<TherapySession,Long> {
    public List<TherapySessionTableDTO> getAllSessionsWithNames() throws Exception;
}
