package com.evseminar.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ElectricVehicle")
public class ElectricVehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vehicleId;

    @Column(nullable = false, unique = true, length = 50)
    private String modelNumber;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(length = 255)
    private String pictureUrl;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String featureFunctions;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private LocalDateTime seminarDate;

    @Column(nullable = false)
    private Integer maxSeats;

    @Column(nullable = false)
    private Integer currentSeats = 0;

    // Getters and Setters
    public Integer getVehicleId() { return vehicleId; }
    public void setVehicleId(Integer vehicleId) { this.vehicleId = vehicleId; }

    public String getModelNumber() { return modelNumber; }
    public void setModelNumber(String modelNumber) { this.modelNumber = modelNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPictureUrl() { return pictureUrl; }
    public void setPictureUrl(String pictureUrl) { this.pictureUrl = pictureUrl; }

    public String getFeatureFunctions() { return featureFunctions; }
    public void setFeatureFunctions(String featureFunctions) { this.featureFunctions = featureFunctions; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public LocalDateTime getSeminarDate() { return seminarDate; }
    public void setSeminarDate(LocalDateTime seminarDate) { this.seminarDate = seminarDate; }

    public Integer getMaxSeats() { return maxSeats; }
    public void setMaxSeats(Integer maxSeats) { this.maxSeats = maxSeats; }

    public Integer getCurrentSeats() { return currentSeats; }
    public void setCurrentSeats(Integer currentSeats) { this.currentSeats = currentSeats; }
}
