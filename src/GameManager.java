import java.util.*;

public class GameManager {
    private Game currentGame;
    private static final Random random = new Random();

    public Game newGame() {
        currentGame = new Game();
        return currentGame;
    }

    public Game makeMove(int position, char player) {
        if (currentGame == null) {
            throw new RuntimeException("No active game. Start a new game first.");
        }
        if (position < 0 || position > 8) {
            throw new RuntimeException("Invalid position. Must be between 0 and 8.");
        }
        if (player != ' ' && player != currentGame.getCurrentPlayer()) {
            throw new RuntimeException("It is not player " + player + "'s turn.");
        }

        int row = position / 3;
        int col = position % 3;
        if (!currentGame.makeMove(row, col)) {
            throw new RuntimeException("Invalid move");
        }
        return currentGame;
    }

    public Game makeAIMove(String difficulty) {
        if (currentGame == null) {
            throw new RuntimeException("No active game. Start a new game first.");
        }
        if (currentGame.isGameOver()) {
            throw new RuntimeException("Game is already over");
        }

        String level = (difficulty == null) ? "hard" : difficulty.toLowerCase();
        int[] move = selectAIMove(level);
        if (move != null) {
            currentGame.makeMove(move[0], move[1]);
        }
        return currentGame;
    }

    private int[] selectAIMove(String difficulty) {
        switch (difficulty) {
            case "easy":
                return getEasyMove();
            case "medium":
                return getMediumMove();
            case "hard":
            default:
                return getHardMove();
        }
    }

    // Easy: Random move
    private int[] getEasyMove() {
        List<int[]> empty = currentGame.getEmptyCells();
        if (empty.isEmpty()) {
            return null;
        }
        return empty.get(random.nextInt(empty.size()));
    }

    // Medium: Block or win, otherwise random
    private int[] getMediumMove() {
        // Try to win
        int[] winningMove = findWinningMove('O');
        if (winningMove != null) {
            return winningMove;
        }
        // Block player from winning
        int[] blockingMove = findWinningMove('X');
        if (blockingMove != null) {
            return blockingMove;
        }
        // Otherwise random
        return getEasyMove();
    }

    // Hard: Full Minimax algorithm
    private int[] getHardMove() {
        int[] bestMove = null;
        int bestScore = Integer.MIN_VALUE;

        for (int[] move : currentGame.getEmptyCells()) {
            Game newGame = new Game(currentGame);
            newGame.makeMove(move[0], move[1]);
            int score = minimax(newGame, 0, false);
            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }
        return bestMove;
    }

    private int[] findWinningMove(char player) {
        for (int[] move : currentGame.getEmptyCells()) {
            Game testGame = new Game(currentGame);
            testGame.makeMove(move[0], move[1], player);
            if (testGame.isGameOver() && testGame.getWinner() == player) {
                return move;
            }
        }
        return null;
    }

    private int minimax(Game game, int depth, boolean isMaximizing) {
        char winner = checkResult(game);
        if (winner == 'O') return 10 - depth;
        if (winner == 'X') return depth - 10;
        if (winner == 'D') return 0;

        if (isMaximizing) {
            int best = Integer.MIN_VALUE;
            for (int[] move : game.getEmptyCells()) {
                Game newGame = new Game(game);
                newGame.makeMove(move[0], move[1]);
                int score = minimax(newGame, depth + 1, false);
                best = Math.max(best, score);
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int[] move : game.getEmptyCells()) {
                Game newGame = new Game(game);
                newGame.makeMove(move[0], move[1]);
                int score = minimax(newGame, depth + 1, true);
                best = Math.min(best, score);
            }
            return best;
        }
    }

    private char checkResult(Game game) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (game.getCell(i, 0) != ' ' &&
                game.getCell(i, 0) == game.getCell(i, 1) &&
                game.getCell(i, 1) == game.getCell(i, 2)) {
                return game.getCell(i, 0);
            }
        }
        // Check columns
        for (int i = 0; i < 3; i++) {
            if (game.getCell(0, i) != ' ' &&
                game.getCell(0, i) == game.getCell(1, i) &&
                game.getCell(1, i) == game.getCell(2, i)) {
                return game.getCell(0, i);
            }
        }
        // Check diagonals
        if (game.getCell(0, 0) != ' ' &&
            game.getCell(0, 0) == game.getCell(1, 1) &&
            game.getCell(1, 1) == game.getCell(2, 2)) {
            return game.getCell(0, 0);
        }
        if (game.getCell(0, 2) != ' ' &&
            game.getCell(0, 2) == game.getCell(1, 1) &&
            game.getCell(1, 1) == game.getCell(2, 0)) {
            return game.getCell(0, 2);
        }
        // Check for draw
        if (game.getMovesMade() == 9) {
            return 'D';
        }
        return ' ';
    }

    public Game getCurrentGame() {
        return currentGame;
    }
}