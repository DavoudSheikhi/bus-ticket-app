package ir.intellij.busticketapp.dto;

import java.time.LocalDate;

public record SoldTicketRespDto(LocalDate date, String ticketId) {
}
