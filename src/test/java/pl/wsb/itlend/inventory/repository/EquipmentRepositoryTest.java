package pl.wsb.itlend.inventory.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.itlend.inventory.entity.Equipment;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EquipmentRepositoryTest {

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Test
    @DisplayName("P1 Jaki sprzęt znajduje się w lokalizacji o podanej nazwie? Od najwyższej ceny zakupu.")
    void questionOne() {

        List<Equipment> result =
                equipmentRepository.findByLocation_NameOrderByPurchasePriceDesc("Oddział Kraków");

        // Kraków - 2 urządzenia, razem 6150 zł
        assertEquals(2, result.size());

        // sortowanie malejąco po cenie zakupu
        assertTrue(
                result.get(0).getPurchasePrice()
                        .compareTo(result.get(1).getPurchasePrice()) >= 0
        );

        BigDecimal sum = result.stream()
                .map(Equipment::getPurchasePrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        assertEquals(0, new BigDecimal("6150.00").compareTo(sum));
    }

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