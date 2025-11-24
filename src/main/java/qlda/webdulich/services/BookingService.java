package qlda.webdulich.services;

import qlda.webdulich.models.OnlineTicket;
import qlda.webdulich.models.User;

import java.util.List;
import java.util.Optional;

public interface BookingService {

    List<OnlineTicket> getTicketsForUser(User user);

    Optional<OnlineTicket> getTicketById(Long id);

    OnlineTicket saveTicket(OnlineTicket ticket);

    void deleteTicket(Long id);
}
