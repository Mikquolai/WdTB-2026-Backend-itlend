
package pl.wsb.itlend.inventory.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.itlend.lending.repository.EquipmentRepository;
import pl.wsb.itlend.lending.repository.LocationEquipmentSummary;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EquipmentRepositoryTest {

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Test
    @DisplayName("P3 - zestawienie sprzętu według lokalizacji")
    void questionThree() {

        List<LocationEquipmentSummary> result =
                equipmentRepository.findLocationEquipmentSummary();

        assertEquals(3, result.size());

        // Kraków - 2 urządzenia, 6150 zł
        assertEquals("Oddział Kraków", result.get(0).getLocationName());
        assertEquals(2L, result.get(0).getEquipmentCount());
        assertEquals(
                0,
                new BigDecimal("6150.00").compareTo(
                        result.get(0).getTotalPurchasePrice()
                )
        );

        // Wrocław - 1 urządzenie, 4200 zł
        assertEquals("Oddział Wrocław", result.get(1).getLocationName());
        assertEquals(1L, result.get(1).getEquipmentCount());

        // Warszawa - 1 urządzenie, 2300 zł
        assertEquals("Oddział Warszawa", result.get(2).getLocationName());
        assertEquals(1L, result.get(2).getEquipmentCount());
    }
}
