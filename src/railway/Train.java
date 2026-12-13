package railway;

import java.io.Serializable;

/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// Train interface, includes description of getter methods to be implemented by TrainClass.
public interface Train extends TrainInfo,Serializable {
    /**
     * Gets the arrival time for a specific station.
     *
     * @param station               the station to check for
     * @return the valid arrival time at the station, or null if not found
     */
    Time getStationTime(Station station);

    /**
     * Removes this train from all stations it passes through.
     *
     * @param lineName              the line this train belongs to
     */
    void removeFromStations(String lineName);
}
