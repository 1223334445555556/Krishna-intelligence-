package com.krishi.intelligence.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "farm_records")
public class FarmRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 100)
    private String farmerName;

    @NotBlank @Size(max = 100)
    private String village;

    @NotBlank @Size(max = 80)
    private String crop;

    @DecimalMin("0.01")
    private BigDecimal landAcres;

    @DecimalMin("0.0")
    private BigDecimal estimatedCost = BigDecimal.ZERO;

    @DecimalMin("0.0")
    private BigDecimal estimatedRevenue = BigDecimal.ZERO;

    private LocalDate sowingDate;
    @Column(length = 500)
    private String notes;

    public Long getId() { return id; }
    public String getFarmerName() { return farmerName; }
    public void setFarmerName(String farmerName) { this.farmerName = farmerName; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getCrop() { return crop; }
    public void setCrop(String crop) { this.crop = crop; }
    public BigDecimal getLandAcres() { return landAcres; }
    public void setLandAcres(BigDecimal landAcres) { this.landAcres = landAcres; }
    public BigDecimal getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; }
    public BigDecimal getEstimatedRevenue() { return estimatedRevenue; }
    public void setEstimatedRevenue(BigDecimal estimatedRevenue) { this.estimatedRevenue = estimatedRevenue; }
    public LocalDate getSowingDate() { return sowingDate; }
    public void setSowingDate(LocalDate sowingDate) { this.sowingDate = sowingDate; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
