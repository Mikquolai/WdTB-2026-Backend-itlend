package pl.wsb.itlend.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import pl.wsb.itlend.inventory.entity.EquipmentCategory;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO żądania: dane nowego egzemplarza sprzętu od klienta (POST /api/equipment).
 * Bez id (nadaje je baza) i bez statusu (nowy sprzęt jest zawsze AVAILABLE).
 */
public class NewEquipmentRequestDTO {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 40)
    private String serialNumber;

    @NotNull
    private EquipmentCategory category;

    @NotNull
    @PastOrPresent
    private LocalDate purchaseDate;

    @NotNull
    @Positive
    private BigDecimal purchasePrice;

    @NotNull
    private Long locationId;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public EquipmentCategory getCategory() { return category; }
    public void setCategory(EquipmentCategory category) { this.category = category; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }

    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(BigDecimal purchasePrice) { this.purchasePrice = purchasePrice; }

    public Long getLocationId() { return locationId; }
    public void setLocationId(Long locationId) { this.locationId = locationId; }
}
