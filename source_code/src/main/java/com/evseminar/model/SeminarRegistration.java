package com.evseminar.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "SeminarRegistration")
public class SeminarRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer registrationId;

    @ManyToOne
    @JoinColumn(name = "CustomerId", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "VehicleId", nullable = false)
    private ElectricVehicle vehicle;

    @Column(nullable = false)
    private Integer seatsReserved;

    @Column(nullable = false, length = 20)
    private String status = "Success";

    @Column(nullable = false)
    private LocalDateTime registrationDate = LocalDateTime.now();

    // Getters and Setters
    public Integer getRegistrationId() { return registrationId; }
    public void setRegistrationId(Integer registrationId) { this.registrationId = registrationId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public ElectricVehicle getVehicle() { return vehicle; }
    public void setVehicle(ElectricVehicle vehicle) { this.vehicle = vehicle; }

    public Integer getSeatsReserved() { return seatsReserved; }
    public void setSeatsReserved(Integer seatsReserved) { this.seatsReserved = seatsReserved; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
}
