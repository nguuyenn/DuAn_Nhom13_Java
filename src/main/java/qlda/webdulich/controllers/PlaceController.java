package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.User;
import qlda.webdulich.services.FavoriteService;
import qlda.webdulich.services.PlaceService;
import qlda.webdulich.services.UserService;

import java.security.Principal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("/places")
public class PlaceController {

    private final PlaceService placeService;
    private final FavoriteService favoriteService;
    private final UserService userService;

    // Trang danh sách địa điểm
    @GetMapping
    public String listPlaces(@RequestParam(required = false) String keyword,
                             Model model,
                             Principal principal) {

        List<Place> places = (keyword == null || keyword.isEmpty())
                ? placeService.getPublishedPlaces()
                : placeService.searchPlaces(keyword);

        model.addAttribute("places", places);
        model.addAttribute("keyword", keyword);

        // Lấy danh sách favoriteIds nếu user đã login
        if (principal != null) {
            User currentUser = userService.findByEmail(principal.getName());
            Set<Long> favoriteIds = favoriteService.getFavoritesByUser(currentUser)
                    .stream()
                    .map(fav -> fav.getPlace().getPlaceId())
                    .collect(Collectors.toSet());
            model.addAttribute("favoriteIds", favoriteIds);
        } else {
            model.addAttribute("favoriteIds", Set.of()); // user chưa login
        }

        return "places"; // -> templates/places.html
    }

    // Trang chi tiết địa điểm
    @GetMapping("/{id}")
    public String viewPlace(@PathVariable Long id, Model model, Principal principal) {
        Place place = placeService.getPlaceById(id);
        if (place == null || !place.isPublished()) {
            return "redirect:/places"; // Nếu không tồn tại hoặc chưa public
        }
        model.addAttribute("place", place);

        // Truyền favoriteIds cho nút yêu thích trên detail page
        if (principal != null) {
            User currentUser = userService.findByEmail(principal.getName());
            Set<Long> favoriteIds = favoriteService.getFavoritesByUser(currentUser)
                    .stream()
                    .map(fav -> fav.getPlace().getPlaceId())
                    .collect(Collectors.toSet());
            model.addAttribute("favoriteIds", favoriteIds);
        } else {
            model.addAttribute("favoriteIds", Set.of());
        }

        return "place-detail"; // -> templates/place-detail.html
    }
}
