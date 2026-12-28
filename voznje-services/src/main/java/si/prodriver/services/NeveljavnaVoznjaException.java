package si.prodriver.services;

/**
 * Izjema za nepravilne podatke o vožnji.
 */
public class NeveljavnaVoznjaException extends RuntimeException {

    public NeveljavnaVoznjaException(String sporocilo) {
        super(sporocilo);
    }
}
