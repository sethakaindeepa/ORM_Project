package lk.ijse.orm_project.dto;

import lombok.*;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Builder
public class PaymentDTO {

    private Long paymentId;
    private double amount;
    private LocalDate paymentDate;
    private Long patientId;
    private String patientName;
    private Long sessionId;
}

