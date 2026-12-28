package server;

import common.Message;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ClientHandler extends Thread {
    private final Socket socket;
    private final MessageHandler messageHandler;
    private PrintWriter writer;

    public ClientHandler(Socket socket,
                         MessageHandler messageHandler) {
        this.socket = socket;
        this.messageHandler = messageHandler;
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

            System.out.println("Client connected");

            String message;

            while ((message = reader.readLine()) != null) {
                System.out.println("Received: " + message);
                messageHandler.handle(this, message);
            }
        } catch (IOException e) {
            if (!socket.isClosed()) {
                e.printStackTrace();
            }
        } finally {
            messageHandler.disconnect(this);
            System.out.println("Client disconnected");
        }
    }

    public void sendMessage(Message message) {
        writer.println(message.toString());

        if (writer.checkError()) {
            close();
        }
    }

    public void close() {
        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}