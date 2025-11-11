package qlda.webdulich.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "online_tickets")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class OnlineTicket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id")
    private Place place;

    private String ticketType; // adult/student/combo
    private Integer quantity;
    private Double unitPrice;
    private LocalDate visitDate;

    @Enumerated(EnumType.STRING)
    private TicketStatus status = TicketStatus.PENDING;

    private LocalDateTime bookedAt;
    private String paymentRef;

    @PrePersist
    public void onCreate() { this.bookedAt = LocalDateTime.now(); }
}
