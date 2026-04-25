package com.evseminar.repository;

import com.evseminar.model.SeminarRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SeminarRegistrationRepository extends JpaRepository<SeminarRegistration, Integer> {

    // Find all registrations for a specific customer within the past year
    List<SeminarRegistration> findByCustomer_CustomerIdAndRegistrationDateAfterOrderByRegistrationDateDesc(
            Integer customerId, LocalDateTime dateFrom);

    // Calculate total 'Success' seats for a specific vehicle's seminar
    @Query("SELECT COALESCE(SUM(sr.seatsReserved), 0) FROM SeminarRegistration sr " +
           "WHERE sr.vehicle.vehicleId = :vehicleId AND sr.status = 'Success'")
    Integer getTotalSuccessSeats(@Param("vehicleId") Integer vehicleId);

    // Find the oldest 'Wait' registration for a specific vehicle
    List<SeminarRegistration> findByVehicle_VehicleIdAndStatusOrderByRegistrationDateAsc(
            Integer vehicleId, String status);
}
