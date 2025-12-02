package ir.intellij.busticketapp.controller;

import ir.intellij.busticketapp.dto.CancelTicketDto;
import ir.intellij.busticketapp.dto.SoldTicketRespDto;
import ir.intellij.busticketapp.dto.TotalInfoTicket;
import ir.intellij.busticketapp.model.AppUser;
import ir.intellij.busticketapp.model.SoldTicket;
import ir.intellij.busticketapp.service.AppUserService;
import ir.intellij.busticketapp.service.SoldTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/purchased-tickets")
@RequiredArgsConstructor
public class SoldTicketController {
    private final SoldTicketService soldTicketService;
    private final AppUserService appUserService;

    @GetMapping
    public String soldTickets(Model model, @AuthenticationPrincipal User user) {
        AppUser appUser = appUserService.findByUsername(user.getUsername());

        List<SoldTicket> soldTickets = soldTicketService.findByAppUserId(appUser.getId());

        List<SoldTicketRespDto> soldTicketRespDtos = soldTicketService.soldTicketToRespDtoList(soldTickets);

        model.addAttribute("soldTickets", soldTicketRespDtos);

        return "purchased-tickets";
    }

    @GetMapping("/view/{ticketId}")
    public String viewTicket(@PathVariable String ticketId, Model model) {
        SoldTicket soldTicket = soldTicketService.findByTicketId(ticketId);

        TotalInfoTicket totalInfoTicket = soldTicketService.soldTicketToTotalInfoTicket(soldTicket);

        model.addAttribute("totalInfoTicket", totalInfoTicket);

        return "view-ticket";
    }

    @GetMapping("/cancel/{ticketId}")
    public String cancelTicket(@PathVariable String ticketId, Model model) {

        SoldTicket soldTicket = soldTicketService.findByTicketId(ticketId);

        CancelTicketDto cancelTicketDto = soldTicketService.soldTicketToCancelTicketDto(soldTicket);

        soldTicketService.deleteSoldTicket(soldTicket);

        model.addAttribute("cancelTicketDto", cancelTicketDto);

        return "cancel-ticket";
    }
}
