package atu.ie.lab7_week10.model;

import lombok.Data;

@Data
public class ReservationDTO {
    private Long id;
    private String studentEmail;
    private String equipmentTag;
}