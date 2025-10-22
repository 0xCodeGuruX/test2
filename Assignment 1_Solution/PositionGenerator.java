import java.util.Random;

/**
 * Helper class to generate places and position on the campus map. Uses a Random Number Generator internally.
 */
public class PositionGenerator {
    private final Random random;

    /**
     * Constructs a new object of Postion Generator and sets the seed for the random generator
     * @param seed seed to be set for the Random Number Generator
     */
    public PositionGenerator(long seed) {
        this.random = new Random(seed);
    }


    /***
     * Generates a random double between 0.0 (inclusive) and 1.0 (exclusive).
     * @return random double generated
     */
    public double generatePositiveScore() {
        return  this.random.nextDouble() * 10;
    }

    /**
     * Generates a random integer from min (inclusive) to the max specified bound (exclusive).
     * @param min min number that can be generated
     * @param max max number -1 that can be generated
     * @return the random integer generated
     */
    public int generateInt(int min, int max) {
        return  this.random.nextInt(min, max);
    }

    /**
     * Generates a random name based on the given PlaceType.
     * @param placeType PlaceType value based on which random Place name to be generated
     * @return the random name generated
     */
    public String randomPlaceName(String placeType) {
        switch (placeType) {
            case "LIBRARY":
                return "Library " + ( this.random.nextInt(3) + 1);
            case "LECTURE_HALL":
                return "Lecture Hall " + (char)( this.random.nextInt(26) + 'A');
            case "CAFETERIA":
                return "Cafeteria " + ( this.random.nextInt(2) + 1);
            case "EVENT_HALL":
                return "Event Hall " + ( this.random.nextInt(10) + 1);
            default:
                return "Unknown Place";
        }
    }

    /**
     * Generates a random PlaceType from the available values of PlaceType.
     * @return the random place type generated
     */
    public String randomPlace(){
        int type =  this.random.nextInt(Constants.PLACE_TYPE.length);
        return Constants.PLACE_TYPE[type];
    }

    /**
     * Generates a random Lecture Event Names from the available Lecture Events.
     * @return the random lecture name generated
     */
    public String randomLecture(){
        int type =  this.random.nextInt(Constants.LECTURE_EVENTS.length);
        return Constants.LECTURE_EVENTS[type];
    }

    /**
     * Generates a random Exhibition Event Names from the available Lecture Events.
     * @return the random Exhibition name generated
     */
    public String randomExhibition(){
        int type =  this.random.nextInt(Constants.EXHIBITION_HALL_EVENTS.length);
        return Constants.EXHIBITION_HALL_EVENTS[type];
    }
}
