package com.aquatic_api.springboot.entity;
import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name="species")
public class Species {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    private String commonName;
    private String scientificName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WaterType waterType;

    private BigDecimal minTempF;
    private BigDecimal maxTempF;

    private BigDecimal minPh;
    private BigDecimal maxPh;

    private Integer minTankGallons;
    
    private BigDecimal adultSizeIn;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Temperament temperament;

    private Boolean reefSafe;

    public Species() {

    }

    public Species(Long id, String commonName, String scientificName, WaterType waterType, BigDecimal minTempF, BigDecimal maxTempF, BigDecimal minPh, BigDecimal maxPh, Integer minTankGallons, BigDecimal adultSizeIn, Temperament temperament, Boolean reefSafe) {
        this.id = id;
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.waterType = waterType;
        this.minTempF = minTempF;
        this.maxTempF = maxTempF;
        this.minPh = minPh;
        this.maxPh = maxPh;
        this.minTankGallons = minTankGallons;
        this.adultSizeIn = adultSizeIn;
        this.temperament = temperament;
        this.reefSafe = reefSafe;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public WaterType getWaterType() {
        return waterType;
    }

    public void setWaterType(WaterType waterType) {
        this.waterType = waterType;
    }

    public BigDecimal getMinTempF() {
        return minTempF;
    }

    public void setMinTempF(BigDecimal minTempF) {
        this.minTempF = minTempF;
    }

    public BigDecimal getMaxTempF() {
        return maxTempF;
    }

    public void setMaxTempF(BigDecimal maxTempF) {
        this.maxTempF = maxTempF;
    }

    public BigDecimal getMinPh() {
        return minPh;
    }

    public void setMinPh(BigDecimal minPh) {
        this.minPh = minPh;
    }

    public BigDecimal getMaxPh() {
        return maxPh;
    }

    public void setMaxPh(BigDecimal maxPh) {
        this.maxPh = maxPh;
    }

    public Integer getMinTankGallons() {
        return minTankGallons;
    }

    public void setMinTankGallons(Integer minTankGallons) {
        this.minTankGallons = minTankGallons;
    }

    public BigDecimal getAdultSizeIn() {
        return adultSizeIn;
    }

    public void setAdultSizeIn(BigDecimal adultSizeIn) {
        this.adultSizeIn = adultSizeIn;
    }

    public Temperament getTemperament() {
        return temperament;
    }

    public void setTemperament(Temperament temperament) {
        this.temperament = temperament;
    }

    public Boolean getReefSafe() {
        return reefSafe;
    }

    public void setReefSafe(Boolean reefSafe) {
        this.reefSafe = reefSafe;
    }
}
