package ir.intellij.busticketapp.dto;

public record PurchaseTicketRequest(String tripId,
                                    String fullName,
                                    String gender) {
}
