package lk.ijse.orm_project.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"therapyPrograms", "therapySessions"})
@Builder
@Entity
@Table(name = "patients")

public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="patient_id")
    private Long patientId;

    @Column(nullable = false, length = 200)
    private String fullName;

    @Column(nullable = false, length = 50)
    private String gender;

    @Column(nullable = false,unique = true)
    private LocalDate dob;

    @Column(nullable = false,length = 200)
    private String address;

    @Column(nullable = false,unique = true, length = 10)
    private String contact;



    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinTable(
            name = "patient_program",
            joinColumns = @JoinColumn(name = "patient_id"),
            inverseJoinColumns = @JoinColumn(name = "program_id")
    )
    private List<TherapyProgram> therapyPrograms = new ArrayList<>();


    @OneToMany(mappedBy = "patient",
               cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<TherapySession> therapySessions = new ArrayList<>();


    @OneToMany(mappedBy = "patient",
               cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<Payment> payments = new ArrayList<>();


}
