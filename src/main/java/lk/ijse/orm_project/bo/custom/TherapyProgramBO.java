package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.TherapyProgramDTO;

import java.util.List;

public interface TherapyProgramBO extends SuperBO{

    public boolean saveProgram(TherapyProgramDTO therapyProgramDTO)throws Exception;
    public boolean updateProgram(TherapyProgramDTO therapyProgramDTO)throws Exception;
    public boolean deleteProgram(String id)throws Exception;
    public TherapyProgramDTO searchProgram(String id)throws Exception;
    public List<TherapyProgramDTO> getAllPrograms() throws Exception;
    public String generateNextId() throws Exception;
    public TherapyProgramDTO searchProgramByName(String name)throws Exception;

}
