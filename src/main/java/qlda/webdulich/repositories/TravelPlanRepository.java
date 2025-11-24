package qlda.webdulich.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import qlda.webdulich.models.TravelPlan;
import qlda.webdulich.models.User;

import java.util.List;

public interface TravelPlanRepository extends JpaRepository<TravelPlan, Long> {

    // Lấy danh sách lịch trình của user, sắp xếp theo ngày tạo mới nhất
    List<TravelPlan> findByUserOrderByCreatedAtDesc(User user);
}
