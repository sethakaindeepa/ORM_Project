package lk.ijse.orm_project.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name = "therapy_sessions")
public class TherapySession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="session_id")
    private Long session_id;

    @Column(nullable = false,length = 100)
    private LocalDate date;

    @Column(nullable = false,length = 50)
    private LocalTime time;

    @Column(nullable = false,length = 50)
    private String status;

    @Column(nullable = false,length = 50)
    private String isPaid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "patient_id")
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "therapist_id")
    private Therapist therapist;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "program_id")
    private TherapyProgram therapyProgram;




}
