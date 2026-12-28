package server;

import java.io.IOException;
import java.net.ServerSocket;

public class Server {
    private static final int PORT = 5002;

    public static void main(String[] args) {
        GameManager gameManager = new GameManager();

        MessageHandler messageHandler =
                new MessageHandler(gameManager);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started...");

            while (true) {
                new ClientHandler(
                        serverSocket.accept(),
                        messageHandler
                ).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}