/**
 * Event class to keep track of event details at a place.
 */
public class Event {
    private  int id;
    private  String name;
    private  String date;
    private  String startTime;
    private  String endTime;
    private  double score;

    /**
     * Constructs an object of an event
     * @param id event id
     * @param name name of the event
     * @param date date of the event
     * @param startTime start time of the event
     * @param endTime end time of the event
     * @param score score associated with the event
     */
    public Event(int id, String name, String date, String startTime, String endTime, double score) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.score = score;
    }

    /**
     * Copy constructor for the event.
     * @param event event to be copied
     */
    public Event(Event event) {
        if(event != null){ // Note: can lead to null pointer exceptions
            this.id = event.id;
            this.name = event.name;
            this.date = event.date;
            this.startTime = event.startTime;
            this.endTime = event.endTime;
            this.score = event.score;
        }
    }

    public int getId() { return this.id; }
    public String getName() { return this.name; }
    public String getDate() { return this.date; }
    public String getStartTime() { return this.startTime; }
    public String getEndTime() { return this.endTime; }
    public double getScore() { return this.score; }

    @Override
    public String toString() {
        return String.format("Event: %d, Name: %s  Date: %s  Time: %s to %s  Score: %.2f",
                this.id, this.name, this.date, this.startTime, this.endTime, this.score);
    }
}
