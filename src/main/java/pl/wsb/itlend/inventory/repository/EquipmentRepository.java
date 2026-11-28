package pl.wsb.itlend.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.itlend.inventory.entity.Equipment;

import java.util.List;

/**
 * Repozytorium sprzętu (tabela equipment).
 */
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    // P1: sprzęt w lokalizacji o podanej nazwie, od najwyższej ceny zakupu
    List<Equipment> findByLocation_NameOrderByPurchasePriceDesc(String name);
}
