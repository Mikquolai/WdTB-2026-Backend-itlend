package pl.wsb.itlend.lending.repository;

import java.math.BigDecimal;

public interface LocationEquipmentSummary {

    String getLocationName();

    Long getEquipmentCount();

    BigDecimal getTotalPurchasePrice();
}