package lk.ijse.orm_project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"patients","therapists"})
@Builder
@Entity
@Table(name = "therapy_programs")

public class TherapyProgram {


    @Id
    @Column(name="program_id")
    private String programId;

    @Column(nullable = false, length = 250)
    private String programName;

    @Column(nullable = false, length = 100)
    private String duration;

    @Column(nullable = false, length = 100)
    private double fee;

    @Column(length = 1000)
    private String description;

    @ManyToMany(mappedBy = "therapyPrograms",
               fetch = FetchType.LAZY)
    private List<Patient> patients = new ArrayList<>();


    @ManyToMany(fetch = FetchType.LAZY)

    @JoinTable(
            name = "therapist_program",
            joinColumns = @JoinColumn(name = "program_id"),
            inverseJoinColumns = @JoinColumn(name = "therapist_id")
    )
    private List<Therapist> therapists = new ArrayList<>();
}
