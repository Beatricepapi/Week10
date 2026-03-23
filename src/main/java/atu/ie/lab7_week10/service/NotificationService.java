package atu.ie.lab7_week10.service;

import atu.ie.lab7_week10.client.ReservationClient;
import atu.ie.lab7_week10.model.NotificationRecord;
import atu.ie.lab7_week10.model.ReservationDTO;
import atu.ie.lab7_week10.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final ReservationClient reservationClient;
    private final NotificationRepository notificationRepository;

    // PART A
    public List<ReservationDTO> getReservations() {
        return reservationClient.getAllReservations();
    }

    // PART B
    public NotificationRecord createNotification(Long id) {

        ReservationDTO reservation = reservationClient.getReservationById(id);

        NotificationRecord record = new NotificationRecord();
        record.setReservationId(reservation.getId());
        record.setStudentEmail(reservation.getStudentEmail());
        record.setEquipmentTag(reservation.getEquipmentTag());
        record.setNotificationDate(LocalDate.now());
        record.setNotificationSent(true);

        return notificationRepository.save(record);
    }

    public List<NotificationRecord> getAllNotifications() {
        return notificationRepository.findAll();
    }
}