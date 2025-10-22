

public class CampusMap implements Writeable {
    private final int rows;
    private final int cols;
    private final String mapName;
    private final int sessionId;
    private MapPosition[][] map; // TODO: Perhaps convert this to an arraylist
    
    public CampusMap(int rows, int cols, int sessionId, String mapName) throws InvalidMapException {
        this.rows = rows;
        this.cols = cols;
        this.sessionId = sessionId;
        this.map = new MapPosition[rows][cols];
        initialiseMap();
    }

    

    private void initialiseMap() {
        //TODO: initialise map here based on row/col boundary edges
    }

    private void printMap() {
        System.out.println("Map Name: " + this.mapName);
        // print map here
    }

   
}