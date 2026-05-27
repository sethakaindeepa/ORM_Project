package lk.ijse.orm_project.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class PatientDTO {

    private Long patientId;
    private String fullName;
    private String gender;
    private LocalDate dob;
    private String address;
    private String contact;
}
