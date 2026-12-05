package pl.wsb.itlend.inventory.repository;

import java.math.BigDecimal;

public interface LocationEquipmentSummary {

    String getLocationName();

    Long getEquipmentCount();

    BigDecimal getTotalPurchasePrice();
}