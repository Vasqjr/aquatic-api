package com.aquatic_api.springboot.repository;

import com.aquatic_api.springboot.entity.Species;
import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeciesRepository extends JpaRepository<Species, Long> {
    Optional<Species> findByCommonName(String commonName);
    Optional<Species> findByScientificName(String scientificName);
}
