import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class TicTacToeBackend {
    private static final int PORT = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
    private static GameManager gameManager = new GameManager();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        server.createContext("/new-game", TicTacToeBackend::handleNewGame);
        server.createContext("/move", TicTacToeBackend::handleMove);
        server.createContext("/ai-move", TicTacToeBackend::handleAIMove);
        server.createContext("/board", TicTacToeBackend::handleGetBoard);
        server.setExecutor(null);

        System.out.println("Tic Tac Toe Server running on port " + PORT);
        server.start();
    }

    private static void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }

    private static boolean handlePreflight(HttpExchange exchange) throws IOException {
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            addCorsHeaders(exchange);
            exchange.sendResponseHeaders(204, -1);
            return true;
        }
        return false;
    }

    private static void handleNewGame(HttpExchange exchange) throws IOException {
        if (handlePreflight(exchange)) return;

        if ("POST".equals(exchange.getRequestMethod())) {
            Game newGame = gameManager.newGame();
            sendJsonResponse(exchange, newGame.toJson());
        } else {
            sendErrorResponse(exchange, 405, "Method not allowed");
        }
    }

    private static void handleMove(HttpExchange exchange) throws IOException {
        if (handlePreflight(exchange)) return;

        if ("POST".equals(exchange.getRequestMethod())) {
            try {
                String body = readRequestBody(exchange);
                MoveRequest request = MoveRequest.fromJson(body);
                Game game = gameManager.makeMove(request.position, request.player);
                sendJsonResponse(exchange, game.toJson());
            } catch (Exception e) {
                sendErrorResponse(exchange, 400, e.getMessage());
            }
        } else {
            sendErrorResponse(exchange, 405, "Method not allowed");
        }
    }

    private static void handleAIMove(HttpExchange exchange) throws IOException {
        if (handlePreflight(exchange)) return;

        if ("POST".equals(exchange.getRequestMethod())) {
            try {
                String body = readRequestBody(exchange);
                AIRequest request = AIRequest.fromJson(body);
                Game game = gameManager.makeAIMove(request.difficulty);
                sendJsonResponse(exchange, game.toJson());
            } catch (Exception e) {
                sendErrorResponse(exchange, 400, e.getMessage());
            }
        } else {
            sendErrorResponse(exchange, 405, "Method not allowed");
        }
    }

    private static void handleGetBoard(HttpExchange exchange) throws IOException {
        if (handlePreflight(exchange)) return;

        if ("GET".equals(exchange.getRequestMethod())) {
            Game game = gameManager.getCurrentGame();
            if (game != null) {
                sendJsonResponse(exchange, game.toJson());
            } else {
                sendErrorResponse(exchange, 404, "No active game. Start a new game first.");
            }
        } else {
            sendErrorResponse(exchange, 405, "Method not allowed");
        }
    }

    private static String readRequestBody(HttpExchange exchange) throws IOException {
        try (InputStream is = exchange.getRequestBody()) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static void sendJsonResponse(HttpExchange exchange, String json) throws IOException {
        addCorsHeaders(exchange);
        byte[] response = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, response.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response);
        }
    }

    private static void sendErrorResponse(HttpExchange exchange, int code, String message) throws IOException {
        addCorsHeaders(exchange);
        String safeMessage = (message == null) ? "Unknown error" : message.replace("\"", "\\\"");
        String json = "{\"error\": \"" + safeMessage + "\"}";
        byte[] response = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(code, response.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response);
        }
    }
}