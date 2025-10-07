import java.util.Random;

/**
 * Random strategy implementation
 * This strategy is used 30% of the time
 *
 * @author Asher
 * @version 1.0
 */
public class RandomStrategy implements Strategy {

    private Random random;

    public RandomStrategy() {
        random = new Random();
    }

    /**
     * Returns a random move for the computer.
     *
     * @param playerMove the player's move (not used in this strategy)
     * @return a random move ("R", "P", or "S")
     */
    @Override
    public String getMove(String playerMove) {
        int choice = random.nextInt(3);
        switch (choice) {
            case 0:
                return "R";
            case 1:
                return "P";
            case 2:
                return "S";
            default:
                return "R";
        }
    }
}
