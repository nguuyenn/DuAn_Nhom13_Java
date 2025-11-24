package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.models.Place;
import qlda.webdulich.repositories.PlaceRepository;
import qlda.webdulich.services.PlaceService;

import java.util.List;
import java.util.stream.Collectors;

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
        if (keyword == null || keyword.isEmpty()) {
            return getPublishedPlaces();
        }
        return placeRepository.findByPlaceNameContainingIgnoreCase(keyword)
                .stream()
                .filter(Place::isPublished)
                .collect(Collectors.toList());
    }

    @Override
    public List<Place> searchPlaces(String keyword, String type, String area) {
        List<Place> places = getPublishedPlaces();

        if (keyword != null && !keyword.isEmpty()) {
            String kwLower = keyword.toLowerCase();
            places = places.stream()
                    .filter(p -> p.getPlaceName().toLowerCase().contains(kwLower))
                    .collect(Collectors.toList());
        }

        if (type != null && !type.isEmpty()) {
            places = places.stream()
                    .filter(p -> p.getType() != null && type.equalsIgnoreCase(p.getType().getTypeName()))
                    .collect(Collectors.toList());
        }

        if (area != null && !area.isEmpty()) {
            places = places.stream()
                    .filter(p -> p.getArea() != null && area.equalsIgnoreCase(p.getArea().getAreaName()))
                    .collect(Collectors.toList());
        }

        return places;
    }

    @Override
    public Place getPlaceById(Long id) {
        return placeRepository.findById(id).orElse(null);
    }
}
