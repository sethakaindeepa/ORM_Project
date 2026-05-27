package lk.ijse.orm_project.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TherapySessionsDTO {

    private Long sessionId;
    private LocalDate date;
    private LocalTime time;
    private String status;
    private String isPaid;

    private Long patientId;
    private Long therapistId;
    private String programId;
}
