package com.evseminar.repository;

import com.evseminar.model.ElectricVehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ElectricVehicleRepository extends JpaRepository<ElectricVehicle, Integer> {
    List<ElectricVehicle> findBySeminarDateAfter(LocalDateTime date);
}
