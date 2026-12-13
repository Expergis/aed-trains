package railway;

import dataStructures.*;
import railway.exceptions.InvalidTrainException;

/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

//StationClass represents a railway station with a name.
class StationClass implements Station{
    /** The name of the station */
    private final String name;
    /** a Dictionary of line names ordered by line name*/
    private final Dictionary<String,String> lines;
    /** a Dictionary of stops trains perform at this station as keys and departStop as values */
    private final Dictionary<StopInfo, StopInfo> trains;
    /** a Dictionary of line names and their stops performed at this station */
    private final Dictionary<String, Dictionary<StopInfo, StopInfo>> trainsByLine;

    /**
     * Constructor initializes the station with a specified name, an empty list of line names,
     * an empty tree of stops and an empty Hashtable of lists of stops by line name.
     *
     * @param name The name of the station.
     */
    public StationClass(String name){
        this.name = name;
        this.lines = new AVLTree<>();
        this.trains = new AVLTree<>();
        trainsByLine = new SepChainHashTable<>();
    }

    /**
     * Checks the equality of the instance with obj.
     * Two stations are considered equal if they have the same name.
     * @param obj The object to compare with <code>this</code>.
     * @return <code>true</code> if the objects are equal, <code>false</code> otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if (obj == null)
            return false;

        if (! (obj instanceof StationClass station) )
            return false;

        return (name.equalsIgnoreCase(station.getName()));
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean belongsToLine() {
        return !lines.isEmpty();
    }

    @Override
    public void addNewLine(String newLine) {
        lines.insert(newLine,newLine);
    }

    @Override
    public void removeLine(String line) {

        lines.remove(line);
        Dictionary<StopInfo, StopInfo> stops = trainsByLine.remove(line);

        if(stops != null){
            Iterator<Entry<StopInfo, StopInfo>> it = stops.iterator();
            while(it.hasNext())
                trains.remove(it.next().getKey());
        }
    }

    @Override
    public Iterator<Entry<String,String>> getLines() {
        return lines.iterator();
    }

    @Override
    public Iterator<Entry<StopInfo, StopInfo>> getTrains() {
        return trains.iterator(); //Trains passing at the same time must be ordered by trainNumber
    }

    @Override
    public void addTrain(StopInfo stop, String lineName, StopInfo departure) {
        Dictionary<StopInfo, StopInfo> stopList = trainsByLine.find(lineName);
        if(stopList == null){
            stopList = new AVLTree<>();
        }
        stopList.insert(stop, departure);
        trainsByLine.insert(lineName, stopList);
        trains.insert(stop, departure);
    }

    @Override
    public void removeTrain(StopInfo stop, String lineName) {
        Dictionary<StopInfo, StopInfo> stopList = trainsByLine.find(lineName);
        if(stopList != null){
            stopList.remove(stop);
        }
        trains.remove(stop);
    }

    @Override
    public void isValidPassageTime(StopInfo trainDepart, StopInfo stationPassage) throws InvalidTrainException {
        Dictionary<StopInfo, StopInfo> lineStops = trainsByLine.find(((Stop)trainDepart).getLineName());

        Iterator<Entry<StopInfo, StopInfo>> lineStopIt;
        if(lineStops != null) //check the train of this line pass at this station
             lineStopIt = lineStops.iterator();
        else return;

        while(lineStopIt.hasNext()){
            Entry<StopInfo, StopInfo> entry = lineStopIt.next();
            StopInfo departStop = entry.getValue();
            StopInfo stop = entry.getKey();

            if (!departStop.getStation().equals(trainDepart.getStation()))
                continue;// skip if trains go in different directions

            int departTimeCompare = departStop.getTime().compareTo(trainDepart.getTime());
            int passageTimeCompare = stop.getTime().compareTo(stationPassage.getTime());
            if (departTimeCompare == 0 || (departTimeCompare > 0 && passageTimeCompare <= 0) ||
                    (departTimeCompare < 0 && passageTimeCompare >= 0))
                throw new InvalidTrainException();
        }
    }
}
