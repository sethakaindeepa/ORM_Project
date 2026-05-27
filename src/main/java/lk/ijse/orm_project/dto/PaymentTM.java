package lk.ijse.orm_project.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PaymentTM {
    private Long paymentId;
    private Double amount;
    private LocalDate paymentDate;
    private Long patientId;
    private String patientName;
    private Long sessionId;
}
