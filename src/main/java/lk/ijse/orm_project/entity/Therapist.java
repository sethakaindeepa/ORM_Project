package lk.ijse.orm_project.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"therapyPrograms","therapySessions"})
@Builder
@Entity
@Table(name = "therapists")

public class Therapist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="therapist_id")
    private Long therapistId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String specialization;

    @Column(nullable = false,length = 200)
    private String email;

    @Column(nullable = false,unique = true,length = 10)
    private String phone;

    @Column(nullable = false,length = 200)
    private String availability;

    @ManyToMany(mappedBy = "therapists",

            fetch = FetchType.LAZY)
    private List<TherapyProgram> therapyPrograms = new ArrayList<>();

    @OneToMany(mappedBy = "therapist",
             cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    private List<TherapySession> therapySessions = new ArrayList<>();
}
