package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import qlda.webdulich.models.OnlineTicket;
import qlda.webdulich.models.User;

import java.util.List;

public interface BookingRepository extends JpaRepository<OnlineTicket, Long> {
    List<OnlineTicket> findByUserOrderByBookedAtDesc(User user);
}
