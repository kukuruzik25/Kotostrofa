package client;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class NetworkClient {
    private final Socket socket;
    private final BufferedReader reader;
    private final PrintWriter writer;

    public NetworkClient(Socket socket) throws IOException {
        this.socket = socket;
        this.reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream(),
                        StandardCharsets.UTF_8));

        this.writer = new PrintWriter(
                socket.getOutputStream(), true,
                StandardCharsets.UTF_8);
    }

    public void sendMessage(String message) {
        writer.println(message);
    }

    public String readMessage() throws IOException {
        return reader.readLine();
    }

    public void listenForMessages() {
        Thread thread = new Thread(() -> {
            try {
                String message;

                while ((message = readMessage()) != null) {
                    System.out.println("Received: " + message);
                }
            } catch (IOException e) {
                if (!socket.isClosed()) {
                    System.out.println("Connection closed");
                }
            }
        });

        thread.setDaemon(true);
        thread.start();
    }

    public void close() throws IOException {
        socket.close();
    }

    public static void main(String[] args) {
        try (
                Socket socket = new Socket("localhost", 5002);
                Scanner scanner = new Scanner(System.in)
        ) {
            NetworkClient client = new NetworkClient(socket);

            System.out.println("Connected to server");

            client.listenForMessages();

            while (scanner.hasNextLine()) {
                client.sendMessage(scanner.nextLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}