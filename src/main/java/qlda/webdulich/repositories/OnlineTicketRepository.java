package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import qlda.webdulich.models.OnlineTicket;
import qlda.webdulich.models.User;
import java.util.List;

public interface OnlineTicketRepository extends JpaRepository<OnlineTicket, Long> {
    List<OnlineTicket> findByUser(User user);
}
