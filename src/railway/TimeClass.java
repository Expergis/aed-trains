package railway;
/**
 * @author Sara Martins (68283) spe.martins@campus.fct.unl.pt
 * @author Márcio Paiva (68232) mf.paiva@campus.fct.unl.pt
 */

//TimeClass represents a specific time of day, defined by hour and minute.
public class TimeClass implements Time {
    /** The hour component of the time */
    private final int hour;

    /** The minute component of the time */
    private final int min;

    /**
     * Constructor initializes the time with a specified string.
     * The string must be in the format "hh:mm".
     *
     * @param time A string representing the time in "hh:mm" format.
     */
    public TimeClass(String time) {
        String[] temp = time.split(":");
        hour = Integer.parseInt(temp[0]);
        min = Integer.parseInt(temp[1]);
    }

    /**
     * Compares this instance with the specified Time object.
     * This method compares two Time objects first by their hour values,
     * and if the hours are equal, their minute values.
     *
     * @param other the Time object to be compared with this instance.
     * @return a negative integer if this Time is earlier than other,
     *         a positive integer if this Time is later than other,
     *         and zero if they are equal(same hour and minute value).
     */
    @Override
    public int compareTo(Time other) {
        // Compare hours first
        if (this.hour != other.getHour()) {
            return this.hour - other.getHour();
        }
        // If hours are equal, compare minutes
        return this.min - other.getMin();
    }

    @Override
    public int getHour() {
        return hour;
    }

    @Override
    public int getMin() {
        return min;
    }

}
