import java.util.Scanner;

/**
 * A class to build, navigate and update the campus map and view scores.
 */
public class CampusNavigatorEngine {

    public static final Scanner SCANNER = new Scanner(System.in);
    private  final int NUM_OF_CMD_ARGS = 3; // Notes: private constants need not be static
    private  final int NUM_ROWS = 4;
    private  final int NUM_COLS = 3;

    /**
     * main method
     * @param args command line args to the program
     */
    public static void main(String[] args) {
        CampusNavigatorEngine engine = new CampusNavigatorEngine();
        // Validate command-line arguments
        if (engine.validateCmdArgs(args)){
            Messages.printWelcome();
            engine.runMainMenuLoop(args);
        }
    }

    // validates the command line arguments
    private  boolean validateCmdArgs(String[] args) {
        if (args.length != NUM_OF_CMD_ARGS) { // Note: should be a constant
            System.out.println("Invalid number of Command Line Arguments. Usage: java CampusGameEngine <rows> <cols> <seed>");
            return false;
        }

        //Assumption: We provide correct arguments. We will not test try-catch as we have not covered this in the lectures yet.
        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);

        if (rows < NUM_ROWS || cols < NUM_COLS) { //Note: numbers here even though they are same, they should be two diff constants
            System.out.println("Error: Rows and columns must be at least 4 to allow proper map layout.");
            return false;
        }

        return true;
    }

    //runs the main menu loop
    private  void runMainMenuLoop(String[] args) {
        int rows = Integer.parseInt(args[0]); //Note:  array indices need not be constant. they dont hold any meaning. they are just oreder
        int cols = Integer.parseInt(args[1]);
        int seed = Integer.parseInt(args[2]);
        Student student = new Student();
        CampusMap campusMap = new CampusMap(rows, cols, seed);
        boolean exit = false;
        while (!exit) {
            Messages.printMainMenuCommands();
            String choice = SCANNER.nextLine();
            // each block inside switch case is a small method
            // and each method is delegated to respective classes/objects. no privacy leaks
            switch (choice) {
                case Constants.MENU_VISIT:  // Note: Switch case labels are constants and not enums, and meaningful. Do not name as OPTION_1 and so on.
                    campusMap.visitCampus(SCANNER, student);
                    break;
                case Constants.MENU_RESUME:
                    if (student.isSessionPaused()) {
                        campusMap.visitCampus(SCANNER, student);
                    } else {
                        System.out.println("No session to resume.");
                    }
                    break;
                case Constants.MENU_SCORE:
                    student.printSummary();
                    break;
                case Constants.MENU_RESET:
                    student.reset();
                    campusMap.reset();
                    System.out.println("Session and map reset.");
                    break;
                case Constants.MENU_EXIT:
                    System.out.println("Session abandoned. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }


}
