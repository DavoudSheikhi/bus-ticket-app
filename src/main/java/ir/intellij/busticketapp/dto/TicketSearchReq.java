package ir.intellij.busticketapp.dto;

import jakarta.validation.constraints.NotBlank;

public record TicketSearchReq(@NotBlank String origin,
                              @NotBlank String destination,
                              @NotBlank String travelDate) {
}
