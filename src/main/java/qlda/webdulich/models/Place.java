package qlda.webdulich.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "places", indexes = {
        @Index(columnList = "placeName", name = "idx_places_name"),
        @Index(columnList = "is_published", name = "idx_places_published")
})
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Place {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long placeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id", nullable = false)
    private PlaceType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_id")
    private Area area;

    @Column(nullable = false)
    private String placeName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String address;
    private String mainImageUrl;
    private String openHours;
    private String ticketInfo;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Column(name = "is_published")
    private boolean isPublished = false;

    @OneToMany(mappedBy = "place", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlaceImage> images;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
