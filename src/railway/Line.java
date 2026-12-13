package railway;

import dataStructures.Entry;
import dataStructures.Iterator;
import dataStructures.List;
import railway.exceptions.DepartureStationNotFoundException;
import railway.exceptions.InvalidTrainException;
import railway.exceptions.TrainNotFoundException;

import java.io.Serializable;

/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// Line interface, includes description of general methods to be implemented by LineClass.
interface Line extends Serializable{

    /**
     * Retrieves the name of this line
     * @return the name of this line*/
    String getName();

    /**
     * Retrieves all stations in this line.
     *
     * @return an iterator over the stations in this line.
     */
    Iterator<StationInfo> getStations();

    /**
     * Adds a new train for this line.
     *
     * @param trainNumber the train number
     * @param stops       the list of stops
     * @throws InvalidTrainException if the train is invalid
     * (the stops are valid and the first stop's station is a terminal station)
     */
    void addTrain(int trainNumber, List<StopInfo> stops) throws InvalidTrainException;

    /**
     * Removes the train that departs from given departureStop
     * (departs from stop's Station AND time)
     *
     * @param departureStop the first stop of the train to remove
     * @throws TrainNotFoundException if no train is found for the given stop
     */
    void removeTrain(StopInfo departureStop) throws TrainNotFoundException;
    /**
     * Retrieves trains that depart from departureStation (outTrains or inTrains)
     *
     * @param departureStation the station from which the trains depart
     * @return an iterator over the trains departing from departureStation
     * @throws DepartureStationNotFoundException if the departure station is not valid (not a terminal station)
     */
    Iterator<Entry<Time, TrainInfo>> getTrains(Station departureStation) throws DepartureStationNotFoundException;

    /**
     * Finds the best trains from a destinationStation to a destinationStation.
     *
     * @param departureStation    the station departed from
     * @param destinationStation  the station to arrive at
     * @param expectedArrivalTime the expected arrival time
     * @return the train that arrives at the destinationStation closest to the expectedArrivalTime
     * (has to arrive before or at the expected time) or null no best train found, so if the route is impossible
     * (no train passes at the destinationStation or arrives too late)
     */
    TrainInfo getBestTrain(Station departureStation, Station destinationStation,
                           Time expectedArrivalTime);
}
