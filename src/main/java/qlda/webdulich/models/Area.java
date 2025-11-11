package qlda.webdulich.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name="areas")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Area {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long areaId;

    @Column(nullable = false)
    private String areaName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_area_id")
    private Area parentArea;

    @OneToMany(mappedBy = "parentArea", fetch = FetchType.LAZY)
    private List<Area> children;
}
