package pl.wsb.itlend.inventory.application;

/** Własny wyjątek rzucany w serwisie; ApiErrors zamienia go na odpowiedź ProblemDetail. */
public class LocationNotFoundException extends RuntimeException {

    public LocationNotFoundException(Long id) {
        super("Nie ma oddziału o id " + id);
    }
}
