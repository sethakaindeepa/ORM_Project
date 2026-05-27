package lk.ijse.orm_project.entity;


import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="payment_id")
    private Long paymentId;

    @Column(nullable = false, length = 200)
    private double amount;

    @Column(nullable = false, length = 100)
    private LocalDate paymentDate;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "patient_id")
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private TherapySession therapySession;
}
