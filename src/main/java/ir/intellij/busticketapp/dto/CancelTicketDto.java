package ir.intellij.busticketapp.dto;

import ir.intellij.busticketapp.model.Gender;

public record CancelTicketDto(String fullName,
                              Gender gender,
                              String ticketId) {
}
