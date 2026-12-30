package com.aquatic_api.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aquatic_api.springboot.entity.Species;

public interface SpeciesRepository extends JpaRepository<Species, Long> {
    List<Species> findByCommonName(String commonName);
    Optional<Species> findByScientificName(String scientificName);
}