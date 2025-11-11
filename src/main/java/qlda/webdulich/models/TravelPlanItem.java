package qlda.webdulich.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "travel_plan_items")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TravelPlanItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", nullable = false)
    private TravelPlan plan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id", nullable = false)
    private Place place;

    private LocalDate visitDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String note;
    private Integer sortOrder;
}
