package client;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class NetworkClient {
    private final Socket socket;
    private final BufferedReader reader;
    private final PrintWriter writer;
    private final ExecutorService sender = Executors.newSingleThreadExecutor();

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

    // Команды ползунков и запуска уходят в порядке нажатий.
    public void sendLater(String message) {
        sender.execute(() -> {
            sendMessage(message);
            if (writer.checkError()) {
                try {
                    close();
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }
        });
    }

    public void listenForMessages(Consumer<String> onMessage) throws IOException {
        String line;
        while ((line = reader.readLine()) != null) {
            onMessage.accept(line);
        }
    }

    public void close() throws IOException {
        sender.shutdownNow();
        socket.close();
    }

    public static void main(String[] args) {
        try (
                Socket socket = new Socket("localhost", 5002);
                Scanner scanner = new Scanner(System.in)
        ) {
            NetworkClient client = new NetworkClient(socket);

            System.out.println("Connected to server");

            Thread readerThread = new Thread(() -> {
                try {
                    client.listenForMessages(line -> System.out.println("Received: " + line));
                } catch (IOException e) {
                    if (!socket.isClosed()) {
                        System.out.println("Connection closed");
                    }
                }
            });
            readerThread.setDaemon(true);
            readerThread.start();

            while (scanner.hasNextLine()) {
                client.sendMessage(scanner.nextLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
