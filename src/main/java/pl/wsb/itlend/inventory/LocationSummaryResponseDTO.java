package pl.wsb.itlend.inventory.dto;

import pl.wsb.itlend.inventory.repository.LocationEquipmentSummary;

import java.math.BigDecimal;

/**
 * DTO odpowiedzi raportu P3: ile sprzętu i za ile ma każdy oddział.
 */
public class LocationSummaryResponseDTO {

    private final String locationName;
    private final Long equipmentCount;
    private final BigDecimal totalPurchasePrice;

    public LocationSummaryResponseDTO(String locationName, Long equipmentCount, BigDecimal totalPurchasePrice) {
        this.locationName = locationName;
        this.equipmentCount = equipmentCount;
        this.totalPurchasePrice = totalPurchasePrice;
    }

    /** Mapowanie projekcja z repozytorium → DTO; wołane w serwisie. */
    public static LocationSummaryResponseDTO from(LocationEquipmentSummary s) {
        return new LocationSummaryResponseDTO(s.getLocationName(), s.getEquipmentCount(), s.getTotalPurchasePrice());
    }

    public String getLocationName() { return locationName; }
    public Long getEquipmentCount() { return equipmentCount; }
    public BigDecimal getTotalPurchasePrice() { return totalPurchasePrice; }
}
