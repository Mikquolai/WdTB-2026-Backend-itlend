package pl.wsb.itlend.inventory.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.itlend.inventory.dto.EquipmentResponseDTO;
import pl.wsb.itlend.inventory.dto.LocationSummaryResponseDTO;
import pl.wsb.itlend.inventory.dto.NewEquipmentRequestDTO;
import pl.wsb.itlend.inventory.entity.Equipment;
import pl.wsb.itlend.inventory.entity.EquipmentStatus;
import pl.wsb.itlend.inventory.entity.Location;
import pl.wsb.itlend.inventory.repository.EquipmentRepository;
import pl.wsb.itlend.inventory.repository.LocationRepository;

import java.util.List;

/**
 * Serwis sprzętu: tu są decyzje (reguły biznesowe) i mapowanie encja → DTO.
 * Nie wie nic o HTTP; do kontrolera oddaje tylko DTO.
 */
@Service
@Transactional(readOnly = true)
public class EquipmentService {

    private final EquipmentRepository equipment;
    private final LocationRepository locations;

    public EquipmentService(EquipmentRepository equipment, LocationRepository locations) {
        this.equipment = equipment;
        this.locations = locations;
    }

    // ---------- osoba 1: lista + dodawanie ----------

    public List<EquipmentResponseDTO> all() {
        return equipment.findAll().stream().map(EquipmentResponseDTO::from).toList();
    }

    @Transactional
    public EquipmentResponseDTO add(NewEquipmentRequestDTO request) {
        if (equipment.existsBySerialNumber(request.getSerialNumber())) {
            throw new DuplicateSerialNumberException(request.getSerialNumber());
        }
        Location location = locations.findById(request.getLocationId())
                .orElseThrow(() -> new LocationNotFoundException(request.getLocationId()));
        Equipment saved = equipment.save(new Equipment(request.getName(), request.getSerialNumber(),
                request.getCategory(), request.getPurchaseDate(), request.getPurchasePrice(),
                EquipmentStatus.AVAILABLE, location));
        return EquipmentResponseDTO.from(saved);
    }

    // ---------- osoba 2: jeden element + raport P3 ----------

    public EquipmentResponseDTO byId(Long id) {
        return EquipmentResponseDTO.from(find(id));
    }

    public List<LocationSummaryResponseDTO> locationSummary() {
        return equipment.findLocationEquipmentSummary().stream().map(LocationSummaryResponseDTO::from).toList();
    }

    // pomocnicza: encja do użytku wewnątrz serwisu
    private Equipment find(Long id) {
        return equipment.findById(id).orElseThrow(() -> new EquipmentNotFoundException(id));
    }

    // ---------- osoba 3: wyszukiwanie + usuwanie ----------

    public List<EquipmentResponseDTO> byLocation(String locationName) {
        return equipment.findByLocation_NameOrderByPurchasePriceDesc(locationName).stream()
                .map(EquipmentResponseDTO::from).toList();
    }

    @Transactional
    public void delete(Long id) {
        Equipment e = find(id);
        // reguła biznesowa: wypożyczonego sprzętu nie można usunąć
        if (e.getStatus() == EquipmentStatus.LOANED) {
            throw new EquipmentLoanedException(id);
        }
        equipment.delete(e);
        // flush od razu: naruszenie klucza obcego (sprzęt w historii wypożyczeń) wyjdzie tutaj, a nie przy commit
        equipment.flush();
    }
}
