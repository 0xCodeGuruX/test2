/**
 * Constants class defines symbols used to draw the campus map.
 */
public final class Constants {
    
    public static final char PLAYER_SYMBOL = 'P';
    public static final char CAFETERIA_SYMBOL = 'C';   // Used when PlaceType is EVENT but no events remain
    public static final char LIBRARY_SYMBOL = 'L';   // Used when PlaceType is EVENT but no events remain
    public static final char EMPTY_EVENT_SYMBOL = 'E';   // Used when PlaceType is EVENT but no events remain
    public static final char DEFAULT_SYMBOL = ' ';
    public static final String SCORE_SUMMARY_FORMATTER = "| %7s | %-20s | %-20s | %-10s | %-12s | %-6d | %-7d | %7.2f |\n";
    public static final String SCORE_HEADER_FORMATTER = "| %7s | %20s | %20s | %10s | %12s | %6s | %7s | %7s |\n";

    public static final String MOVE_UP = "U";
    public static final String MOVE_DOWN = "D";
    public static final String MOVE_LEFT = "L";
    public static final String MOVE_RIGHT = "R";
    public static final String[] EXHIBITION_HALL_EVENTS = {"Music Show", "Art Exhibition", "Tech Talk" };
    public static final String[] LECTURE_EVENTS = {"Guest Lecture", "Workshop" , "Tech Talk"};
    public static final String[] PLACE_TYPE = { "LIBRARY", "LECTURE_HALL", "CAFETERIA", "EVENT_HALL"};
    public static final int INITIAL_SIZE = 2;
    public static final int SIZE_MULTIPLIER = 2;

    public  static  final String MENU_VISIT = "1";
    public  static  final String MENU_RESUME = "2";
    public  static  final String MENU_SCORE = "3";
    public  static  final String MENU_RESET = "4";
    public  static  final String MENU_EXIT = "5";

    public static char getSymbol(MapPositionType type) {
        switch (type) {
            case BOUNDARY: return '#';
            case OPEN: return '.';
            case RESTRICTED: return 'X';  // Previously was '-'
            case PLACE: return '@';       // Event with at least one event
            case START: return 'S';
            default: return DEFAULT_SYMBOL;
        }
    }
}
