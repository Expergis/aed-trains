package railway;

import dataStructures.Entry;
import dataStructures.Iterator;
import dataStructures.List;
import railway.exceptions.LineAlreadyExistsException;
import railway.exceptions.LineNotFoundException;
import railway.exceptions.RouteImpossibleException;
import railway.exceptions.StationNotFoundException;

import java.io.Serializable;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

// RailwayNetwork interface, includes description of general methods to be implemented by RailwayNetworkClass.
public interface RailwayNetwork extends Serializable {
    /**
     * Adds a new line to the railway network.
     *
     * @param lineName The name of the line to add.
     * @param stations A list of stations that the line will service.
     * @throws LineAlreadyExistsException If the line with the specified name exists.
     */
    void addLine(String lineName, List<String> stations) throws LineAlreadyExistsException;

    /**
     * Removes a line from the railway network by its name and check if any of that line's stations should be eliminated.
     *
     * @param lineName The name of the line to remove.
     * @throws LineNotFoundException If no line with the specified name exists.
     */
    void removeLine(String lineName) throws LineNotFoundException;

    /**
     * Retrieves an iterator over the stations of a specified line.
     *
     * @param lineName The name of the line whose stations are requested.
     * @return An iterator over the stations in the line.
     */
    Iterator<StationInfo> lineStations(String lineName) throws LineNotFoundException;

    /**
     * Adds a train with a specific train number on a specified line.
     *
     * @param lineName   The name of the line to which the train will be added.
     * @param trainNumber The number of the train to be added.
     * @param stops      A list with the details the of stops the train will make.
     */
    void addLineTrain(String lineName, int trainNumber, List<Entry<String,Time>> stops) throws LineNotFoundException;

    /**
     * Removes a train of a specified line which departs from a specified stop.
     *
     * @param lineName The name of the line from which to remove the train.
     * @param departStation The name of the departure station of the train to be removed.
     * @param time The departure time of the train to be removed.
     */
    void removeLineTrain(String lineName, String departStation, Time time) throws LineNotFoundException;

    /**
     * Retrieves the trains for a specific line and departure station.
     *
     * @param lineName         The name of the line for which trains are requested.
     * @param departureStation The terminal station from which the trains depart.
     * @return An iterator over the trains for the specified line and departure station.
     */
    Iterator<Entry<Time, TrainInfo>> getLineTrains(String lineName, String departureStation) throws LineNotFoundException;

    /**
     * Finds the best train on a specified line and for a specific trajectory.
     *
     * @param lineName            The name of the line for which to find the best train.
     * @param departureStation    The station from which the train will depart.
     * @param destinationStation  The station where the train will arrive.
     * @param expectedArrivalTime The expected arrival time at the destination station.
     * @return The best train that matches the criteria.
     * @throws RouteImpossibleException if no best train is found.
     */
    TrainInfo getBestLineTrain(String lineName, String departureStation,
                           String destinationStation, String expectedArrivalTime) throws LineNotFoundException, RouteImpossibleException;
    /**
     * Retrieves the name of all the lines that pass through a given station,
     * in lexicographical order.
     * @param stationName The name of station from which to retrieve the lines
     * @return An iterator over the names of the lines that pass through the station, in lexicographical order
     * @throws StationNotFoundException If there is no station with given name
     */
    Iterator<Entry<String,String>> getStationLines(String stationName) throws StationNotFoundException;

    /**
     * Retrieves all the trains stops that pass through a given station,
     * ordered by arrival at station time (from earliest to latest).
     * and in case of ties, by train number
     *
     * @param stationName The name of station from which to retrieve the trains.
     * @return An iterator over the trains that pass through the station, ordered by departure time (from earliest to latest).
     * @throws StationNotFoundException If there is no station with given name
     */
    Iterator<Entry<StopInfo, StopInfo>> getStationTrains(String stationName) throws StationNotFoundException;
}
