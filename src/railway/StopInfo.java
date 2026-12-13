package railway;

import java.io.Serializable;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// StopInfo interface, contains the getter methods used by Main to be implemented by StopClass.
public interface StopInfo extends Comparable<StopInfo>, Serializable, Stop {
    /**
     * Retrieves the station of this Stop.
     *
     * @return the stop's station
     */
    StationInfo getStation();

    /**
     * Retrieves the arrival time of this Stop.
     *
     * @return the stop's Time
     */
    Time getTime();

    /**
     * Retrieve the number of the train that performs this stop
     *
     * @return the number of the train that performs this stop
     * */
    int getTrainNumber();
}
