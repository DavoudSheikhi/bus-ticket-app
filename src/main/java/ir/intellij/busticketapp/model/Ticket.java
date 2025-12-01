package ir.intellij.busticketapp.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
//    private String passengerName;
//    @Enumerated(EnumType.STRING)
//    private Gender gender;
    @Enumerated(EnumType.STRING)
    private City origin;
    @Enumerated(EnumType.STRING)
    private City destination;
    private LocalDate travelDate;
    private LocalTime departureTime;
    private String tripId;
//    private String ticketId;

//    @ManyToOne
//    private User user;

}
