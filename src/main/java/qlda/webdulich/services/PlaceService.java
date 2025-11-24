package qlda.webdulich.services;

import qlda.webdulich.models.Place;

import java.util.List;


public interface PlaceService {
    List<Place> getPublishedPlaces();
    List<Place> searchPlaces(String keyword);
    List<Place> searchPlaces(String keyword, String type, String area); // mới
    Place getPlaceById(Long id);
}
