package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.OnlineTicket;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.User;
import qlda.webdulich.models.TicketStatus;
import qlda.webdulich.repositories.PlaceRepository;
import qlda.webdulich.services.BookingService;
import qlda.webdulich.services.UserService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;
    private final PlaceRepository placeRepository;

    // --- Danh sách vé ---
    @GetMapping
    public String listBookings(Model model) {
        User user = userService.getCurrentUser();
        List<OnlineTicket> tickets = bookingService.getTicketsForUser(user);
        model.addAttribute("tickets", tickets);
        return "bookings/index";
    }

    // --- Form đặt vé mới ---
    @GetMapping("/new")
    public String newBooking(Model model) {
        model.addAttribute("places", placeRepository.findAll());
        return "bookings/new";
    }

    // --- Lưu vé ---
    @PostMapping("/new")
    public String saveBooking(@RequestParam Long placeId,
                              @RequestParam String visitDate,
                              @RequestParam Integer quantity,
                              @RequestParam(required = false) String ticketType) {

        User user = userService.getCurrentUser();
        if (user == null) return "redirect:/login";

        Place place = placeRepository.findById(placeId).orElse(null);
        if (place == null) return "redirect:/bookings";

        LocalDate date;
        try {
            date = LocalDate.parse(visitDate);
        } catch (Exception e) {
            return "redirect:/bookings/new?error=date";
        }

        double unitPrice = 0.0;
        try {
            if (place.getTicketInfo() != null) {
                // Loại bỏ ký tự không phải số
                unitPrice = Double.parseDouble(place.getTicketInfo().replaceAll("[^0-9.]", ""));
            }
        } catch (Exception e) {
            unitPrice = 0.0;
        }

        OnlineTicket ticket = OnlineTicket.builder()
                .user(user)
                .place(place)
                .visitDate(date)
                .quantity(quantity)
                .ticketType(ticketType != null ? ticketType : "adult")
                .unitPrice(unitPrice)
                .status(TicketStatus.PENDING)
                .build();

        bookingService.saveTicket(ticket);
        return "redirect:/bookings";
    }

    // --- Xóa vé ---
    @PostMapping("/delete/{ticketId}")
    public String deleteBooking(@PathVariable Long ticketId) {
        bookingService.deleteTicket(ticketId);
        return "redirect:/bookings";
    }
}
