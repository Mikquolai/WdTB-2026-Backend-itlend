package pl.wsb.itlend.inventory.repository;

import java.math.BigDecimal;

/**
 * Projekcja dla P3: jeden wiersz zestawienia (lokalizacja, liczba sztuk, suma cen zakupu).
 * Gettery odpowiadają aliasom po "as" w zapytaniu.
 */
public interface LocationEquipmentSummary {

    String getLocationName();

    Long getEquipmentCount();

    BigDecimal getTotalPurchasePrice();
}
