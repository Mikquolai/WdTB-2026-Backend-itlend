package pl.wsb.itlend.inventory.application;

/** Własny wyjątek rzucany w serwisie; ApiErrors zamienia go na odpowiedź ProblemDetail. */
public class EquipmentLoanedException extends RuntimeException {

    public EquipmentLoanedException(Long id) {
        super("Sprzęt o id " + id + " jest wypożyczony, nie można go usunąć");
    }
}
