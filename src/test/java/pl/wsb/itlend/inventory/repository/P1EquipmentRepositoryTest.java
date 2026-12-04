package pl.wsb.itlend.inventory.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.itlend.inventory.entity.Equipment;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1EquipmentRepositoryTest {

    @Autowired
    private EquipmentRepository equipment;

    @Test
    @DisplayName("P1 Jaki sprzęt znajduje się w lokalizacji o podanej nazwie? Od najwyższej ceny zakupu.")
    void p1EquipmentInLocation() {
        List<Equipment> found = equipment.findByLocation_NameOrderByPurchasePriceDesc("Oddział Kraków");

        // w data.sql Kraków ma: Lenovo ThinkPad T14 (4800.00) i Monitor LG 27UP650 (1350.00)
        assertThat(found)
                .extracting(Equipment::getSerialNumber)
                .containsExactly("LN-2025-0031", "LG-2024-0102");
    }
}
