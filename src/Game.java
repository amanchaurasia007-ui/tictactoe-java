import java.util.ArrayList;
import java.util.List;

public class Game {
    private char[][] board;
    private char currentPlayer;
    private boolean gameOver;
    private char winner;
    private int movesMade;

    public Game() {
        board = new char[3][3];
        currentPlayer = 'X';
        gameOver = false;
        winner = ' ';
        movesMade = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public boolean makeMove(int row, int col) {
        return makeMove(row, col, currentPlayer);
    }

    // Used for simulation in minimax
    public boolean makeMove(int row, int col, char player) {
        if (gameOver || row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != ' ') {
            return false;
        }

        board[row][col] = player;
        movesMade++;

        if (checkWin(player)) {
            gameOver = true;
            winner = player;
        } else if (movesMade == 9) {
            gameOver = true;
            winner = 'D'; // Draw
        } else {
            currentPlayer = (player == 'X') ? 'O' : 'X';
        }
        return true;
    }

    private boolean checkWin(char player) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }
        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }

    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"board\":[");
        for (int i = 0; i < 3; i++) {
            if (i > 0) sb.append(",");
            sb.append("[");
            for (int j = 0; j < 3; j++) {
                if (j > 0) sb.append(",");
                sb.append("\"").append(board[i][j]).append("\"");
            }
            sb.append("]");
        }
        sb.append("],");
        sb.append("\"currentPlayer\":\"").append(currentPlayer).append("\",");
        sb.append("\"gameOver\":").append(gameOver).append(",");
        sb.append("\"winner\":\"").append(winner).append("\",");
        sb.append("\"movesMade\":").append(movesMade);
        sb.append("}");
        return sb.toString();
    }

    // Getters
    public char getCell(int row, int col) { return board[row][col]; }
    public char getCurrentPlayer() { return currentPlayer; }
    public boolean isGameOver() { return gameOver; }
    public char getWinner() { return winner; }
    public int getMovesMade() { return movesMade; }

    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ' && !gameOver;
    }

    public List<int[]> getEmptyCells() {
        List<int[]> empty = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    empty.add(new int[]{i, j});
                }
            }
        }
        return empty;
    }

    // For minimax - copy constructor
    public Game(Game other) {
        this.board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            System.arraycopy(other.board[i], 0, this.board[i], 0, 3);
        }
        this.currentPlayer = other.currentPlayer;
        this.gameOver = other.gameOver;
        this.winner = other.winner;
        this.movesMade = other.movesMade;
    }

    public void setCell(int row, int col, char value) {
        board[row][col] = value;
    }

    public void setCurrentPlayer(char player) {
        this.currentPlayer = player;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public void setWinner(char winner) {
        this.winner = winner;
    }

    public void setMovesMade(int movesMade) {
        this.movesMade = movesMade;
    }
}