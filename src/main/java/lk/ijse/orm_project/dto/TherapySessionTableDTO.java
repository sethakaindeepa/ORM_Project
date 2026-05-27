package lk.ijse.orm_project.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TherapySessionTableDTO {

    private Long sessionId;
    private String date;
    private String time;
    private String status;
    private String isPaid;

    private String patientName;
    private String therapistName;
    private String programName;
}
