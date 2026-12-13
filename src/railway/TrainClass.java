package railway;

import dataStructures.*;

/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

//TrainClass represents a train, including the train number and a list of stops.
class TrainClass implements Train {

    /** The train number associated with this train */
    private final int trainNumber;

    /** A list of stops of this train */
    private final List<StopInfo> timeTable;

    /** HashTable to store all stops of the network by name */
    private final HashTable<String, StopInfo> stopTable;


    /**
     * Constructor initializes the train with a train number and a list of stops.
     *
     * @param trainNumber The number of the train.
     * @param stops       A list of stops for this train.
     */
    public TrainClass(int trainNumber, List<StopInfo> stops) {
        this.trainNumber = trainNumber;
        this.timeTable = stops;
        this.stopTable = new SepChainHashTable<>(stops.size());
        Iterator<StopInfo> iterator = stops.iterator();
        while (iterator.hasNext()) {
            StopInfo stop = iterator.next();
            stopTable.insert(stop.getStation().getName(), stop);
        }
    }

    @Override
    public int getNumber() {
        return trainNumber;
    }

    @Override
    public Iterator<StopInfo> getTimeTable() {
        return timeTable.iterator();
    }

    @Override
    public Time getStationTime(Station station) {
        StopInfo stop = stopTable.find(station.getName());
        if (stop == null) { return null; }
        return stop.getTime();

    }

    @Override
    public void removeFromStations(String lineName) {
        Iterator<StopInfo> it = timeTable.iterator();
        while (it.hasNext()) {
            StopInfo stop = it.next();
            Station station = (Station) stop.getStation();
            station.removeTrain(stop,lineName);
        }
    }
}
