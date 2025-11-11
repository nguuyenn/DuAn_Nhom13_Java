package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.models.Favorite;
import qlda.webdulich.models.FavoriteId;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.User;
import qlda.webdulich.repositories.FavoriteRepository;
import qlda.webdulich.services.FavoriteService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;

    @Override
    public List<Favorite> getFavoritesByUser(User user) {
        return favoriteRepository.findByUser(user);
    }

    @Override
    public boolean addFavorite(User user, Place place) {
        FavoriteId id = new FavoriteId(user.getUserId(), place.getPlaceId());
        if (!favoriteRepository.existsById(id)) {
            Favorite fav = new Favorite();
            fav.setId(id);
            fav.setUser(user);
            fav.setPlace(place);
            favoriteRepository.save(fav);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeFavorite(User user, Place place) {
        FavoriteId id = new FavoriteId(user.getUserId(), place.getPlaceId());
        if (favoriteRepository.existsById(id)) {
            favoriteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean isFavorite(User user, Place place) {
        FavoriteId id = new FavoriteId(user.getUserId(), place.getPlaceId());
        return favoriteRepository.existsById(id);
    }
}
