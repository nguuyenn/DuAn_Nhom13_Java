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

@Controller
@RequiredArgsConstructor
@RequestMapping("/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final PlaceService placeService;
    private final UserService userService; // cần UserService để lấy User hiện tại

    // Xem danh sách favorite
    @GetMapping
    public String listFavorites(Model model, Principal principal) {
        User currentUser = getCurrentUser(principal);
        if (currentUser == null) {
            return "redirect:/login"; // nếu chưa login
        }

        List<Place> favoritePlaces = favoriteService.getFavoritesByUser(currentUser)
                .stream()
                .map(f -> f.getPlace())
                .toList();
        model.addAttribute("places", favoritePlaces);
        return "favorites";
    }

    // Thêm favorite
    @PostMapping("/add/{placeId}")
    public String addFavorite(@PathVariable Long placeId, Principal principal) {
        User currentUser = getCurrentUser(principal);
        if (currentUser == null) {
            return "redirect:/login";
        }

        Place place = placeService.getPlaceById(placeId);
        if (place != null) {
            favoriteService.addFavorite(currentUser, place);
        }
        return "redirect:/places/" + placeId;
    }

    // Xoá favorite
    @PostMapping("/remove/{placeId}")
    public String removeFavorite(@PathVariable Long placeId, Principal principal) {
        User currentUser = getCurrentUser(principal);
        if (currentUser == null) {
            return "redirect:/login";
        }

        Place place = placeService.getPlaceById(placeId);
        if (place != null) {
            favoriteService.removeFavorite(currentUser, place);
        }
        return "redirect:/favorites";
    }

    // ---- Hàm lấy User hiện tại từ Principal (Spring Security) ----
    private User getCurrentUser(Principal principal) {
        if (principal == null) return null; // chưa login
        return userService.findByEmail(principal.getName());
    }
}
