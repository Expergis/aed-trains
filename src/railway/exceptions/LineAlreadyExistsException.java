package railway.exceptions;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */


public class LineAlreadyExistsException extends RuntimeException {
    /**
     * Exception thrown when attempting to add a line with the same name as an already existing line in the system.
     */
    public LineAlreadyExistsException() {
        super();
    }
}
