package qlda.webdulich.services;

import qlda.webdulich.models.TravelPlan;
import qlda.webdulich.models.User;

import java.util.List;
import java.util.Optional;

public interface TravelPlanService {

    List<TravelPlan> getPlansForUser(User user);

    TravelPlan savePlan(TravelPlan plan);

    Optional<TravelPlan> getPlanById(Long id);

    void deletePlan(Long id);
}
