package atu.ie.lab7_week10.client;

import atu.ie.lab7_week10.model.ReservationDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "reservation-service", url = "http://localhost:8080")
public interface ReservationClient {

    @GetMapping("/reservations")
    List<ReservationDTO> getAllReservations();

    @GetMapping("/reservations/{id}")
    ReservationDTO getReservationById(@PathVariable Long id);
}