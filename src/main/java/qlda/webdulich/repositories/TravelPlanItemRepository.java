package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import qlda.webdulich.models.TravelPlanItem;
import qlda.webdulich.models.TravelPlan;

import java.util.List;

public interface TravelPlanItemRepository extends JpaRepository<TravelPlanItem, Long> {

    // Lấy danh sách item theo lịch, sắp xếp theo ngày và sortOrder
    List<TravelPlanItem> findByPlanOrderByVisitDateAscSortOrderAsc(TravelPlan plan);
}
