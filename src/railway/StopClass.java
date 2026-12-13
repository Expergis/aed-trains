package railway;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Marcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

//StopClass represents a stop that a railway train of a line passes at, which includes a station and time.
class StopClass implements StopInfo {

    /** The number of the train that performs this stop*/
    private final int trainNumber;
    /** The name of the line this stop belongs to */
    private final String lineName;
    /** The station where the stop occurs */
    private final Station station;
    /** The time at which the stop occurs */
    private final Time time;

    /**
     * Constructor initializes the stop with specified station, time, line name, and train number.
     *
     * @param station      The station where this stop is located.
     * @param time         The time when the train stops at this station.
     * @param lineName     The name of the line this stop belongs to.
     * @param trainNumber  The unique number identifying the train at this stop.
     */
    public StopClass(Station station, Time time, String lineName, int trainNumber) {
        this.time = time;
        this.station = station;
        this.lineName = lineName;
        this.trainNumber = trainNumber;
    }

    /**
     * Checks the equality of the instance with obj.
     * Two stops are considered equal if they have the same station and time.
     * @param obj The object to compare with <code>this</code>.
     * @return <code>true</code> if the objects are equal, <code>false</code> otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if (obj == null)
            return false;

        if (! (obj instanceof StopInfo stop) )
            return false;

        return (station.equals(stop.getStation())) && time.compareTo(stop.getTime())==0;
    }

    @Override
    public StationInfo getStation() {
        return station;
    }

    @Override
    public Time getTime() {
        return time;
    }

    @Override
    public int getTrainNumber() {
        return trainNumber;
    }

    @Override
    public String getLineName() {
        return lineName;
    }

    @Override
    public int compareTo(StopInfo other) {
        int compare = this.getTime().compareTo(other.getTime());
        if (compare == 0) {// if the trains have the same departure time
            return this.getTrainNumber() - other.getTrainNumber();//compare trainNumbers
        }
        return compare;
    }
}
