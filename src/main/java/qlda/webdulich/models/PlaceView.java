package qlda.webdulich.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "place_views", indexes = {
        @Index(columnList = "place_id", name = "idx_views_place"),
        @Index(columnList = "viewedAt", name = "idx_views_time")
})
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PlaceView {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long viewId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id", nullable = false)
    private Place place;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user; // nullable for guest

    private LocalDateTime viewedAt;
    private String clientIp;
    private String userAgent;

    @PrePersist
    public void prePersist() {
        this.viewedAt = LocalDateTime.now();
    }
}
