package client;

import common.GameConfig;
import common.Message;
import common.MessageType;
import common.Order;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class StartWindow extends Application {
    private Socket socket;
    private TextField nameField;
    private TextField addressField;
    private Button connectButton;
    private Label status;
    private VBox root;
    private VBox form;
    private String role;

    @Override
    public void start(Stage stage) {
        Label title = new Label("Котастрофа");
        title.setStyle("-fx-text-fill: #e0caff; -fx-font-size: 32px; -fx-font-weight: bold;");

        Label nameLabel = new Label("Имя игрока");
        nameField = new TextField();
        nameField.setPromptText("Например, Мявр");

        Label addressLabel = new Label("Адрес сервера");
        addressField = new TextField("localhost");

        status = new Label();
        status.setWrapText(true);
        connectButton = new Button("Подключиться");
        connectButton.setOnAction(event -> connectToServer());

        Button rulesButton = new Button("Правила игры");
        Label rules = new Label("- Выполните вместе хотя бы 3 заказа из 5.\n"
                + "- Генетик выбирает два образца ДНК, инженер настраивает инкубатор.\n"
                + "- После каждого заказа вы меняетесь ролями.\n"
                + "- Если хаос достиг 100% - вы проигрываете.");
        rules.setWrapText(true);
        rules.setVisible(false);
        rules.managedProperty().bind(rules.visibleProperty());

        rulesButton.setOnAction(event -> {
            rules.setVisible(!rules.isVisible());
            rulesButton.setText(rules.isVisible() ? "Скрыть правила" : "Правила игры");
        });

        form = new VBox(10, title, nameLabel, nameField, addressLabel, addressField,
                connectButton, status, rulesButton, rules);
        form.setMaxWidth(360);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setStyle("-fx-base: #493768; -fx-font-size: 15px;");
        connectButton.setMaxWidth(Double.MAX_VALUE);
        rulesButton.setMaxWidth(Double.MAX_VALUE);

        root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.setStyle("-fx-background-color: #211a33;");

        stage.setTitle("Котастрофа — НИИ имени Мяу");
        stage.setScene(new Scene(root, 640, 560));
        stage.setMinWidth(400);
        stage.setMinHeight(620);
        stage.show();
    }

    private void connectToServer() {
        String name = nameField.getText().strip();
        String address = addressField.getText().strip();

        if (name.isEmpty() || address.isEmpty()) {
            status.setText("Введи имя и адрес сервера.");
            return;
        }
        if (!name.matches("[\\p{L}\\p{N} _-]{1,20}")) {
            status.setText("Имя до 20 символов. Можно использовать буквы, цифры, пробел, _ и -.");
            return;
        }

        setBusy(true);
        status.setText("Подключаемся…");
        Socket connection = new Socket();
        socket = connection;

        Thread readerThread = new Thread(() -> {
            try (connection) {
                connection.connect(new InetSocketAddress(address, 5002), 5000);
                NetworkClient client = new NetworkClient(connection);
                client.sendMessage("JOIN:" + name);

                client.listenForMessages(line ->
                        runIfCurrent(connection, () -> processMessage(line)));
                runIfCurrent(connection, () -> disconnect("Соединение с сервером закрыто."));
            } catch (IOException e) {
                String reason = connection.isConnected()
                        ? "Связь с сервером потеряна."
                        : "Не удалось подключиться. Проверь адрес и запуск сервера.";
                runIfCurrent(connection, () -> disconnect(reason));
            }
        });
        readerThread.setDaemon(true);
        readerThread.start();
    }

    private void runIfCurrent(Socket connection, Runnable action) {
        Platform.runLater(() -> {
            if (socket == connection) {
                action.run();
            }
        });
    }

    private void processMessage(String line) {
        Message message;
        try {
            message = Message.parse(line);
        } catch (IllegalArgumentException e) {
            disconnect("Не удалось разобрать ответ сервера.");
            return;
        }

        String[] data = message.getData();
        if (message.getType() == MessageType.ERROR) {
            if (data.length > 0 && data[0].equals("ROOM_FULL")) {
                disconnect("В игре уже два игрока.");
            } else {
                disconnect("Сервер отклонил подключение. Проверь имя.");
            }
        } else if (message.getType() == MessageType.GAME_OVER) {
            disconnect("Второй игрок отключился.");
        } else if (message.getType() == MessageType.ROLE) {
            if (data.length != 2 || (!data[1].equals("GENETIC") && !data[1].equals("ENGINEER"))) {
                disconnect("Не удалось определить роль.");
                return;
            }
            role = data[1];
        } else if (message.getType() == MessageType.ORDER) {
            if (role == null || data.length != 2) {
                disconnect("Не хватает данных для начала заказа.");
                return;
            }
            Order order = GameConfig.getOrderById(data[1]);
            if (order == null) {
                disconnect("Неизвестный заказ. Проверь версию игры.");
                return;
            }
            root.getChildren().setAll(new OrderPanel(role, data[0], order));
        } else if (message.getType() == MessageType.STATE_UPDATE && data.length > 0) {
            if (data[0].equals("WAITING")) {
                status.setText("Ждём второго игрока…");
            }
        }
    }

    private void disconnect(String reason) {
        role = null;
        root.getChildren().setAll(form);
        status.setText(reason);
        setBusy(false);
        try {
            socket.close();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        socket = null;
    }

    private void setBusy(boolean busy) {
        nameField.setDisable(busy);
        addressField.setDisable(busy);
        connectButton.setDisable(busy);
    }

    @Override
    public void stop() throws IOException {
        if (socket != null) {
            socket.close();
        }
    }
}
