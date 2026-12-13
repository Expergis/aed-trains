package railway;

import dataStructures.*;
import railway.exceptions.DepartureStationNotFoundException;
import railway.exceptions.InvalidTrainException;
import railway.exceptions.RouteImpossibleException;
import railway.exceptions.TrainNotFoundException;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

//Railway line that manages a collection of stations and trains (that go in both directions).
class LineClass implements Line {
    /** String that stores the line's name*/
    private final String name;
    /** List to store the line's stations*/
    private final List<StationInfo> stations;
    /** Dictionary to store the trains going out from first station with their departure time as keys */
    private final Dictionary<Time, TrainInfo> outTrains;
    /** Dictionary to store the trains returning from last station with their departure time as keys */
    private final Dictionary<Time, TrainInfo> inTrains;

    /**
     * Constructor initializes the line with a name, list of stations, and two empty Dictionaries of trains.
     *
     * @param name     name of the line
     * @param stations A list of stations that the line will service.
     */
    public LineClass(String name, List<StationInfo> stations) {
        this.name = name;
        this.stations = stations;
        this.outTrains = new AVLTree<>();
        this.inTrains = new AVLTree<>();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Iterator<StationInfo> getStations() {
        return stations.iterator();
    }

    @Override
    public void addTrain(int trainNumber, List<StopInfo> stops) throws InvalidTrainException {
        StationInfo departStation = stops.getFirst().getStation();
        boolean forward = departStation.equals(stations.getFirst());
        verifyStops(stops, forward);

        Iterator<StopInfo> stopIt = stops.iterator();
        while (stopIt.hasNext()) {
            StopInfo stop = stopIt.next();
            Station station = (Station) stop.getStation();
            station.addTrain(stop,this.name, stops.getFirst());
        }

        Time departTime = stops.getFirst().getTime();
        Train newTrain = new TrainClass(trainNumber, stops);
        if (forward)
            outTrains.insert(departTime, newTrain);
        else
            inTrains.insert(departTime, newTrain);
    }

    @Override
    public void removeTrain(StopInfo departureStop) throws TrainNotFoundException {
        StationInfo departStation = departureStop.getStation();
        Time departingTime = departureStop.getTime();
        Train foundTrain = null;

        if (departStation.equals(stations.getFirst()))
            foundTrain = (Train) outTrains.remove(departingTime);
        else if (departStation.equals(stations.getLast()))
            foundTrain = (Train) inTrains.remove(departingTime);
        // no train found or not valid departing station
        if (foundTrain == null)
            throw new TrainNotFoundException();

        foundTrain.removeFromStations(this.name);
    }

    @Override
    public Iterator<Entry<Time, TrainInfo>> getTrains(Station departureStation)
            throws DepartureStationNotFoundException{
        if (departureStation.equals(stations.getFirst()))
            return outTrains.iterator();
        if (departureStation.equals(stations.getLast()))
            return inTrains.iterator();

        throw new DepartureStationNotFoundException();
    }

    @Override
    public TrainInfo getBestTrain(Station departureStation, Station destinationStation,
                                  Time expectedArrivalTime) {
        Iterator<Entry<Time, TrainInfo>> it = getTrainOrder(departureStation, destinationStation);
        TrainInfo bestTrain = null;
        Time bestTime = null;

        while(it.hasNext()) {
            Entry<Time, TrainInfo> entry = it.next();

            Time trainTime = entry.getKey();
            if (trainTime.compareTo(expectedArrivalTime) > 0) return bestTrain;

            Train train = (Train) entry.getValue();
            Time time = train.getStationTime(destinationStation);
            if (time != null) {
                if (time.compareTo(expectedArrivalTime) > 0) return bestTrain;
                if ((bestTime == null || time.compareTo(bestTime) > 0)) {
                    bestTrain = train;
                    bestTime = time;
                }
            }
        }

        return bestTrain;
    }

    /**
     * Returns an iterator over the trains based on the order of two stations.
     *
     * @param station1 the first station to check
     * @param station2 the second station to check
     * @return an iterator over outTrains if station1 appears before station2,
     *         or an iterator over inTrains if station2 appears before station1
     * @throws DepartureStationNotFoundException if station1 is not found in stations
     * @throws RouteImpossibleException if station2 is not found in stations
     */
    private Iterator<Entry<Time, TrainInfo>> getTrainOrder(Station station1, Station station2) throws
            DepartureStationNotFoundException, RouteImpossibleException{
        Iterator<StationInfo> it = getStations();
        boolean noStation1 = true; boolean noStation2 = true;
        Dictionary<Time, TrainInfo> trains = null;

        while (it.hasNext() && (noStation1 || noStation2)) {
            StationInfo station = it.next();
            if (station.equals(station1)) {
                noStation1 = false;
                if (noStation2)//station1 is first so it's going forward
                    trains = outTrains;
            }else if (station.equals(station2)) {
                noStation2 = false;
                if (noStation1)//station2 is first so it's going backwards
                    trains = inTrains;
            }
        }

        if (noStation1)//the departure station was not found in this line
            throw new DepartureStationNotFoundException();
        if (noStation2)//the destination station was not found in this line
            throw new RouteImpossibleException();

        return trains.iterator();
    }

    /**
     * Checks if the stops are valid and if so, returns the direction of the stops.
     *
     * @param stops   the list of stops
     * @param forward Direction of traversal; true for forward, false for backward.
     * @throws InvalidTrainException if the stop times are not strictly increasing,
     *                               the stations of the stops are not in order
     */
    private void verifyStops(List<StopInfo> stops, boolean forward) throws InvalidTrainException {
        TwoWayIterator<StationInfo> stationIt = (TwoWayIterator<StationInfo>) stations.iterator();
        if (!forward) stationIt.fullForward();//start at last station if going backwards
        Iterator<StopInfo> stopIt = stops.iterator();
        Time previousTime = stopIt.next().getTime();

        while (stopIt.hasNext()) {
            StopInfo stop = stopIt.next(); Time currentTime = stop.getTime();
            //checks if stop's station is not found in expected sequence or if previousTime>=currentTime
            if (!findStation(stops.getFirst(), stop, stationIt,  forward) ||
                    previousTime.compareTo(currentTime) >= 0)
                throw new InvalidTrainException();

            previousTime = currentTime;//update previousTime
        }
    }

    /**
     * Finds the next station in the line that matches the stop station, in the correct order,
     * and check that specified stop passes at the station at a valid time.
     *
     * @param departStop    depart stop of new train
     * @param stop          The train stop with the station to find.
     * @param it            Iterator for the list of stations.
     * @param forward       Direction of traversal; true for forward, false for backward.
     * @return true if the station is found in the expected sequence; false otherwise.
     * @throws InvalidTrainException if specified stop passes at the station at an invalid time.
     */
    private boolean findStation(StopInfo departStop, StopInfo stop, TwoWayIterator<StationInfo> it, boolean forward) throws InvalidTrainException {
        Station stopStation = (Station) stop.getStation();//station to search for
        StationInfo lineStation;

        // Loop through stations in the specified direction until station is found or end is reached
        while (forward && it.hasNext() || !forward && it.hasPrevious()) {
            if (forward)
                lineStation = it.next();
            else
                lineStation = it.previous();
            //station found
            if (lineStation.equals(stopStation)) {
                stopStation.isValidPassageTime(departStop, stop);
                return true;
            }
        }
        return false;
    }

}
