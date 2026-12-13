package railway.exceptions;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */


public class RouteImpossibleException extends RuntimeException {
    /**
     * Exception thrown when it is impossible to find a viable route within a given line.
     */
    public RouteImpossibleException() {
        super();
    }
}
