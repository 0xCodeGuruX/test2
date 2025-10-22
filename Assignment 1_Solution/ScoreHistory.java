/**
 * ScoreHistory keeps tracks of history of scores throughout the session.
 */
public class ScoreHistory {

    private Score[] scores;
    private int count;

    /**
     * constructs a new score history object and initialises the scores array with an initial size.
     */
    public ScoreHistory() {
        this.scores = new Score[Constants.INITIAL_SIZE]; // Notes: use constants
    }

    /**
     * add a new score to the score history
     *
     * @param score score to be added to the history
     */
    public void addScore(Score score) {
        if (this.count == this.scores.length) {
            this.scores = resizeScoreArray(this.scores, this.scores.length * Constants.SIZE_MULTIPLIER); // Notes: use constants
        }
        this.scores[this.count++] = score;
    }

    /**
     * prints the score history summary.
     */
    public void printSummary() {
        if (this.count == 0) {
            System.out.println("No scores yet."); // Notes: Single strings need not be constants unless reused
        } else {
            System.out.printf(Constants.SCORE_HEADER_FORMATTER, "Map ID", "Place Name", "Event Name", "Date", "Time", "Moves", "Hits", "Score");
            System.out.println("|=========|======================|======================|============|==============|========|=========|=========|");

            for (int i = 0; i < this.count; i++) {
                this.scores[i].printSummary();
            }
        }
    }

    //resizes an array given the initial array and a new size. Returns the new array.
    private Score[] resizeScoreArray(Score[] oldArray, int newSize) {
        Score[] newArray = new Score[newSize];
        // Notes: this is resizing, so no need to deep copy objects.
        System.arraycopy(oldArray, 0, newArray, 0, oldArray.length);

        return newArray;
    }

}
