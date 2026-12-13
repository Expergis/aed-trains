package railway;

/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// Stop interface, includes description of getter methods to be implemented by StopClass.
public interface Stop {
    /**
     * Retrieves the line name of this Stop.
     *
     * @return the name of the line the stop belongs to
     */
    String getLineName();
}
