package railway.exceptions;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

public class StationNotFoundException extends RuntimeException {
    /**
     * Exception thrown when the requested station cannot be found in the system
     */
    public StationNotFoundException() {super();}
}
