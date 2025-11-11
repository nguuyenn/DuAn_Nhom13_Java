package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import qlda.webdulich.models.Place;
import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {
    List<Place> findByIsPublishedTrue();
    List<Place> findByPlaceNameContainingIgnoreCase(String keyword);
}
