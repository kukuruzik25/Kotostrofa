package server;

import common.Message;
import common.MessageType;

public class MessageHandler {
    private final GameManager gameManager;

    public MessageHandler(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    public void handle(ClientHandler player, String text) {
        Message message;

        try {
            message = Message.parse(text);
        } catch (IllegalArgumentException e) {
            sendError(player, "BAD_FORMAT");
            return;
        }

        if (message.getType() == MessageType.JOIN) {
            String[] data = message.getData();

            if (data.length != 1) {
                sendError(player, "BAD_FORMAT");
                return;
            }

            String name = data[0];

            if (name.isBlank() ||
                    !name.matches("[\\p{L}\\p{N} _-]{1,20}")) {
                sendError(player, "BAD_NAME");
                return;
            }

            gameManager.join(player);
            return;
        }

        if (!gameManager.isJoined(player)) {
            sendError(player, "NOT_JOINED");
            return;
        }

        sendError(player, "WRONG_PHASE");
    }

    public void disconnect(ClientHandler player) {
        gameManager.disconnect(player);
    }

    private void sendError(ClientHandler player, String reason) {
        player.sendMessage(new Message(MessageType.ERROR, reason));
    }
}