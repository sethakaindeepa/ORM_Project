package lk.ijse.orm_project.dao.custom;

import lk.ijse.orm_project.dao.CrudDAO;
import lk.ijse.orm_project.entity.TherapyProgram;

public interface TherapyProgramDAO extends CrudDAO<TherapyProgram,String> {
    public String generateNextId() throws Exception;
    public TherapyProgram searchByName(String name) throws Exception;
}
