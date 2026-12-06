# Tic Tac Toe - College Project

A simple Tic Tac Toe web game with Java backend featuring 1v1 offline mode and AI opponents with three difficulty levels.

## Features

- **1v1 Offline Mode**: Two players can play locally on the same device
- **AI Bot**: Play against an AI with three difficulty levels:
  - **Easy**: AI makes random legal moves
  - **Medium**: AI tries to win and blocks player from winning, otherwise random
  - **Hard**: AI uses the minimax algorithm for optimal play (unbeatable)

## Project Structure

```
├── TicTacToeBackend.java  # Main Java HTTP server
├── Game.java              # Game state class
├── GameManager.java       # Game manager with AI logic
├── MoveRequest.java       # Request class for player moves
├── AIRequest.java         # Request class for AI moves
├── index.html             # Web frontend
└── README.md              # This file
```

## Requirements

- Java JDK 8 or later
- No external dependencies (uses only Java standard library)

## Compilation and Running

### Step 1: Compile the Java code

Open a terminal in the project folder and compile all Java files:

```bash
javac *.java
```

This will create the following class files:
- TicTacToeBackend.class
- Game.class
- GameManager.class
- MoveRequest.class
- AIRequest.class

### Step 2: Run the server

```bash
java TicTacToeBackend
```

You should see the message: `Tic Tac Toe Server running on port 8080`

### Step 3: Open the game in your browser

Open `index.html` in your web browser, or navigate to:
```
file:///path/to/index.html
```

## How to Play

### Game Modes

1. **Startup Screen**: Choose between:
   - **1v1 Offline**: Play against a friend on the same computer
   - **Play vs AI**: Play against the computer (choose difficulty first)

2. **During Gameplay**:
   - Click on any empty cell to make your move
   - In 1v1 mode, the game alternates between X and O
   - In AI mode, you play first (always X), then the AI responds

3. **Game End**:
   - When a player wins (3 in a row), the game ends
   - If the board fills without a winner, it's a draw
   - Click "New Game" to restart

### AI Difficulty Levels

- **Easy**: The AI makes random moves. Good for beginners and practice.
- **Medium**: The AI is smarter - it will block your winning moves and try to win itself. If neither can win, it makes random moves.
- **Hard**: The AI uses the minimax algorithm, making it unbeatable. You can only win if the AI makes a mistake.

## API Endpoints

The backend provides the following REST endpoints:

### POST /new-game
Creates a new game.

**Response**: Game state as JSON
```json
{
  "board": [[" "," "," "],[" "," "," "],[" "," "," "]],
  "currentPlayer": "X",
  "gameOver": false,
  "winner": " ",
  "movesMade": 0
}
```

### POST /move
Makes a player move.

**Request Body**:
```json
{
  "position": 4,
  "player": "X"
}
```
Position is 0-8 (row-major order from top-left to bottom-right)

### POST /ai-move
Makes an AI move.

**Request Body**:
```json
{
  "difficulty": "hard"
}
```

### GET /board
Gets the current game state.

## Technical Details

### Backend Architecture
- **HttpServer**: Java's built-in lightweight HTTP server
- **No External Dependencies**: Uses only the Java standard library
- **Stateless Design**: Each request contains all necessary information

### Frontend Architecture
- **Vanilla JavaScript**: No frameworks, pure HTML/CSS/JS
- **Fetch API**: Communicates with backend via REST
- **Responsive Design**: Works on desktop and mobile devices

### AI Implementation

The AI uses different strategies based on difficulty:

1. **Easy**: Simple random selection from available moves
2. **Medium**: Looks one move ahead - wins if possible, blocks opponent's winning move
3. **Hard**: Full minimax algorithm with depth consideration - guarantees optimal play

## Tips for Your Project Report

1. **Game Logic**: Clean separation between game state (Game.java) and game management (GameManager.java)

2. **REST API**: Simple and intuitive API design for the frontend-backend communication

3. **AI Algorithms**: Different algorithms for different difficulty levels, demonstrating understanding of decision trees and game theory

4. **Minimax Algorithm**: Implement with backtracking - the hard AI explores all possible game states to find the optimal move

5. **User Experience**: Clean UI with visual feedback for current player and game status

## Possible Extensions

For extra credit or additional marks, consider:
- Add a timer for each player
- Implement a scoring system
- Add animations for move transitions
- Store game history locally
- Add sound effects
- Implement an online multiplayer mode with WebSocket

## License

This is a college project - feel free to modify and use as learning material.

## Author

College project by: AMAN CHAURASIA
