package lk.ijse.orm_project.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TodaySessionTM {
    private Long sessionId;
    private String patientName;
    private String therapistName;
    private String time;
    private String programName;
    private String status;
}
