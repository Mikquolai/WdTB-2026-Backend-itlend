package pl.wsb.itlend.inventory.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.itlend.inventory.application.EquipmentService;
import pl.wsb.itlend.inventory.dto.EquipmentResponseDTO;
import pl.wsb.itlend.inventory.dto.LocationSummaryResponseDTO;
import pl.wsb.itlend.inventory.dto.NewEquipmentRequestDTO;

import java.net.URI;
import java.util.List;

/**
 * Kontroler sprzętu: przyjmuje żądanie HTTP, woła jedną metodę serwisu i oddaje DTO.
 * Nie podejmuje decyzji i nie używa repozytoriów.
 */
@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    private final EquipmentService service;

    public EquipmentController(EquipmentService service) {
        this.service = service;
    }

    // ---------- osoba 1 ----------

    // GET /api/equipment: lista
    @GetMapping
    public List<EquipmentResponseDTO> all() {
        return service.all();
    }

    // POST /api/equipment: dodanie, odpowiedź 201 z nagłówkiem Location
    @PostMapping
    public ResponseEntity<EquipmentResponseDTO> add(@Valid @RequestBody NewEquipmentRequestDTO request) {
        EquipmentResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // ---------- osoba 2 ----------

    // GET /api/equipment/7: jeden element
    @GetMapping("/{id}")
    public EquipmentResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/equipment/report/locations: raport P3 (GROUP BY)
    @GetMapping("/report/locations")
    public List<LocationSummaryResponseDTO> locationSummary() {
        return service.locationSummary();
    }

    // ---------- osoba 3 ----------

    // GET /api/equipment/search?location=Wrocław: sprzęt oddziału, od najdroższego
    @GetMapping("/search")
    public List<EquipmentResponseDTO> byLocation(@RequestParam String location) {
        return service.byLocation(location);
    }

    // DELETE /api/equipment/7: usunięcie, odpowiedź 204
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
