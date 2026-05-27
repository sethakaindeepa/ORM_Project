package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.TherapyProgramBO;
import lk.ijse.orm_project.dao.DAOFactory;
import lk.ijse.orm_project.dao.custom.TherapistDAO;
import lk.ijse.orm_project.dao.custom.TherapyProgramDAO;
import lk.ijse.orm_project.dto.TherapyProgramDTO;
import lk.ijse.orm_project.entity.Therapist;
import lk.ijse.orm_project.entity.TherapyProgram;

import java.util.ArrayList;
import java.util.List;

public class TherapyProgramBOImpl implements TherapyProgramBO {

    TherapyProgramDAO therapy_programDAO = (TherapyProgramDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPY_PROGRAM);
    TherapistDAO therapistDAO = (TherapistDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.THERAPIST);

    @Override
    public boolean saveProgram(TherapyProgramDTO therapyProgramDTO) throws Exception {
        Therapist therapist = therapistDAO.search(therapyProgramDTO.getTherapistId());

        List<Therapist> therapistList = new ArrayList<>();

        if (therapist != null) {
            therapistList.add(therapist);
        }

        TherapyProgram program = TherapyProgram.builder()
                .programId(therapyProgramDTO.getProgramId())
                .programName(therapyProgramDTO.getProgramName())
                .duration(therapyProgramDTO.getDuration())
                .fee(therapyProgramDTO.getFee())
                .description(therapyProgramDTO.getDescription())
                .therapists(therapistList)
                .build();

        return therapy_programDAO.save(program);
    }


    @Override
    public boolean updateProgram(TherapyProgramDTO therapyProgramDTO) throws Exception {
        Therapist therapist = therapistDAO.search(therapyProgramDTO.getTherapistId());

        List<Therapist> therapistList = new ArrayList<>();

        if (therapist != null) {
            therapistList.add(therapist);
        }

        TherapyProgram program = TherapyProgram.builder()
                .programId(therapyProgramDTO.getProgramId())
                .programName(therapyProgramDTO.getProgramName())
                .duration(therapyProgramDTO.getDuration())
                .fee(therapyProgramDTO.getFee())
                .description(therapyProgramDTO.getDescription())
                .therapists(therapistList)
                .build();

        return therapy_programDAO.update(program);
    }

    @Override
    public boolean deleteProgram(String id) throws Exception {
        return therapy_programDAO.delete(id);


    }


    @Override
    public TherapyProgramDTO searchProgram(String id) throws Exception {

        TherapyProgram therapyProgram =
                therapy_programDAO.search(id);

        if (therapyProgram != null) {

            Long therapistId = null;

            if (therapyProgram.getTherapists() != null
                    && !therapyProgram.getTherapists().isEmpty()) {

                therapistId =
                        therapyProgram.getTherapists()
                                .get(0)
                                .getTherapistId();
            }

            return new TherapyProgramDTO(
                    therapyProgram.getProgramId(),
                    therapyProgram.getProgramName(),
                    therapyProgram.getDuration(),
                    therapyProgram.getFee(),
                    therapyProgram.getDescription(),
                    therapistId
            );
        }

        return null;
    }


    @Override
    public List<TherapyProgramDTO> getAllPrograms() throws Exception {
        List<TherapyProgram> programList = therapy_programDAO.getAll();

        List<TherapyProgramDTO> dtoList = new ArrayList<>();

        for (TherapyProgram program : programList) {

            Long therapistId = null;

            if (!program.getTherapists().isEmpty()) {

                therapistId = program.getTherapists().get(0).getTherapistId();
            }

            dtoList.add(TherapyProgramDTO.builder()
                    .programId(program.getProgramId())
                    .programName(program.getProgramName())
                    .duration(program.getDuration())
                    .fee(program.getFee())
                    .description(program.getDescription())
                    .therapistId(therapistId)
                    .build()
            );
        }

        return dtoList;
    }

    @Override
    public String generateNextId() throws Exception {
        return therapy_programDAO.generateNextId();
    }


    @Override
    public TherapyProgramDTO searchProgramByName(String name)
            throws Exception {

        TherapyProgram therapyProgram =
                therapy_programDAO.searchByName(name);

        if (therapyProgram != null) {

            Long therapistId = null;

            if (therapyProgram.getTherapists() != null
                    && !therapyProgram.getTherapists().isEmpty()) {

                therapistId = therapyProgram
                        .getTherapists()
                        .get(0)
                        .getTherapistId();
            }

            return TherapyProgramDTO.builder()
                    .programId(therapyProgram.getProgramId())
                    .programName(therapyProgram.getProgramName())
                    .duration(therapyProgram.getDuration())
                    .fee(therapyProgram.getFee())
                    .description(therapyProgram.getDescription())
                    .therapistId(therapistId)
                    .build();
        }

        return null;
    }
}














































