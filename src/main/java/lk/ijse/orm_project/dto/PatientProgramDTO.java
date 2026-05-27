package lk.ijse.orm_project.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PatientProgramDTO {

    private Long patientId;
    private String patientName;
    private String programId;
    private String programName;
}