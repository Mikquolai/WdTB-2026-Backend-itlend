package pl.wsb.itlend.inventory.application;

/** Własny wyjątek rzucany w serwisie; ApiErrors zamienia go na odpowiedź ProblemDetail. */
public class DuplicateSerialNumberException extends RuntimeException {

    public DuplicateSerialNumberException(String serialNumber) {
        super("Sprzęt o numerze seryjnym " + serialNumber + " już istnieje");
    }
}
