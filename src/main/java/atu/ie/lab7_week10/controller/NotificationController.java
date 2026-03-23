package atu.ie.lab7_week10.controller;

import atu.ie.lab7_week10.model.NotificationRecord;
import atu.ie.lab7_week10.model.ReservationDTO;
import atu.ie.lab7_week10.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // PART A
    @GetMapping("/reservations")
    public List<ReservationDTO> getReservations() {
        return notificationService.getReservations();
    }

    // PART B
    @PostMapping("/create/{id}")
    public NotificationRecord createNotification(@PathVariable Long id) {
        return notificationService.createNotification(id);
    }

    @GetMapping
    public List<NotificationRecord> getAllNotifications() {
        return notificationService.getAllNotifications();
    }
}