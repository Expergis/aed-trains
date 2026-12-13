package railway.exceptions;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */


public class LineNotFoundException extends RuntimeException {
    /**
     * Exception thrown when a requested line cannot be found in the system.
     */
    public LineNotFoundException() {
        super();
    }
}
