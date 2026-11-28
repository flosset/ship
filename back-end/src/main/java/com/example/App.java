package com.example;

import java.io.IOException;
import java.util.Map;
import fi.iki.elonen.NanoHTTPD;

/**
 * NanoHTTPD web server for Christopher Columbus Adventure.
 * Listens on http://localhost:8080 and routes HTTP requests to the Game.
 */
public class App extends NanoHTTPD {

    private Game game;

    public static void main(String[] args) {
        try {
            new App();
        } catch (IOException ioe) {
            System.err.println("Couldn't start server:\n" + ioe);
        }
    }

    public App() throws IOException {
        super(8080);
        this.game = new Game();
        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("Server running at http://localhost:8080/");
    }

    @Override
    public synchronized Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Map<String, String> params = session.getParms();

        switch (uri) {
            case "/newgame":
                this.game = new Game();
                break;
            case "/move":
                String direction = params.get("dir");
                if (direction != null) {
                    switch (direction.toLowerCase()) {
                        case "north":
                            this.game.goNorth();
                            break;
                        case "south":
                            this.game.goSouth();
                            break;
                        case "east":
                            this.game.goEast();
                            break;
                        case "west":
                            this.game.goWest();
                            break;
                        default:
                            return newFixedLengthResponse(Response.Status.BAD_REQUEST, "text/plain", "Invalid direction: " + direction);
                    }
                } else {
                    return newFixedLengthResponse(Response.Status.BAD_REQUEST, "text/plain", "Missing 'dir' parameter");
                }
                break;
            case "/state":
                break;
            default:
                return newFixedLengthResponse(Response.Status.NOT_FOUND, "text/plain", "Not Found");
        }
        // Convert current game state to JSON and return it with JSON content type
        String json = GameState.forGame(this.game).toJson();
        return newFixedLengthResponse(Response.Status.OK, "application/json", json);
    }
}
