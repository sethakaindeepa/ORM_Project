package lk.ijse.orm_project.dto;

import lk.ijse.orm_project.entity.TherapyProgram;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TherapistDTO {
    private Long therapistId;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private String availability;

    @Override
    public String toString() {
        return therapistId + " - " + name;
    }
}
