package ir.intellij.busticketapp.dto;

import ir.intellij.busticketapp.model.City;
import ir.intellij.busticketapp.model.Gender;

import java.time.LocalDate;
import java.time.LocalTime;

public record TotalInfoTicket(String ticketId,
                              String passengerName,
                              Gender gender,
                              City origin,
                              City destination,
                              LocalDate travelDate,
                              LocalTime departureTime,
                              String tripId) {
}