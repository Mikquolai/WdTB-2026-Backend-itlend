package pl.wsb.itlend.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.itlend.inventory.entity.Equipment;

import java.util.List;

/**
 * Repozytorium sprzętu (tabela equipment).
 */
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    // P1: sprzęt w lokalizacji o podanej nazwie, od najwyższej ceny zakupu
    List<Equipment> findByLocation_NameOrderByPurchasePriceDesc(String name);

    // P3: dla każdej lokalizacji liczba sztuk sprzętu i suma cen zakupu, od największej wartości
    @Query("""
            select l.name as locationName,
                   count(e) as equipmentCount,
                   sum(e.purchasePrice) as totalPurchasePrice
            from Equipment e join e.location l
            group by l.name
            order by sum(e.purchasePrice) desc
            """)
    List<LocationEquipmentSummary> findLocationEquipmentSummary();
}
