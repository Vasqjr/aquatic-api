package com.aquatic_api.springboot;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.hibernate.exception.ConstraintViolationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import com.aquatic_api.springboot.entity.Species;
import com.aquatic_api.springboot.entity.Temperament;
import com.aquatic_api.springboot.entity.WaterType;
import com.aquatic_api.springboot.repository.SpeciesRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class SpeciesRepositoryTest {
    @Autowired
    private SpeciesRepository speciesRepository;

    @Autowired
    private TestEntityManager entityManager;

    private Species testSpeciesTetra;
    private Species testSpeciesBetta;

    @BeforeEach
    void setUp() {
        testSpeciesTetra = new Species("Neon Tetra", "Paracheirodon innesi", WaterType.FRESHWATER,
                new BigDecimal("70.0"), new BigDecimal("81.0"),
                new BigDecimal("6.0"), new BigDecimal("7.0"),
                10, new BigDecimal("1.5"), Temperament.PEACEFUL, null);
        entityManager.persistAndFlush(testSpeciesTetra);
        entityManager.clear();
    }

    @Test
    void throwError_whenFreshwaterFishIsReefSafe(){
        testSpeciesBetta = new Species("Betta", "Betta splendens", WaterType.FRESHWATER,
                new BigDecimal("76.0"), new BigDecimal("82.0"),
                new BigDecimal("6.5"), new BigDecimal("7.5"),
                5, new BigDecimal("2.5"), Temperament.SEMI_AGGRESSIVE, true);

        assertThatThrownBy(() -> entityManager.persistAndFlush(testSpeciesBetta))
            .isInstanceOf(ConstraintViolationException.class)
            .satisfies(ex -> {
                ConstraintViolationException cve = (ConstraintViolationException) ex;
                assertThat(cve.getConstraintName()).isEqualTo("chk_species_reef_safe");
            });
    }
    
    @Test
    void givenSpecies_whenSaved_thenCanBeFoundById() {
        Species found = speciesRepository.findById(testSpeciesTetra.getId()).orElseThrow();

        assertThat(found).isNotSameAs(testSpeciesTetra);
        assertThat(found.getScientificName()).isEqualTo("Paracheirodon innesi");
        assertThat(found.getWaterType()).isEqualTo(WaterType.FRESHWATER);
        assertThat(found.getMinTempF()).isEqualByComparingTo("70.0");
        assertThat(found.getReefSafe()).isNull();
    }

    @Test
    void givenSpecies_whenSearchedByCommonName_thenIsReturned() {
        assertThat(speciesRepository.findByCommonName("Neon Tetra"))
                .extracting(Species::getScientificName)
                .contains("Paracheirodon innesi");
    }
}