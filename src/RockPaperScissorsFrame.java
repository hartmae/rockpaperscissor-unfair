import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

/**
 * Main frame
 * Implements multiple AI strategies
 *
 * @author Asher
 * @version 1.0
 */
public class RockPaperScissorsFrame extends JFrame {

    // GUI Components
    private JButton rockButton;
    private JButton paperButton;
    private JButton scissorsButton;
    private JButton quitButton;

    private JTextField playerWinsField;
    private JTextField computerWinsField;
    private JTextField tiesField;

    private JTextArea resultsArea;
    private JScrollPane resultsScrollPane;

    private int playerWins = 0;
    private int computerWins = 0;
    private int ties = 0;

    private int rockCount = 0;
    private int paperCount = 0;
    private int scissorsCount = 0;
    private String lastPlayerMove = "";

    private Strategy cheatStrategy;
    private Strategy randomStrategy;
    private Strategy leastUsedStrategy;
    private Strategy mostUsedStrategy;
    private Strategy lastUsedStrategy;

    private Random random;


    public RockPaperScissorsFrame() {
        setTitle("Rock Paper Scissors Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        random = new Random();

        // Initialize strategies
        cheatStrategy = new Cheat();
        randomStrategy = new RandomStrategy();
        leastUsedStrategy = new LeastUsed();
        mostUsedStrategy = new MostUsed();
        lastUsedStrategy = new LastUsed();

        // Create GUI components
        createButtonPanel();
        createStatsPanel();
        createResultsPanel();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                "Make Your Choice",
                TitledBorder.CENTER,
                TitledBorder.TOP));

        rockButton = new JButton("Rock", new ImageIcon("src/Rock.png"));
        paperButton = new JButton("Paper", new ImageIcon("src/Paper.png"));
        scissorsButton = new JButton("Scissors", new ImageIcon("src/Scissors2.png"));
        quitButton = new JButton("Quit");

        rockButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        rockButton.setHorizontalTextPosition(SwingConstants.CENTER);
        paperButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        paperButton.setHorizontalTextPosition(SwingConstants.CENTER);
        scissorsButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        scissorsButton.setHorizontalTextPosition(SwingConstants.CENTER);

        GameListener listener = new GameListener();
        rockButton.addActionListener(listener);
        paperButton.addActionListener(listener);
        scissorsButton.addActionListener(listener);

        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorsButton);
        buttonPanel.add(quitButton);

        add(buttonPanel, BorderLayout.NORTH);
    }

    private void createStatsPanel() {
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(3, 2, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                "Game Statistics",
                TitledBorder.CENTER,
                TitledBorder.TOP));

        JLabel playerWinsLabel = new JLabel("Player Wins:");
        playerWinsField = new JTextField("0", 10);
        playerWinsField.setEditable(false);

        JLabel computerWinsLabel = new JLabel("Computer Wins:");
        computerWinsField = new JTextField("0", 10);
        computerWinsField.setEditable(false);

        JLabel tiesLabel = new JLabel("Ties:");
        tiesField = new JTextField("0", 10);
        tiesField.setEditable(false);

        statsPanel.add(playerWinsLabel);
        statsPanel.add(playerWinsField);
        statsPanel.add(computerWinsLabel);
        statsPanel.add(computerWinsField);
        statsPanel.add(tiesLabel);
        statsPanel.add(tiesField);

        add(statsPanel, BorderLayout.WEST);
    }

    private void createResultsPanel() {
        JPanel resultsPanel = new JPanel();
        resultsPanel.setLayout(new BorderLayout());
        resultsPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                "Game Results",
                TitledBorder.CENTER,
                TitledBorder.TOP));

        resultsArea = new JTextArea(20, 40);
        resultsArea.setEditable(false);
        resultsScrollPane = new JScrollPane(resultsArea);

        resultsPanel.add(resultsScrollPane, BorderLayout.CENTER);
        add(resultsPanel, BorderLayout.CENTER);
    }
    private void updateStats() {
        playerWinsField.setText(String.valueOf(playerWins));
        computerWinsField.setText(String.valueOf(computerWins));
        tiesField.setText(String.valueOf(ties));
    }

    /**
     * Determines the winner of a round.
     *
     * @param playerMove the player's move
     * @param computerMove the computer's move
     * @return 1 if player wins, -1 if computer wins, 0 if tie
     */
    private int determineWinner(String playerMove, String computerMove) {
        if (playerMove.equals(computerMove)) {
            return 0;
        }

        switch (playerMove) {
            case "R":
                return computerMove.equals("S") ? 1 : -1;
            case "P":
                return computerMove.equals("R") ? 1 : -1;
            case "S":
                return computerMove.equals("P") ? 1 : -1;
            default:
                return 0;
        }
    }

    /**
     * Gets the full name of a move.
     *
     * @param move the move abbreviation ("R", "P", or "S")
     * @return the full name of the move
     */
    private String getMoveName(String move) {
        switch (move) {
            case "R":
                return "Rock";
            case "P":
                return "Paper";
            case "S":
                return "Scissors";
            default:
                return "Unknown";
        }
    }

    /**
     * Gets the result message for a round.
     *
     * @param playerMove the player's move
     * @param computerMove the computer's move
     * @param result the result code (1, -1, or 0)
     * @return the formatted result message
     */
    private String getResultMessage(String playerMove, String computerMove, int result) {
        String playerMoveName = getMoveName(playerMove);
        String computerMoveName = getMoveName(computerMove);

        if (result == 0) {
            return "Both chose " + playerMoveName + " - It's a Tie!";
        } else if (result == 1) {
            if (playerMove.equals("R")) {
                return playerMoveName + " breaks " + computerMoveName + " (Player wins!)";
            } else if (playerMove.equals("P")) {
                return playerMoveName + " covers " + computerMoveName + " (Player wins!)";
            } else {
                return playerMoveName + " cuts " + computerMoveName + " (Player wins!)";
            }
        } else {
            if (computerMove.equals("R")) {
                return computerMoveName + " breaks " + playerMoveName + " (Computer wins!)";
            } else if (computerMove.equals("P")) {
                return computerMoveName + " covers " + playerMoveName + " (Computer wins!)";
            } else {
                return computerMoveName + " cuts " + playerMoveName + " (Computer wins!)";
            }
        }
    }

    private class LeastUsed implements Strategy {
        /**
         * Returns the move that beats the least-used player move.
         *
         * @param playerMove the current player's move
         * @return the computer's move
         */
        @Override
        public String getMove(String playerMove) {
            String leastUsed;
            if (rockCount <= paperCount && rockCount <= scissorsCount) {
                leastUsed = "R";
            } else if (paperCount <= rockCount && paperCount <= scissorsCount) {
                leastUsed = "P";
            } else {
                leastUsed = "S";
            }

            switch (leastUsed) {
                case "R":
                    return "P";
                case "P":
                    return "S";
                case "S":
                    return "R";
                default:
                    return "R";
            }
        }
    }

    private class MostUsed implements Strategy {
        /**
         * Returns the move that beats the most-used player move.
         *
         * @param playerMove the current player's move
         * @return the computer's move
         */
        @Override
        public String getMove(String playerMove) {
            String mostUsed;
            if (rockCount >= paperCount && rockCount >= scissorsCount) {
                mostUsed = "R";
            } else if (paperCount >= rockCount && paperCount >= scissorsCount) {
                mostUsed = "P";
            } else {
                mostUsed = "S";
            }

            switch (mostUsed) {
                case "R":
                    return "P";
                case "P":
                    return "S";
                case "S":
                    return "R";
                default:
                    return "R";
            }
        }
    }

    private class LastUsed implements Strategy {
        /**
         * Returns the move the player used in the last round.
         *
         * @param playerMove the current player's move
         * @return the computer's move
         */
        @Override
        public String getMove(String playerMove) {
            if (lastPlayerMove.isEmpty()) {
                int choice = random.nextInt(3);
                switch (choice) {
                    case 0:
                        return "R";
                    case 1:
                        return "P";
                    default:
                        return "S";
                }
            }
            return lastPlayerMove;
        }
    }

    private class GameListener implements ActionListener {
        /**
         * Handles button click events and executes game logic.
         *
         * @param e the action event
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            String playerMove = "";

            if (e.getSource() == rockButton) {
                playerMove = "R";
                rockCount++;
            } else if (e.getSource() == paperButton) {
                playerMove = "P";
                paperCount++;
            } else if (e.getSource() == scissorsButton) {
                playerMove = "S";
                scissorsCount++;
            }

            int probability = random.nextInt(100) + 1; // 1-100
            String computerMove;
            String strategyName;

            if (probability <= 10) {
                computerMove = cheatStrategy.getMove(playerMove);
                strategyName = "Cheat";
            } else if (probability <= 30) {
                computerMove = leastUsedStrategy.getMove(playerMove);
                strategyName = "Least Used";
            } else if (probability <= 50) {
                computerMove = mostUsedStrategy.getMove(playerMove);
                strategyName = "Most Used";
            } else if (probability <= 70) {
                computerMove = lastUsedStrategy.getMove(playerMove);
                strategyName = "Last Used";
            } else {
                computerMove = randomStrategy.getMove(playerMove);
                strategyName = "Random";
            }

            int result = determineWinner(playerMove, computerMove);

            if (result == 1) {
                playerWins++;
            } else if (result == -1) {
                computerWins++;
            } else {
                ties++;
            }

            String resultMessage = getResultMessage(playerMove, computerMove, result);
            resultsArea.append(resultMessage + " (Computer: " + strategyName + ")\n");
            updateStats();

            lastPlayerMove = playerMove;
        }
    }
}
