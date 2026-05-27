package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.TherapySessionTableDTO;
import lk.ijse.orm_project.dto.TherapySessionsDTO;

import java.util.List;

public interface TherapySessionsBO extends SuperBO{
    public boolean saveSession(TherapySessionsDTO dto) throws Exception;
    public boolean updateSession(TherapySessionsDTO dto) throws Exception;
    public boolean deleteSession(Long id) throws Exception;
    public TherapySessionsDTO searchSession(Long id) throws Exception;
    public List<TherapySessionsDTO> getAllSessions() throws Exception;
    public List<TherapySessionTableDTO> getAllSessionsWithNames() throws Exception;
}
