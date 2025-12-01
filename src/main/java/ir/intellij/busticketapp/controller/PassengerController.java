package ir.intellij.busticketapp.controller;

import ir.intellij.busticketapp.dto.PurchaseTicketRequest;
import ir.intellij.busticketapp.model.AppUser;
import ir.intellij.busticketapp.model.Gender;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.model.Ticket;
import ir.intellij.busticketapp.repository.TicketRepository;
import ir.intellij.busticketapp.service.AppUserService;
import ir.intellij.busticketapp.service.SoldTicketService;
import ir.intellij.busticketapp.service.TicketService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/passenger-details")
@RequiredArgsConstructor
public class PassengerController {
    private final TicketService ticketService;
    private final SoldTicketService soldTicketService;
    private final AppUserService appUserService;


    @PostMapping
    public String passengerDetails(@RequestParam String tripId, Model model) {
        model.addAttribute("tripId", tripId);
        return "passenger-details";
    }

    @PostMapping("/confirm")
    public String confirmPassengerDetails(@ModelAttribute PurchaseTicketRequest purchaseTicketRequest,
                                          @AuthenticationPrincipal User user,
                                          Model model) {
        AppUser appUser = appUserService.findByUsername(user.getUsername());

        Ticket ticketByTripId = ticketService.findTicketByTripId(purchaseTicketRequest);

        SoldTicket soldTicket = soldTicketService.ticketToSoldTicket(
                ticketByTripId,
                purchaseTicketRequest.fullName(),
                Gender.valueOf(purchaseTicketRequest.gender()),
                appUser
        );

        soldTicketService.save(soldTicket);


        model.addAttribute("ticketId", soldTicket.getTicketId());
        model.addAttribute("fullName", soldTicket.getPassengerName());
        model.addAttribute("gender", soldTicket.getGender());
        return "confirm-details";
    }
}
