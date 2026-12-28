package server;

import common.GameState;
import common.Message;
import common.MessageType;
import common.GameConfig;
import common.Order;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
    private final List<ClientHandler> players = new ArrayList<>();
    private GameState gameState = new GameState();
    private List<Order> orders = List.of();

    public synchronized void join(ClientHandler player) {
        if (players.contains(player)) {
            player.sendMessage(new Message(MessageType.ERROR, "WRONG_PHASE"));
            return;
        }

        if (players.size() >= 2) {
            player.sendMessage(new Message(MessageType.ERROR, "ROOM_FULL"));
            player.close();
            return;
        }

        players.add(player);

        if (players.size() == 2) {
            startGame();
        } else {
            sendState();
        }
    }

    private void startGame() {
        gameState.startGame();

        orders = GameConfig.selectOrders();

        players.get(0).sendMessage(new Message(MessageType.ROLE, "1", "GENETIC"));

        players.get(1).sendMessage(new Message(MessageType.ROLE, "2", "ENGINEER"));

        broadcast(new Message(MessageType.ORDER, "1", orders.get(0).getId()));

        sendState();
    }

    public synchronized boolean isJoined(ClientHandler player) {
        return players.contains(player);
    }

    public synchronized void disconnect(ClientHandler player) {
        if (!players.remove(player)) {
            return;
        }

        for (ClientHandler other : players) {
            other.sendMessage(new Message(MessageType.GAME_OVER, "ABORTED", "0", "DISCONNECTED"));

            other.close();
        }

        players.clear();
        gameState = new GameState();
    }

    private void sendState() {
        broadcast(gameState.toMessage(players.size()));
    }

    private void broadcast(Message message) {
        for (ClientHandler player : players) {
            player.sendMessage(message);
        }
    }
}