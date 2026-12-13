package railway;

import java.io.Serializable;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// Time interface, includes description of getter methods to be implemented by TimeClass.
public interface Time extends Serializable, Comparable<Time>{
    /**
     * Retrieves the hour of this time.
     *
     * @return the Time's hour
     */
    int getHour();
    /**
     * Retrieves the minute of this time.
     *
     * @return the Time's minute
     */
    int getMin();
}
