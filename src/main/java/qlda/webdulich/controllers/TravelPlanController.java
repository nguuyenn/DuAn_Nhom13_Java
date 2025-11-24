package qlda.webdulich.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import qlda.webdulich.models.*;
import qlda.webdulich.repositories.PlaceRepository;
import qlda.webdulich.repositories.TravelPlanItemRepository;
import qlda.webdulich.services.TravelPlanService;
import qlda.webdulich.services.UserService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/trips")
@RequiredArgsConstructor
public class TravelPlanController {

    private final TravelPlanService travelPlanService;
    private final TravelPlanItemRepository itemRepository;
    private final PlaceRepository placeRepository;
    private final UserService userService;

    // --- DANH SÁCH LỊCH TRÌNH ---
    @GetMapping
    public String listPlans(Model model) {
        User user = userService.getCurrentUser();
        List<TravelPlan> plans = travelPlanService.getPlansForUser(user);
        model.addAttribute("plans", plans);
        return "trips/index";
    }

    // --- TẠO LỊCH MỚI ---
    @GetMapping("/new")
    public String newPlan(Model model) {
        model.addAttribute("plan", new TravelPlan());
        return "trips/new";
    }

    @PostMapping("/new")
    public String savePlan(@RequestParam String planName,
                           @RequestParam String startDate,
                           @RequestParam String endDate) {
        User user = userService.getCurrentUser();

        TravelPlan plan = TravelPlan.builder()
                .planName(planName)
                .startDate(LocalDate.parse(startDate))
                .endDate(LocalDate.parse(endDate))
                .user(user)
                .build();

        travelPlanService.savePlan(plan);
        return "redirect:/trips";
    }

    // --- XEM CHI TIẾT LỊCH ---
    @GetMapping("/{id}")
    public String viewPlan(@PathVariable Long id, Model model) {
        Optional<TravelPlan> planOpt = travelPlanService.getPlanById(id);
        if (planOpt.isEmpty()) return "redirect:/trips";

        TravelPlan plan = planOpt.get();
        model.addAttribute("plan", plan);
        model.addAttribute("items", itemRepository.findByPlanOrderByVisitDateAscSortOrderAsc(plan));
        model.addAttribute("places", placeRepository.findAll());
        return "trips/detail";
    }

    // --- THÊM ITEM VÀO LỊCH ---
    @PostMapping("/{planId}/add-item")
    public String addItem(@PathVariable Long planId,
                          @RequestParam Long placeId,
                          @RequestParam String visitDate,
                          @RequestParam String startTime,
                          @RequestParam String endTime,
                          @RequestParam(required = false) String note,
                          @RequestParam(required = false) Integer sortOrder) {

        Optional<TravelPlan> planOpt = travelPlanService.getPlanById(planId);
        Optional<Place> placeOpt = placeRepository.findById(placeId);
        if (planOpt.isEmpty() || placeOpt.isEmpty()) return "redirect:/trips";

        TravelPlanItem item = TravelPlanItem.builder()
                .plan(planOpt.get())
                .place(placeOpt.get())
                .visitDate(LocalDate.parse(visitDate))
                .startTime(LocalTime.parse(startTime))
                .endTime(LocalTime.parse(endTime))
                .note(note)
                .sortOrder(sortOrder == null ? 1 : sortOrder)
                .build();

        itemRepository.save(item);

        return "redirect:/trips/" + planId;
    }

    // --- XÓA ITEM ---
    @PostMapping("/item/delete/{itemId}")
    public String deleteItem(@PathVariable Long itemId) {
        Optional<TravelPlanItem> itemOpt = itemRepository.findById(itemId);
        if (itemOpt.isPresent()) {
            Long planId = itemOpt.get().getPlan().getPlanId();
            itemRepository.deleteById(itemId);
            return "redirect:/trips/" + planId;
        }
        return "redirect:/trips";
    }

    // --- XÓA LỊCH ---
    @PostMapping("/delete/{planId}")
    public String deletePlan(@PathVariable Long planId) {
        travelPlanService.deletePlan(planId);
        return "redirect:/trips";
    }
}
