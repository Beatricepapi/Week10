package atu.ie.lab7_week10.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long reservationId;
    private String studentEmail;
    private String equipmentTag;
    private LocalDate notificationDate;
    private boolean notificationSent;
}
