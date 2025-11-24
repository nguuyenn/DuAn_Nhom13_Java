package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.models.OnlineTicket;
import qlda.webdulich.models.User;
import qlda.webdulich.repositories.BookingRepository;
import qlda.webdulich.services.BookingService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public List<OnlineTicket> getTicketsForUser(User user) {
        return bookingRepository.findByUserOrderByBookedAtDesc(user);
    }

    @Override
    public Optional<OnlineTicket> getTicketById(Long id) {
        return bookingRepository.findById(id);
    }

    @Override
    public OnlineTicket saveTicket(OnlineTicket ticket) {
        return bookingRepository.save(ticket);
    }

    @Override
    public void deleteTicket(Long id) {
        bookingRepository.deleteById(id);
    }
}
