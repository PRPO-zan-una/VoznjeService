package si.prodriver.services;

/**
 * Izjema, ki se sproži, kadar iskana vožnja ne obstaja
 * oziroma ne pripada podanemu uporabniku in avtomobilu.
 */
public class VoznjaNeObstajaException extends RuntimeException {

    public VoznjaNeObstajaException(String sporocilo) {
        super(sporocilo);
    }
}
