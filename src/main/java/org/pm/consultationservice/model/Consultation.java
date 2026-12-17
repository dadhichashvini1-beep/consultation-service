package org.pm.consultationservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "consultation")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "consultation-code")
    private String consultationCode;

    @Column(name = "patient-id")
    private Long patientId;

    @Column(name = "doctor-id")
    private Long doctorId;

    @Column(name = "appointment-id")
    private Long appointmentId;

    private String symptoms;

    private String diagnosis;

    private String prescription;

    private String notes;

    @Column(name = "consultation-date")
    private LocalDateTime consultationDate;

}
