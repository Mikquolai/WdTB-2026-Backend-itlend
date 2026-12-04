package pl.wsb.itlend.inventory.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3EquipmentRepositoryTest {

    @Autowired
    private EquipmentRepository equipment;

    @Test
    @DisplayName("P3 Ile sztuk sprzętu i jaka łączna wartość zakupu przypada na każdą lokalizację? Od największej wartości.")
    void p3EquipmentSummaryByLocation() {
        List<LocationEquipmentSummary> result = equipment.findLocationEquipmentSummary();

        // w data.sql: Kraków 2 szt. (4800 + 1350), Wrocław 1 szt. (4200), Warszawa 1 szt. (2300); Gdańsk nie ma sprzętu
        assertThat(result)
                .extracting(LocationEquipmentSummary::getLocationName)
                .containsExactly("Oddział Kraków", "Oddział Wrocław", "Oddział Warszawa");

        assertThat(result.get(0).getEquipmentCount()).isEqualTo(2L);
        assertThat(result.get(0).getTotalPurchasePrice()).isEqualByComparingTo(new BigDecimal("6150.00"));
        assertThat(result.get(1).getTotalPurchasePrice()).isEqualByComparingTo(new BigDecimal("4200.00"));
        assertThat(result.get(2).getTotalPurchasePrice()).isEqualByComparingTo(new BigDecimal("2300.00"));
    }
}
