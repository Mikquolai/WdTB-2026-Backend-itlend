package pl.wsb.itlend.inventory.application;

/** Własny wyjątek rzucany w serwisie; ApiErrors zamienia go na odpowiedź ProblemDetail. */
public class EquipmentNotFoundException extends RuntimeException {

    public EquipmentNotFoundException(Long id) {
        super("Nie ma sprzętu o id " + id);
    }
}
