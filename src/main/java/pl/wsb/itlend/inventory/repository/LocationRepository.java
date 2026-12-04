package pl.wsb.itlend.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.itlend.inventory.entity.Location;

/**
 * Repozytorium oddziałów (tabela location). Bez własnych metod:
 * dziedziczy findAll, findById, save, delete z JpaRepository.
 */
public interface LocationRepository extends JpaRepository<Location, Long> {
}
