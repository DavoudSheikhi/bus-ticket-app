package ir.intellij.busticketapp.dto;

import ir.intellij.busticketapp.model.City;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@AllArgsConstructor

public class TicketDtoResp {

    @Enumerated(EnumType.STRING)
    private City origin;
    @Enumerated(EnumType.STRING)
    private City destination;
    private LocalDate travelDate;
    private LocalTime departureTime;
    private String tripId;
}
