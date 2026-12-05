package pl.wsb.itlend.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.itlend.inventory.entity.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
}