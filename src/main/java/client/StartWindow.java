package client;

import common.Creature;
import common.GameConfig;
import common.GameText;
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
import javafx.scene.layout.HBox;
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
    private boolean firstPlayer;
    private ResultPanel resultPanel;
    private int chaos;
    private String catalog = "-";
    private VBox actions;
    private GeneticWindow geneticWindow;
    private NetworkClient activeClient;
    private EngineerWindow engineerWindow;
    private Label conditions;
    private Label details;
    private EggPanel egg;
    private OrderPanel panel;
    private AnomalyPanel anomalyPanel;

    @Override
    public void start(Stage stage) {
        Label title = new Label("Котастрофа");
        title.getStyleClass().add("title");
        Label subtitle = new Label("НИИ ИМЕНИ МЯУ");
        subtitle.getStyleClass().add("subtitle");
        HBox heading = new HBox(14);
        heading.setAlignment(Pos.CENTER);
        CreaturePicture mascot = new CreaturePicture(GameConfig.getCreatureById("UNKNOWN"), 92);
        if (mascot.getImage() != null) heading.getChildren().add(mascot);
        heading.getChildren().add(new VBox(2, subtitle, title));

        Label nameLabel = new Label("Имя игрока");
        nameField = new TextField();
        nameField.setPromptText("Например, Мявр");

        Label addressLabel = new Label("Адрес сервера");
        addressField = new TextField("localhost");

        status = new Label();
        status.setWrapText(true);
        status.setStyle("-fx-text-fill: #ffd28c;");
        status.managedProperty().bind(status.textProperty().isNotEmpty());
        connectButton = new Button("Подключиться");
        connectButton.getStyleClass().add("primary");
        nameField.setOnAction(event -> connectButton.fire());
        addressField.setOnAction(event -> connectButton.fire());
        connectButton.setOnAction(event -> connectToServer());

        Button rulesButton = new Button("Правила игры");

        Button catalogButton = new Button("Каталог существ");
        catalogButton.setMaxWidth(Double.MAX_VALUE);
        catalogButton.disableProperty().bind(connectButton.disableProperty());

        catalogButton.setOnAction(event -> {
            CatalogPanel cards = new CatalogPanel(() -> root.getChildren().setAll(form));
            root.getChildren().setAll(cards);
        });

        Label rules = new Label("Выполните 3 заказа из 5 и не допускайте 100% хаоса. "
                + "Генетик выбирает два образца ДНК, инженер следит за условиями. "
                + "На ответ при аномалии даётся " + GameConfig.ANOMALY_TIME + " с. "
                + "После заказа вы меняетесь ролями.");
        rules.setStyle("-fx-font-size: 14px; -fx-text-fill: #d7ccef;");
        rules.setWrapText(true);
        rules.setVisible(false);
        rules.managedProperty().bind(rules.visibleProperty());

        rulesButton.setOnAction(event -> {
            rules.setVisible(!rules.isVisible());
            rulesButton.setText(rules.isVisible() ? "Скрыть правила" : "Правила игры");
        });

        form = new VBox(8, heading, nameLabel, nameField, addressLabel, addressField,
                connectButton, status, rulesButton, rules, catalogButton);
        form.setMaxWidth(470);
        form.setPadding(new Insets(18, 30, 20, 30));
        form.setAlignment(Pos.CENTER_LEFT);
        form.getStyleClass().add("card");
        connectButton.setMaxWidth(Double.MAX_VALUE);
        rulesButton.setMaxWidth(Double.MAX_VALUE);

        root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(12));
        root.setFillWidth(true);

        stage.setTitle("Котастрофа — НИИ имени Мяу");
        Scene scene = new Scene(root, 720, 600);
        var css = getClass().getResource("/game.css");
        if (css != null) scene.getStylesheets().add(css.toExternalForm());
        stage.setScene(scene);
        stage.setMinWidth(590);
        stage.setMinHeight(580);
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
                        runIfCurrent(connection, () -> processMessage(line, client)));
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

    private void processMessage(String line, NetworkClient client) {
        Message message;
        try {
            message = Message.parse(line);
        } catch (IllegalArgumentException e) {
            disconnect("Не удалось разобрать ответ сервера.");
            return;
        }

        String[] data = message.getData();
        if (message.getType() == MessageType.ERROR) {
            if (data.length > 0 && data[0].equals("NO_ACTIVE_ANOMALY")) return;
            if (conditions != null && data.length > 0 && data[0].equals("WRONG_PHASE")) return;
            if (geneticWindow != null && data.length > 0 && data[0].equals("BAD_DNA")) {
                geneticWindow.showError();
            } else if (data.length > 0 && data[0].equals("ROOM_FULL")) {
                disconnect("В игре уже два игрока.");
            } else if (role != null) {
                disconnect("Сервер отклонил действие. Подключись заново.");
            } else {
                disconnect("Сервер отклонил подключение. Проверь имя.");
            }
        } else if (message.getType() == MessageType.RESULT && data.length >= 4) {
            Creature creature = GameConfig.getCreatureById(data[2]);
            if (creature == null || panel == null) {
                disconnect("Не удалось получить результат заказа.");
                return;
            }
            if (egg != null) egg.stop();
            resultPanel = new ResultPanel(client, data[0], creature, data[3]);
            panel.showResult();
            panel.getChildren().remove(anomalyPanel);
            actions.getChildren().setAll(resultPanel);
        } else if (message.getType() == MessageType.GAME_OVER) {
            if (data.length >= 3 && (data[2].equals("CHAOS_LIMIT") || data[2].equals("ORDERS_DONE"))) {
                try {
                    showEnding(data[0].equals("WIN"), Integer.parseInt(data[1]), data[2]);
                } catch (NumberFormatException e) {
                    disconnect("Не удалось прочитать итог партии.");
                }
            } else {
                disconnect("Второй игрок отключился.");
            }
        } else if (message.getType() == MessageType.ROLE) {
            if (data.length != 2 || (!data[1].equals("GENETIC") && !data[1].equals("ENGINEER"))) {
                disconnect("Не удалось определить роль.");
                return;
            }
            firstPlayer = data[0].equals("1");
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
            showOrder(client, data[0], order);
        } else if (message.getType() == MessageType.STATE_UPDATE && data.length > 0) {
            if (panel != null && data.length >= 18) {
                catalog = data[14];
                try {
                    chaos = Integer.parseInt(data[3]);
                    panel.updateChaos(chaos);
                } catch (NumberFormatException e) {
                    disconnect("Не удалось прочитать уровень хаоса.");
                    return;
                }
                if (resultPanel != null) {
                    boolean ready1 = data[12].equals("1");
                    boolean ready2 = data[13].equals("1");
                    resultPanel.update(data[2], firstPlayer ? ready1 : ready2, firstPlayer ? ready2 : ready1);
                    return;
                }
                anomalyPanel.update(data[10], data[11], data[16]);
            }
            if (data[0].equals("WAITING")) {
                status.setText("Ждём второго игрока…");
            } else if (data.length >= 18 && !data[7].equals("-")
                    && (data[0].equals("PREPARATION") || data[0].equals("INCUBATION"))) {
                if (conditions == null) {
                    showCreature(data);
                }
                if (conditions == null) return;
                boolean running = data[0].equals("INCUBATION");
                String phase = running ? "Инкубация" : "Настройка инкубатора";
                conditions.setText(phase + "   •   " + data[8] + " °C   •   " + data[9] + " %");
                if (running) {
                    try {
                        showIncubation(Integer.parseInt(data[4]));
                    } catch (NumberFormatException e) {
                        disconnect("Не удалось прочитать время инкубации.");
                    }
                }
            }
        }
    }

    private void showOrder(NetworkClient client, String round, Order order) {
        resultPanel = null;
        if (egg != null) egg.stop();
        egg = null;
        activeClient = client;
        engineerWindow = null;
        conditions = null;
        panel = new OrderPanel(role, round, order);
        panel.setCatalogAction(() -> showCatalog(catalog));
        anomalyPanel = new AnomalyPanel(client, role, round);
        actions = new VBox(6);
        geneticWindow = null;
        if (role.equals("GENETIC")) {
            geneticWindow = new GeneticWindow(client, round);
            actions.getChildren().add(geneticWindow);
        } else {
            Label waiting = new Label("Ждём, пока генетик выберет ДНК…");
            waiting.setStyle("-fx-text-fill: #86ead5;");
            waiting.setWrapText(true);
            actions.getChildren().add(waiting);
        }
        panel.getChildren().addAll(actions, anomalyPanel);
        root.getChildren().setAll(panel);
    }

    private void showCreature(String[] data) {
        String first = GameConfig.DNA_NAMES.get(data[5]);
        String second = GameConfig.DNA_NAMES.get(data[6]);
        Creature creature = GameConfig.getCreatureById(data[7]);
        if (actions == null || first == null || second == null || creature == null) {
            disconnect("Не удалось получить результат смешивания.");
            return;
        }

        String description = creature.getDescription();
        if (data[7].equals("UNKNOWN")) {
            try {
                description = GameText.getUnknownMessage(Integer.parseInt(data[17]));
            } catch (NumberFormatException e) {
            }
        }
        Label result = new Label(first + " + " + second + " → " + creature.getName());
        result.setWrapText(true);
        result.setStyle("-fx-text-fill: #86ead5; -fx-font-weight: bold;");
        details = new Label(description);
        details.setWrapText(true);
        details.setStyle("-fx-text-fill: #eee7ff;");
        conditions = new Label();
        conditions.setStyle("-fx-text-fill: #cfb3ff;");
        actions.getChildren().setAll(result, details, conditions);
        if (role.equals("ENGINEER")) {
            try {
                engineerWindow = new EngineerWindow(activeClient, data[1], creature,
                        Integer.parseInt(data[8]), Integer.parseInt(data[9]));
                actions.getChildren().add(engineerWindow);
            } catch (NumberFormatException e) {
                disconnect("Не удалось прочитать параметры инкубатора.");
            }
        }
        geneticWindow = null;
    }

    private void showIncubation(int seconds) {
        if (egg == null) {
            if (root.getChildren().getFirst() != panel) root.getChildren().setAll(panel);
            panel.showIncubation();
            egg = new EggPanel();
            actions.getChildren().set(actions.getChildren().indexOf(details), egg);
            if (engineerWindow != null) engineerWindow.showRunning();
        }
        egg.update(seconds);
    }

    private void showCatalog(String opened) {
        var previous = root.getChildren().getFirst();
        CatalogPanel cards = new CatalogPanel(opened, () -> root.getChildren().setAll(previous));
        root.getChildren().setAll(cards);
    }

    private void showEnding(boolean won, int score, String reason) {
        String finalCatalog = catalog;
        EndingPanel ending = new EndingPanel(won, score, chaos, reason, resultPanel,
                () -> root.getChildren().setAll(form), () -> showCatalog(finalCatalog));
        closeSession();
        status.setText("");
        root.getChildren().setAll(ending);
    }

    private void disconnect(String reason) {
        closeSession();
        root.getChildren().setAll(form);
        status.setText(reason);
    }

    private void closeSession() {
        catalog = "-";
        chaos = 0;
        resultPanel = null;
        panel = null;
        anomalyPanel = null;
        engineerWindow = null;
        conditions = null;
        actions = null;
        geneticWindow = null;
        role = null;
        setBusy(false);
        try {
            stop();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        activeClient = null;
        egg = null;
        details = null;
        socket = null;
    }

    private void setBusy(boolean busy) {
        nameField.setDisable(busy);
        addressField.setDisable(busy);
        connectButton.setDisable(busy);
    }

    @Override
    public void stop() throws IOException {
        if (egg != null) egg.stop();
        if (activeClient != null) {
            activeClient.close();
        } else if (socket != null) {
            socket.close();
        }
    }
}
