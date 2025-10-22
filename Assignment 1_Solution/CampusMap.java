import java.util.Scanner;

/**
 * CampusMap class represents a 2D map array that can be navigated by a student.
 */
public class CampusMap {
    private final int rows; // num of rows for the 2D array
    private final int cols; // num of cols for the 2D array
    private final MapPosition[][] map; // a 2D array of map positions
    private final PositionGenerator generator; // position generator to initialise the map
    private int numOfEvents; // number of events on the map
    private int minVisits; // minimum number of visits done

    /**
     * Campus Map constructor to initialise the map
     *
     * @param rows number of rows in the 2D map array
     * @param cols number of rows in the 2D map array
     * @param seed seed to initialise the random generator in the PositionGenerator
     */
    public CampusMap(int rows, int cols, long seed) {
        this.rows = rows;
        this.cols = cols;
        this.generator = new PositionGenerator(seed);
        this.map = new MapPosition[rows][cols];
        this.numOfEvents = 0;
        this.minVisits = 0;
        generateMap();
    }

    /**
     * Display the 2D map with details
     *
     * @param student
     */
    public void display(Student student) {
        System.out.println("Map ID: " + student.getCurrentMapId());
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                if (student != null && i == student.getRow() && j == student.getCol()) {
                    System.out.print(Constants.PLAYER_SYMBOL + " ");
                } else if (this.map[i][j].getType() != MapPositionType.PLACE) {
                    char symbol = Constants.getSymbol(this.map[i][j].getType());
                    System.out.print(symbol + " ");
                } else {
                    MapPosition position = this.map[i][j];
                    if (position.getPlace().getPlaceType() == PlaceType.CAFETERIA) {
                        System.out.print(Constants.CAFETERIA_SYMBOL + " ");
                    } else if (position.getPlace().getPlaceType() == PlaceType.LIBRARY) {
                        System.out.print(Constants.LIBRARY_SYMBOL + " ");
                    } else if (position.getPlace().hasEvents()) {
                        System.out.print(Constants.getSymbol(position.getType()) + " ");
                    } else {
                        System.out.print(Constants.EMPTY_EVENT_SYMBOL + " ");
                    }
                }
            }
            System.out.println();
        }
    }

    /**
     * handles the visit to places made by the student on the map
     *
     * @param scanner Scanner object to take inputs during the navigation/visiting events
     * @param student Student object to update.
     */
    public void handleVisit(Scanner scanner, Student student) {
        MapPosition current = this.map[student.getRow()][student.getCol()];

        if (current.getType() == MapPositionType.RESTRICTED || current.getType() == MapPositionType.BOUNDARY) {
            System.out.println("You cannot enter that area.");
            return;
        }

        if (current.getType() == MapPositionType.PLACE) {
            Place place = current.getPlace(); // Note: a copy is returned, you cannot modify this outside the class. Thus no privacy leaks.
            this.minVisits = this.minVisits - (place.isVisited() ? 0 : 1);
            current.markPlaceVisited(); //Note: since the place object is copy, we cannot set it's visited as True. Delegate back to the Class that has the object to modify
            if (place.getPlaceType() == PlaceType.CAFETERIA) {
                System.out.println("You can eat here if you are hungry.");
                student.addScore(place);
            } else if (place.getPlaceType() == PlaceType.LIBRARY) {
                System.out.println("Study hard here.");
                student.addScore(place);
            } else if (place.hasEvents()) {
                visitEvent(scanner, current, student);
            } else {
                System.out.println("Nothing happening here.");
            }
        }
    }

    /**
     * Visit the campus map
     *
     * @param scanner Scanner object to take inputs during the navigation/visiting events
     * @param student Student object to update.
     */
    public void visitCampus(Scanner scanner, Student student) {
        display(student);
        boolean sessionOver = false;
        while (!sessionOver) {
            Messages.printMovementOptions();
            String input = scanner.nextLine().toUpperCase();

            if (input.equals("Q")) {
                student.setSessionPaused(true);
                System.out.println("Session paused.");
                sessionOver = true;
            } else {
                boolean validMove = student.move(input, getMap());
                if (validMove) {
                    handleVisit(scanner, student);
                }
                if (this.numOfEvents == 0 && this.minVisits == 0) {
                    System.out.println("No more places left to visit on campus. Please visit another time.");
                    student.reset();
                    //reset();
                    sessionOver = true;
                } else {
                    display(student);
                }
            }
        }
    }

    /**
     * return a deep copy of the map with objects constructed using copy constructors to avoid privacy leaks
     */
    public MapPosition[][] getMap() {
        MapPosition[][] copyMap = new MapPosition[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                copyMap[i][j] = new MapPosition(this.map[i][j]);
            }
        }
        return copyMap;
    }

    /**
     * resets the map and reinitialise the map with places.
     */
    public void reset() {
        this.numOfEvents = 0;
        this.minVisits = 0;
        initialiseMap();
        fillMapPlaces();
    }

    // generate the positions on the map
    private void generateMap() {
        initialiseMap();
        fillMapPlaces();
    }

    // initialises an empty map first
    private void initialiseMap() {
        for (int row = 0; row < this.rows; row++) {
            for (int col = 0; col < this.cols; col++) {
                MapPositionType type;
                if (row == 1 && col == 1) {
                    type = MapPositionType.START;
                } else if (row == 0 || col == 0 || row == this.rows - 1 || col == this.cols - 1) {
                    type = MapPositionType.BOUNDARY;
                } else {
                    type = MapPositionType.OPEN;
                }
                this.map[row][col] = new MapPosition(type);
            }
        }
    }

    // fills the map with places.
    private void fillMapPlaces() {
        //Step 1. generate number of events
        // -2 because both sides of rows and cols are boundaries, -1 because player position is blocked
        //min 2 events, max could be available positions or 4.
        int numEvents = this.generator.generateInt(2, Math.max((this.rows - 2) * (this.cols - 2) - 1, 4));
        this.minVisits = numEvents;
        //Step 2. generate restricted place
        int numRestrictedPlaces = this.generator.generateInt(1, Math.max(2, Math.max((this.rows - 2) * (this.cols - 2) - 1 - numEvents, numEvents)));

        //Step 3. fill the restricted places
        fillRestrictedPlaces(numRestrictedPlaces);

        // Step 4. fill the events per place
        fillEvents(numEvents);
    }

    // fills the places on the map with events
    private void fillEvents(int numEvents) {
        for (int i = 1; i <= numEvents; i++) {
            //a. Generate an index to add events to a place
            boolean generated = false;
            int row = -1, col = -1;
            while (!generated) {
                row = this.generator.generateInt(1, this.rows - 1); // top and bottom row excluded
                col = this.generator.generateInt(1, this.cols - 1); // first and last row excluded
                //only valid position if the position was open
                if (this.map[row][col].getType() == MapPositionType.OPEN) {
                    generated = true;
                }
            }

            //b. generate a random place
            String placeTypeName = this.generator.randomPlace();
            PlaceType placetype = PlaceType.valueOf(placeTypeName);
            String placeName = this.generator.randomPlaceName(placeTypeName);

            //c. if the place not library add place with positive score
            //d. if the place cafeteria  add place with negative score
            int multiplier = 1;
            if (placetype == PlaceType.CAFETERIA) multiplier = -1;
            Place place = new Place(placetype, placeName, multiplier * this.generator.generatePositiveScore());
            this.map[row][col] = new MapPosition(MapPositionType.PLACE, place);

            //e. if none of above generate per event places 1-3 events.
            if (placetype == PlaceType.LECTURE_HALL || placetype == PlaceType.EVENT_HALL) {
                generateEventsPerPlace(placetype, place);
            }
        }
    }

    // generate events per places
    private void generateEventsPerPlace(PlaceType placetype, Place place) {
        int eventPerPlace = this.generator.generateInt(1, 4);
        this.numOfEvents += eventPerPlace;
        for (int j = 1; j <= eventPerPlace; j++) {
            //f. add events to the generated place
            String eventName = placetype == PlaceType.LECTURE_HALL ? this.generator.randomLecture() : this.generator.randomExhibition();
            int time = this.generator.generateInt(9, 18);
            Event event = new Event(j, eventName, "2025-09-01", String.format("%02d:00", time), String.format("%02d:00", (time + 1)), this.generator.generatePositiveScore());
            place.addEvent(event);
        }

    }

    // add restricted places to the map
    private void fillRestrictedPlaces(int numRestrictedPlaces) {
        for (int i = 1; i <= numRestrictedPlaces; i++) {
            //a. Generate an index to add restricted places
            // these starts from 1 so it is taking the inner available square only with 0th index for player
            boolean generated = false;
            int row = -1, col = -1;
            while (!generated) {
                row = this.generator.generateInt(1, this.rows - 1); // top and bottom row excluded
                col = this.generator.generateInt(1, this.cols - 1); // first and last row excluded
                //only valid position if the position was open
                if (this.map[row][col].getType() == MapPositionType.OPEN) {
                    generated = true;
                }
            }

            //b. add restricted place to the generated index
            this.map[row][col] = new MapPosition(MapPositionType.RESTRICTED);
        }
    }

    // Students' visit to an event
    private void visitEvent(Scanner scanner, MapPosition position, Student student) {
        Place place = position.getPlace(); // Note: this is a copy
        if (place.hasEvents()) {
            boolean exit = false;
            do {
                System.out.println("Select an event id to visit:");
                for (Event e : place.getEvents()) {
                    if (e != null) {
                        System.out.println(e); // Note: this is a copy, okay to be printed but cannot modify
                    }
                }
                System.out.print("> ");
                String input = scanner.nextLine();
                Event event = place.getEventById(Integer.parseInt(input)); // Note: this is a copy, cannot modify
                if (event != null) {
                    System.out.printf("You attended event \"%s\" and earned %.2f points.%n", event.getName(), event.getScore());
                    student.addScore(event, place);

                    //place.removeEventById(event.getId()); // Note: place was a copy. So it wont be changed even though invoking method. pass the control back to Map position
                    position.removeEventById(event.getId());
                    place = position.getPlace(); // Note: after updating the place in MapPosition, get the updated place again.
                    this.numOfEvents--;
                    if (place.hasEvents()) {
                        System.out.println("Do you want to visit other events?Press Y for Yes or any other key for No.");
                        String decision = scanner.nextLine();
                        if (!decision.equalsIgnoreCase("Y")) {
                            exit = true;
                        }
                    } else {
                        System.out.println("No more events here.");
                        exit = true;
                    }
                } else {
                    System.out.println("Incorrect event id. Please try again.");
                }
            } while (!exit);
        }
    }

}
