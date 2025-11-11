package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import qlda.webdulich.models.Favorite;
import qlda.webdulich.models.FavoriteId;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, FavoriteId> {
    List<Favorite> findByUser(User user);
    Optional<Favorite> findByUserAndPlace(User user, Place place);
    void deleteByUserAndPlace(User user, Place place);
    boolean existsByUserAndPlace(User user, Place place);
}
