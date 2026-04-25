package com.evseminar.service;

import com.evseminar.model.Customer;
import com.evseminar.model.ElectricVehicle;
import com.evseminar.model.SeminarRegistration;
import com.evseminar.repository.ElectricVehicleRepository;
import com.evseminar.repository.SeminarRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SeminarService {

    @Autowired
    private SeminarRegistrationRepository registrationRepository;

    @Autowired
    private ElectricVehicleRepository vehicleRepository;

    @Autowired
    private EmailService emailService;

    // Get all upcoming seminars
    public List<ElectricVehicle> getUpcomingSeminars() {
        return vehicleRepository.findBySeminarDateAfter(LocalDateTime.now());
    }
    // Get all upcoming seminars
    public List<ElectricVehicle> getUpcomingSeminarsBy3days() {
        return vehicleRepository.findBySeminarDateAfter(LocalDateTime.now().plusDays(3));
    }




    // Get all EVs
    public List<ElectricVehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Register for a seminar
    public synchronized SeminarRegistration registerForSeminar(Customer customer, Integer vehicleId, Integer seats) {
            ElectricVehicle vehicle = vehicleRepository.findById(vehicleId)
                    .orElseThrow(() -> new RuntimeException("Vehicle not found."));

            // Check seat capacity using currentSeats from database
            String status;

            if (vehicle.getCurrentSeats() + seats <= vehicle.getMaxSeats()) {
                status = "Success";
                // Increment currentSeats for successful registration
                vehicle.setCurrentSeats(vehicle.getCurrentSeats() + seats);
                vehicleRepository.save(vehicle);
            } else {
                status = "Wait";
            }

            // Send email notification
            emailService.sendRegistrationEmail(customer.getEmail(), customer.getFirstName(),
                    vehicle.getModelNumber(), status);

            SeminarRegistration registration = new SeminarRegistration();
            registration.setCustomer(customer);
            registration.setVehicle(vehicle);
            registration.setSeatsReserved(seats);
            registration.setStatus(status);
            SeminarRegistration saved = registrationRepository.save(registration);

            return saved;
    }

    // Cancel a registration
    public synchronized void cancelRegistration(Integer registrationId) {

        SeminarRegistration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found."));

        // Send cancellation email
        emailService.sendCancellationEmail(
                registration.getCustomer().getEmail(),
                registration.getCustomer().getFirstName(),
                registration.getVehicle().getModelNumber());

        String previousStatus = registration.getStatus();
        registration.setStatus("Cancel");
        registrationRepository.save(registration);

        // If the cancelled registration was 'Success', promote the next 'Wait' customer
        if ("Success".equals(previousStatus)) {
            boolean promoted = promoteWaitlist(registration);
        }
    }

    // Promote the next customer from the waitlist
    // Returns true if someone was promoted, false otherwise
    private boolean promoteWaitlist(SeminarRegistration registration) {
        List<SeminarRegistration> waitRegs = registrationRepository
                .findByVehicle_VehicleIdAndStatusOrderByRegistrationDateAsc(registration.getVehicle().getVehicleId(), "Wait");

        ElectricVehicle vehicle = registration.getVehicle();
        Integer totalAvalSeats = vehicle.getMaxSeats() - vehicle.getCurrentSeats() + registration.getSeatsReserved();
        for (SeminarRegistration waitReg : waitRegs) {
            if (waitReg.getSeatsReserved() <= totalAvalSeats) {
                waitReg.setStatus("Success");
                // Notify the promoted customer
                emailService.sendPromotionEmail(
                        waitReg.getCustomer().getEmail(),
                        waitReg.getCustomer().getFirstName(),
                        waitReg.getVehicle().getModelNumber());
                totalAvalSeats -= waitReg.getSeatsReserved();
                registrationRepository.save(waitReg);
            }
            if (totalAvalSeats == 0) {
                break;
            }
        }

        // Decrement currentSeats only if no one was promoted from waitlist
        vehicle.setCurrentSeats(vehicle.getMaxSeats() - totalAvalSeats);
        vehicleRepository.save(vehicle);
        return false;
    }

    // Get registration history for a customer (past 1 year)
    public List<SeminarRegistration> getRegistrationHistory(Integer customerId) {
        LocalDateTime oneYearAgo = LocalDateTime.now().minusYears(1);
        return registrationRepository
                .findByCustomer_CustomerIdAndRegistrationDateAfterOrderByRegistrationDateDesc(customerId, oneYearAgo);
    }
}
