
package pl.wsb.itlend.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pl.wsb.itlend.inventory.entity.Equipment;

import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    // LAB 03 - wyszukiwanie sprzętu przez relację z Location
    List<Equipment> findByLocation_Name(String name);

    // LAB 04 - P3: zestawienie sprzętu według lokalizacji
    @Query("""
        SELECT l.name AS locationName,
               COUNT(e) AS equipmentCount,
               SUM(e.purchasePrice) AS totalPurchasePrice
        FROM Equipment e
        JOIN e.location l
        GROUP BY l.name
        ORDER BY SUM(e.purchasePrice) DESC
    """)
    List<LocationEquipmentSummary> findLocationEquipmentSummary();
    List<Equipment> findByLocation_NameOrderByPurchasePriceDesc(String name);

    // LAB 05 - reguła przy dodawaniu: numer seryjny musi być unikalny
    boolean existsBySerialNumber(String serialNumber);
}
