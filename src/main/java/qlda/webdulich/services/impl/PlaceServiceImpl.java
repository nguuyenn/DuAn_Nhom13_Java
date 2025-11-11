package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.services.PlaceService;
import qlda.webdulich.models.Place;
import qlda.webdulich.repositories.PlaceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaceServiceImpl implements PlaceService {
    private final PlaceRepository placeRepository;

    @Override
    public List<Place> getPublishedPlaces() {
        return placeRepository.findByIsPublishedTrue();
    }

    @Override
    public List<Place> searchPlaces(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getPublishedPlaces();
        }
        return placeRepository.findByPlaceNameContainingIgnoreCase(keyword);
    }

    @Override
    public Place getPlaceById(Long id) {
        return placeRepository.findById(id).orElse(null);
    }

}
