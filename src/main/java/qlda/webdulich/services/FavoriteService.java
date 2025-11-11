package qlda.webdulich.services;

import qlda.webdulich.models.Favorite;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.User;

import java.util.List;

public interface FavoriteService {
    List<Favorite> getFavoritesByUser(User user);
    boolean addFavorite(User user, Place place);
    boolean removeFavorite(User user, Place place);
    boolean isFavorite(User user, Place place);
}
