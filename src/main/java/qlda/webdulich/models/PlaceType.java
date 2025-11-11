package qlda.webdulich.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="place_type")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PlaceType {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long typeId;

    @Column(nullable = false)
    private String typeName;

    @Column(columnDefinition = "TEXT")
    private String description;
}

