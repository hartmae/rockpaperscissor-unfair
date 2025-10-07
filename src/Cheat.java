/**
 * Cheat strategy implementation that always picks the winning move
 * based on the player's choice. This strategy is used 10% of the time.
 *
 * @author Asher
 * @version 1.0
 */
public class Cheat implements Strategy {

    @Override
    public String getMove(String playerMove) {
        String computerMove = "";
        switch (playerMove) {
            case "R":
                computerMove = "P";
                break;
            case "P":
                computerMove = "S";
                break;
            case "S":
                computerMove = "R";
                break;
            default:
                computerMove = "X";
                break;
        }
        return computerMove;
    }
}
