package atu.ie.lab7_week10.repository;

import atu.ie.lab7_week10.model.NotificationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<NotificationRecord, Long> {
}