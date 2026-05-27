package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.TherapistBO;
import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.DAOFactory;

import lk.ijse.orm_project.dao.custom.TherapistDAO;
import lk.ijse.orm_project.dto.TherapistDTO;
import lk.ijse.orm_project.entity.Therapist;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class TherapistBOImpl implements TherapistBO {

    TherapistDAO therapistDAO = (TherapistDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPIST);

    @Override
    public boolean saveTherapist(TherapistDTO therapistDTO) throws Exception {
        return therapistDAO.save(
                Therapist.builder()
                        .name(therapistDTO.getName())
                        .specialization(therapistDTO.getSpecialization())
                        .email(therapistDTO.getEmail())
                        .phone(therapistDTO.getPhone())
                        .availability(therapistDTO.getAvailability())
                        .build()
        );
    }

    @Override
    public boolean updateTherapist(TherapistDTO therapistDTO)throws Exception{
        return therapistDAO.update(
                Therapist.builder()
                        .therapistId(therapistDTO.getTherapistId())
                        .name(therapistDTO.getName())
                        .specialization(therapistDTO.getSpecialization())
                        .email(therapistDTO.getEmail())
                        .phone(therapistDTO.getPhone())
                        .availability(therapistDTO.getAvailability())
                        .build()
        );
    }

    @Override
    public boolean deleteTherapist(Long id)throws Exception{
        return therapistDAO.delete(id);
    }

    @Override
    public TherapistDTO searchTherapist(Long id)throws Exception{
        Therapist therapist = therapistDAO.search(id);

        if(therapist==null){
            return null;
        }

        return new TherapistDTO(
                therapist.getTherapistId(),
                therapist.getName(),
                therapist.getSpecialization(),
                therapist.getEmail(),
                therapist.getPhone(),
                therapist.getAvailability()
        );
    }

    @Override
    public List<TherapistDTO> getAllTherapists() throws Exception{
        List<Therapist> therapistList = therapistDAO.getAll();

        List<TherapistDTO> dtoList = new ArrayList<>();

        for (Therapist therapist : therapistList) {
            dtoList.add(new TherapistDTO(
                    therapist.getTherapistId(),
                    therapist.getName(),
                    therapist.getSpecialization(),
                    therapist.getEmail(),
                    therapist.getPhone(),
                    therapist.getAvailability()
            ));
        }
        return dtoList;
    }

    @Override
    public List<Object[]> getTherapistSessionCounts() {

        Session session = FactoryConfiguration.getInstance().getSession();

        List<Object[]> result = session.createQuery(
                "SELECT t.name, COUNT(s.id) " +
                        "FROM TherapySession s " +
                        "JOIN s.therapist t " +
                        "GROUP BY t.name",
                Object[].class
        ).list();

        session.close();
        return result;
    }
}
