package pl.wsb.itlend.inventory.dto;

import pl.wsb.itlend.inventory.entity.Equipment;
import pl.wsb.itlend.inventory.entity.EquipmentCategory;
import pl.wsb.itlend.inventory.entity.EquipmentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO odpowiedzi: egzemplarz sprzętu tak, jak widzi go klient API.
 * Zamiast całej encji Location zwracamy tylko jej id i nazwę.
 */
public class EquipmentResponseDTO {

    private final Long id;
    private final String name;
    private final String serialNumber;
    private final EquipmentCategory category;
    private final EquipmentStatus status;
    private final LocalDate purchaseDate;
    private final BigDecimal purchasePrice;
    private final Long locationId;
    private final String locationName;

    public EquipmentResponseDTO(Long id, String name, String serialNumber, EquipmentCategory category,
                                EquipmentStatus status, LocalDate purchaseDate, BigDecimal purchasePrice,
                                Long locationId, String locationName) {
        this.id = id;
        this.name = name;
        this.serialNumber = serialNumber;
        this.category = category;
        this.status = status;
        this.purchaseDate = purchaseDate;
        this.purchasePrice = purchasePrice;
        this.locationId = locationId;
        this.locationName = locationName;
    }

    /** Mapowanie encja → DTO w jednym miejscu; wołane w serwisie. */
    public static EquipmentResponseDTO from(Equipment e) {
        return new EquipmentResponseDTO(e.getId(), e.getName(), e.getSerialNumber(), e.getCategory(),
                e.getStatus(), e.getPurchaseDate(), e.getPurchasePrice(),
                e.getLocation().getId(), e.getLocation().getName());
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSerialNumber() { return serialNumber; }
    public EquipmentCategory getCategory() { return category; }
    public EquipmentStatus getStatus() { return status; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public Long getLocationId() { return locationId; }
    public String getLocationName() { return locationName; }
}
