package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.Place;
import qlda.webdulich.models.User;
import qlda.webdulich.services.PlaceService;
import qlda.webdulich.services.UserService;

import java.security.Principal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Controller
@RequiredArgsConstructor
public class HomeController {

    private final PlaceService placeService;
    private final UserService userService;

    @GetMapping({ "/","/index"})
    public String showHomePage(@RequestParam(value = "keyword", required = false) String keyword, Model model, Principal principal) {
        List<Place> places = placeService.searchPlaces(keyword);
        model.addAttribute("places", places);
        model.addAttribute("keyword", keyword);
        // Tạo Set<Long> favoriteIds để Thymeleaf check toggle favorite
        Set<Long> favoriteIds = new HashSet<>();
        if (principal != null) {
            User currentUser = userService.findByEmail(principal.getName());
            if (currentUser != null && currentUser.getFavorites() != null) {
                favoriteIds = currentUser.getFavorites()
                        .stream()
                        .map(fav -> fav.getPlace().getPlaceId())
                        .collect(Collectors.toSet());
            }
        }
        model.addAttribute("favoriteIds", favoriteIds);

        return "index"; // trỏ tới index.html (trong templates)
    }

//    @GetMapping("/places/{id}")
//    public String viewPlaceDetail(@PathVariable Long id, Model model) {
//        Place place = placeService.getPlaceById(id);
//        if (place == null) {
//            return "error/404";
//        }
//        model.addAttribute("place", place);
////        model.addAttribute("images", place.getImages());
//        model.addAttribute("places", placeService.getPublishedPlaces()); // Gợi ý
//        return "place-detail";
//    }
}
