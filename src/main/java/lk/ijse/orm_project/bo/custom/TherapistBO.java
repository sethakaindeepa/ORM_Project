package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.TherapistDTO;

import java.util.List;

public interface TherapistBO extends SuperBO{

    public boolean saveTherapist(TherapistDTO therapistDTO) throws Exception;
    public boolean updateTherapist(TherapistDTO therapistDTO)throws Exception;
    public boolean deleteTherapist(Long id)throws Exception;
    public TherapistDTO searchTherapist(Long id)throws Exception;
    public List<TherapistDTO> getAllTherapists() throws Exception;
    public List<Object[]> getTherapistSessionCounts();
}
