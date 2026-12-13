package railway;

import dataStructures.*;
import railway.exceptions.*;

/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

//Railway network managing a collection of railway lines.
public class RailwayNetworkClass implements RailwayNetwork {
    /** baseline amount of lines, can be greater */
    private final static int LINE_BASE_AMOUNT = 500;

    /** baseline amount of lines, can be greater */
    private final static int STATION_BASE_AMOUNT = 1000;

    /** HashTable to store railway lines with their names as keys */
    private final HashTable<String, Line> lines;

    /** HashTable to store all stations of the network by name */
    private final HashTable<String,Station> allLineStations;

    /**
     * Constructor initializes the railway network with an empty HashTable of lines and empty HashTable of stations.
     */
    public RailwayNetworkClass() {
        this.lines = new SepChainHashTable<>(LINE_BASE_AMOUNT);
        this.allLineStations = new SepChainHashTable<>(STATION_BASE_AMOUNT);
    }

    @Override
    public void addLine(String lineName, List<String> stations) throws LineAlreadyExistsException{
        if(lines.find(lineName) != null)
            throw new LineAlreadyExistsException();

        List<StationInfo> lineStations = validateStations(stations, lineName);
        Line line = new LineClass(lineName, lineStations);
        lines.insert(lineName, line);
    }

    @Override
    public void removeLine(String lineName) throws LineNotFoundException {
        Line line = lines.remove(lineName);
        if (line == null) //check if successful
            throw new LineNotFoundException();

        Iterator<StationInfo> it = line.getStations();
        while (it.hasNext()) {
            Station station = (Station) it.next();
            station.removeLine(lineName);
            if (!station.belongsToLine()) {
                allLineStations.remove(station.getName().toLowerCase());
            }
        }
    }

    @Override
    public Iterator<StationInfo> lineStations(String lineName) {
        return getLine(lineName).getStations();
    }

    @Override
    public void addLineTrain(String lineName, int trainNumber, List<Entry<String, Time>> stops) throws StationNotFoundException{
        Iterator<Entry<String, Time>> it = stops.iterator();
        List<StopInfo> stopList = new DoubleList<>();
        while (it.hasNext()) {
            Entry<String, Time> entry = it.next();
            Station station = allLineStations.find(entry.getKey().toLowerCase());
            if (station == null)
                throw new StationNotFoundException();
            stopList.addLast(new StopClass(station, entry.getValue(), lineName, trainNumber));
        }
        getLine(lineName).addTrain(trainNumber, stopList);
    }

    @Override
    public void removeLineTrain(String lineName, String departStation, Time time) throws LineNotFoundException {
        Station station = allLineStations.find(departStation.toLowerCase());
        if(station == null)
            throw new LineNotFoundException();
        getLine(lineName).removeTrain(new StopClass(station,time,lineName,-1));
    }

    @Override
    public Iterator<Entry<Time, TrainInfo>> getLineTrains(String lineName, String departureStation) {
        return getLine(lineName).getTrains(new StationClass(departureStation));
    }

    @Override
    public TrainInfo getBestLineTrain(String lineName, String departureStation,
                                      String destinationStation, String expectedArrivalTime) throws RouteImpossibleException {
        TrainInfo bestTrain = getLine(lineName).getBestTrain( new StationClass(departureStation),
                new StationClass(destinationStation), new TimeClass(expectedArrivalTime));

        //if no best train is found throw exception
        if(bestTrain==null) throw new RouteImpossibleException();
        return bestTrain;
    }

    @Override
    public Iterator<Entry<String,String>> getStationLines(String stationName) throws StationNotFoundException {
        Station station = allLineStations.find(stationName);
        if(station == null)
            throw new StationNotFoundException();
        return station.getLines();
    }

    @Override
    public Iterator<Entry<StopInfo, StopInfo>> getStationTrains(String stationName) throws StationNotFoundException {
        Station station = allLineStations.find(stationName);
        if(station == null)
            throw new StationNotFoundException();
        return station.getTrains();
    }

    /**
     * Validates the given list, by updating each station name, if found in allLineStations
     *
     * @param stationNames The list to be validated.
     * @param lineName the name of the line which will have these stations
     * @return the updated list of stations with each station initialized
     */
    private List<StationInfo> validateStations(List<String> stationNames, String lineName) {
        List<StationInfo> stations = new DoubleList<>();
        Iterator<String> it = stationNames.iterator();
        while (it.hasNext()) {
            String stationName = it.next();
            Station station = allLineStations.find(stationName.toLowerCase());
            if (station == null) {
                station = new StationClass(stationName);
                allLineStations.insert(stationName.toLowerCase(), station);
            }
            station.addNewLine(lineName);
            stations.addLast(station);
        }
        return stations;
    }


    /**
     * Retrieves a line by its name.
     *
     * @param lineName The name of the line to retrieve.
     * @return The Line object corresponding to the specified name.
     * @throws LineNotFoundException If no line with the specified name exists.
     */
    private Line getLine(String lineName) throws LineNotFoundException{
        Line line = lines.find(lineName);
        if(line == null)
            throw new LineNotFoundException();
        return line;
    }

}
