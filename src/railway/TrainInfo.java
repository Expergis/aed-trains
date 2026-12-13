package railway;

import dataStructures.Iterator;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// TrainInfo interface, contains the getter methods used by Main to be implemented by TrainClass.
public interface TrainInfo {
    /**
     * Retrieves the train number associated with this train.
     *
     * @return the train number
     */
    int getNumber();

    /**
     * Provides an iterator over the stops in this train.
     *
     * @return an iterator of stops
     */
    Iterator<StopInfo> getTimeTable();
}
