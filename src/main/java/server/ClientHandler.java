package server;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CopyOnWriteArrayList;

public class ClientHandler extends Thread {
    private static final CopyOnWriteArrayList<ClientHandler> clients =
            new CopyOnWriteArrayList<>();

    private final Socket socket;
    private PrintWriter writer;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                Socket clientSocket = socket;
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream(),
                                StandardCharsets.UTF_8));
                PrintWriter writer = new PrintWriter(
                        clientSocket.getOutputStream(), true,
                        StandardCharsets.UTF_8)
        ) {
            this.writer = writer;
            clients.add(this);

            System.out.println("Client connected");

            String message;

            while ((message = reader.readLine()) != null) {
                System.out.println("Received: " + message);
                broadcastMessage(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            clients.remove(this);
            System.out.println("Client disconnected");
        }
    }

    private void broadcastMessage(String message) {
        for (ClientHandler client : clients) {
            if (client != this) {
                client.writer.println(message);
            }
        }
    }
}