package lk.ijse.orm_project.dto;

import lk.ijse.orm_project.entity.Therapist;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TherapyProgramDTO {
    private String programId;
    private String programName;
    private String duration;
    private double fee;
    private String description;

    private Long therapistId;
}
