package railway;
import dataStructures.Entry;
import dataStructures.Iterator;
import railway.exceptions.InvalidTrainException;

import java.io.Serializable;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// Station interface, includes getter method to be implemented by StationClass.
public interface Station extends StationInfo, Serializable {

    /**
     * checks if station belongs to any line (lineAmount >= 0)
     *
     * @return true if the station belongs to at least one line
     * false otherwise.
     */
    boolean belongsToLine();
    /**
     * Adds a new Line to this station
     */
    void addNewLine(String newLine);
    /**
     * Removes a line from this station
     */
    void removeLine(String line);

    /**
     * Retrieves the names of all the lines this station belongs to, ordered lexicographically.
     * @return An iterator over the names of the lines this station belongs to, in lexicographical order.
     */
    Iterator<Entry<String,String>> getLines();

    /**
     * Retrieves the train (stops) that pass through this station, ordered by departure time and train number.
     * *
     * @return An iterator over the trains that pass through this station, ordered by departure time and train number.
     */
    Iterator<Entry<StopInfo, StopInfo>> getTrains();

    /**
     * Adds a train of a specific line to this station.
     *
     * @param stop       - The stop where the train passes through this station.
     * @param lineName   - The name of the line the train belongs to.
     * @param departure  - The departure stop for the train.
     */
    void addTrain(StopInfo stop, String lineName, StopInfo departure);

    /**
     * Removes a train stop of a specific line from this station.
     *
     * @param stop      - The stop to be removed.
     * @param lineName  - The name of the line associated with the stop.
     */
    void removeTrain(StopInfo stop, String lineName);

    /**
     * Validates whether the train's departure and passage times are consistent
     * with the other trains that pass at this station, to ensure there are no overlaps.
     *
     * @param trainDepart    - The departure stop of the train.
     * @param stationPassage - The passage stop at this station.
     * @throws InvalidTrainException if the timing is invalid.
     */
    void isValidPassageTime(StopInfo trainDepart, StopInfo stationPassage) throws InvalidTrainException;
}
