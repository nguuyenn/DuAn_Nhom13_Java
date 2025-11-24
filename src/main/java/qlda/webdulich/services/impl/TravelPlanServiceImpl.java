package qlda.webdulich.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import qlda.webdulich.models.TravelPlan;
import qlda.webdulich.models.User;
import qlda.webdulich.repositories.TravelPlanRepository;
import qlda.webdulich.services.TravelPlanService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TravelPlanServiceImpl implements TravelPlanService {

    private final TravelPlanRepository travelPlanRepository;

    @Override
    public List<TravelPlan> getPlansForUser(User user) {
        return travelPlanRepository.findByUserOrderByCreatedAtDesc(user);
    }

    @Override
    public TravelPlan savePlan(TravelPlan plan) {
        return travelPlanRepository.save(plan);
    }

    @Override
    public Optional<TravelPlan> getPlanById(Long id) {
        return travelPlanRepository.findById(id);
    }

    @Override
    public void deletePlan(Long id) {
        travelPlanRepository.deleteById(id);
    }
}
