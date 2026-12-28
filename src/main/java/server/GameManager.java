package server;

import common.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class GameManager {

    private final List<ClientHandler> players = new ArrayList<>();

    private GameState gameState = new GameState();

    private final EventManager eventManager = new EventManager();
    private final ChaosManager chaosManager = new ChaosManager();

    private List<Order> orders = List.of();
    private List<Anomaly> anomalies = List.of();

    private final Random random = new Random();

    private Timer timer;


    // Подключение игроков

    public synchronized void join(ClientHandler player) {
        if (players.contains(player)) {
            sendError(player, "WRONG_PHASE");
            return;
        }

        if (players.size() >= 2 ||
                gameState.getPhase().equals("FINISHED")) {
            sendError(player, "ROOM_FULL");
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

        sendRoles();
        sendOrder();
        sendState();
    }

    public synchronized boolean isJoined(ClientHandler player) {
        return players.contains(player);
    }


    // Распределение ролей

    private String getRole(ClientHandler player) {
        int playerNumber = players.indexOf(player) + 1;

        if (gameState.getRound() % 2 == 1) {
            if (playerNumber == 1) {
                return "GENETIC";
            }

            return "ENGINEER";
        }

        if (playerNumber == 1) {
            return "ENGINEER";
        }

        return "GENETIC";
    }

    private void sendRoles() {
        for (int i = 0; i < players.size(); i++) {
            ClientHandler player = players.get(i);

            player.sendMessage(new Message(
                    MessageType.ROLE,
                    String.valueOf(i + 1),
                    getRole(player)
            ));
        }
    }

    private void sendOrder() {
        Order order = orders.get(gameState.getRound() - 1);

        broadcast(new Message(
                MessageType.ORDER,
                String.valueOf(gameState.getRound()),
                order.getId()
        ));
    }


    // Обработка игровых действий

    public synchronized void handleAction(ClientHandler player,
                                          Message message) {
        if (!players.contains(player)) {
            sendError(player, "NOT_JOINED");
            return;
        }

        String[] data = message.getData();

        int expectedLength;

        switch (message.getType()) {
            case SELECT_DNA:
            case FIX_ANOMALY:
                expectedLength = 3;
                break;

            case SET_TEMPERATURE:
            case SET_HUMIDITY:
                expectedLength = 2;
                break;

            case START_INCUBATION:
            case READY:
                expectedLength = 1;
                break;

            default:
                sendError(player, "BAD_FORMAT");
                return;
        }

        if (data.length != expectedLength) {
            sendError(player, "BAD_FORMAT");
            return;
        }

        if (players.size() != 2 ||
                gameState.getPhase().equals("FINISHED")) {
            sendError(player, "WRONG_PHASE");
            return;
        }

        try {
            int round = Integer.parseInt(data[0]);

            if (round != gameState.getRound()) {
                sendError(player, "WRONG_ROUND");
                return;
            }

            switch (message.getType()) {
                case SELECT_DNA:
                    selectDna(player, data[1], data[2]);
                    break;

                case SET_TEMPERATURE:
                    setTemperature(player, Integer.parseInt(data[1]));
                    break;

                case SET_HUMIDITY:
                    setHumidity(player, Integer.parseInt(data[1]));
                    break;

                case START_INCUBATION:
                    startIncubation(player);
                    break;

                case FIX_ANOMALY:
                    fixAnomaly(
                            player,
                            data[1],
                            Integer.parseInt(data[2])
                    );
                    break;

                case READY:
                    ready(player);
                    break;

                default:
                    sendError(player, "BAD_FORMAT");
            }

        } catch (NumberFormatException e) {
            sendError(player, "BAD_VALUE");
        }
    }


    // Выбор ДНК

    private void selectDna(ClientHandler player,
                           String dna1, String dna2) {
        if (!checkRole(player, "GENETIC")) {
            return;
        }

        if (!checkPhase(player, "PREPARATION")) {
            return;
        }

        if (gameState.hasGenome()) {
            sendError(player, "ALREADY_CONFIRMED");
            return;
        }

        if (!GameConfig.isValidDna(dna1) ||
                !GameConfig.isValidDna(dna2)) {
            sendError(player, "BAD_DNA");
            return;
        }

        Creature creature = GameConfig.findCreature(dna1, dna2);

        int unknownMessageId = 0;

        if (creature.getId().equals("UNKNOWN")) {
            unknownMessageId =
                    random.nextInt(GameText.UNKNOWN_MESSAGES.size()) + 1;
        }

        gameState.setGenome(
                dna1,
                dna2,
                creature.getId(),
                unknownMessageId
        );

        sendState();
    }


    // Настройка температуры и влажности

    private boolean canChangeConditions(ClientHandler player) {
        if (!checkRole(player, "ENGINEER")) {
            return false;
        }

        String phase = gameState.getPhase();

        if (!phase.equals("PREPARATION") &&
                !phase.equals("INCUBATION")) {
            sendError(player, "WRONG_PHASE");
            return false;
        }

        return true;
    }

    private void setTemperature(ClientHandler player, int temperature) {
        if (!canChangeConditions(player)) {
            return;
        }

        if (temperature < 20 || temperature > 60) {
            sendError(player, "BAD_VALUE");
            return;
        }

        gameState.setTemperature(temperature);
        sendState();
    }

    private void setHumidity(ClientHandler player, int humidity) {
        if (!canChangeConditions(player)) {
            return;
        }

        if (humidity < 0 || humidity > 100) {
            sendError(player, "BAD_VALUE");
            return;
        }

        gameState.setHumidity(humidity);
        sendState();
    }


    // Запуск инкубации

    private void startIncubation(ClientHandler player) {
        if (!checkRole(player, "ENGINEER")) {
            return;
        }

        if (!checkPhase(player, "PREPARATION")) {
            return;
        }

        if (!gameState.hasGenome()) {
            sendError(player, "WRONG_PHASE");
            return;
        }

        gameState.startIncubation();

        anomalies = eventManager.selectAnomalies();

        sendState();
        startTimer();
    }


    // Таймер инкубации

    private void startTimer() {
        stopTimer();

        Timer newTimer = new Timer(true);
        timer = newTimer;

        newTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                tick(newTimer);
            }
        }, 1000, 1000);
    }

    private void stopTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    private synchronized void tick(Timer currentTimer) {
        if (timer != currentTimer ||
                !gameState.getPhase().equals("INCUBATION")) {
            return;
        }

        gameState.decreaseTime();

        Creature creature =
                GameConfig.getCreatureById(gameState.getCreatureId());

        if (!creature.hasCorrectConditions(
                gameState.getTemperature(),
                gameState.getHumidity())) {

            chaosManager.badConditions(gameState);

            if (checkChaos()) {
                return;
            }
        }

        if (gameState.hasActiveAnomaly()) {
            gameState.decreaseAnomalyTime();

            if (gameState.getAnomalyTime() == 0) {
                gameState.finishAnomaly("TIMEOUT");

                chaosManager.anomalyTimeout(gameState);

                if (checkChaos()) {
                    return;
                }
            }
        }

        if (gameState.getRemainingTime() == 0) {
            finishOrder();
            return;
        }

        int elapsedTime =
                GameConfig.INCUBATION_TIME - gameState.getRemainingTime();

        if (anomalies.size() == 1 && elapsedTime == 5) {
            startAnomaly(anomalies.get(0));
        }

        if (anomalies.size() == 2) {
            if (elapsedTime == 2) {
                startAnomaly(anomalies.get(0));
            }

            if (elapsedTime == 8) {
                startAnomaly(anomalies.get(1));
            }
        }

        sendState();
    }


    // Аномалии

    private void startAnomaly(Anomaly anomaly) {
        gameState.startAnomaly(anomaly.getId());

        broadcast(new Message(
                MessageType.ANOMALY,
                String.valueOf(gameState.getRound()),
                anomaly.getId()
        ));
    }

    private void fixAnomaly(ClientHandler player,
                            String anomalyId, int answer) {

        if (!checkPhase(player, "INCUBATION")) {
            return;
        }

        if (!gameState.hasActiveAnomaly() ||
                !gameState.getAnomalyId().equals(anomalyId)) {
            sendError(player, "NO_ACTIVE_ANOMALY");
            return;
        }

        Anomaly anomaly =
                AnomalyConfig.getAnomalyById(anomalyId);

        if (!checkRole(player, anomaly.getRole())) {
            return;
        }

        if (answer < 1 || answer > 3) {
            sendError(player, "BAD_VALUE");
            return;
        }

        if (eventManager.isCorrectAnswer(anomalyId, answer)) {
            gameState.finishAnomaly("CORRECT");
            chaosManager.correctAnswer(gameState);
        } else {
            gameState.finishAnomaly("WRONG");
            chaosManager.wrongAnswer(gameState);
        }

        if (!checkChaos()) {
            sendState();
        }
    }


    // Завершение заказа

    private void finishOrder() {
        stopTimer();

        Creature creature =
                GameConfig.getCreatureById(gameState.getCreatureId());

        Order order = orders.get(gameState.getRound() - 1);

        boolean correctCreature = order.matchesCreature(creature);

        boolean correctConditions = creature.hasCorrectConditions(
                gameState.getTemperature(),
                gameState.getHumidity()
        );

        boolean success = correctCreature && correctConditions;

        String reason = "OK";

        if (!correctCreature) {
            reason = "WRONG_CREATURE";
        } else if (!correctConditions) {
            reason = "BAD_CONDITIONS";
        }

        gameState.finishOrder(success);

        if (!success) {
            chaosManager.failedOrder(gameState);
        }

        broadcast(new Message(
                MessageType.RESULT,
                String.valueOf(gameState.getRound()),
                success ? "SUCCESS" : "FAIL",
                creature.getId(),
                reason
        ));

        if (checkChaos()) {
            return;
        }

        if (gameState.getRound() == GameConfig.TOTAL_ORDERS) {
            String result;

            if (gameState.getSuccessfulOrders() >= 3) {
                result = "WIN";
            } else {
                result = "LOSE";
            }

            finishGame(result, "ORDERS_DONE");
            return;
        }

        sendState();
    }


    // Переход к следующему заказу

    private void ready(ClientHandler player) {
        if (!checkPhase(player, "RESULT")) {
            return;
        }

        int playerNumber = players.indexOf(player) + 1;

        if (gameState.isReady(playerNumber)) {
            sendError(player, "ALREADY_CONFIRMED");
            return;
        }

        gameState.setReady(playerNumber);

        if (gameState.bothReady()) {
            gameState.nextRound();

            sendRoles();
            sendOrder();
        }

        sendState();
    }


    // Завершение партии

    private boolean checkChaos() {
        if (chaosManager.isLimitReached(gameState)) {
            finishGame("LOSE", "CHAOS_LIMIT");
            return true;
        }

        return false;
    }

    private void finishGame(String result, String reason) {
        stopTimer();

        gameState.finishGame();

        sendState();

        broadcast(new Message(
                MessageType.GAME_OVER,
                result,
                String.valueOf(gameState.getSuccessfulOrders()),
                reason
        ));
    }


    // Отключение игрока

    public synchronized void disconnect(ClientHandler player) {
        if (!players.remove(player)) {
            return;
        }

        if (gameState.getPhase().equals("FINISHED")) {
            if (players.isEmpty()) {
                resetSession();
            }

            return;
        }

        stopTimer();

        for (ClientHandler other : players) {
            other.sendMessage(new Message(
                    MessageType.GAME_OVER,
                    "ABORTED",
                    String.valueOf(gameState.getSuccessfulOrders()),
                    "DISCONNECTED"
            ));

            other.close();
        }

        players.clear();
        resetSession();
    }

    private void resetSession() {
        stopTimer();

        gameState = new GameState();

        orders = List.of();
        anomalies = List.of();
    }


    // Проверки

    private boolean checkRole(ClientHandler player, String role) {
        if (!getRole(player).equals(role)) {
            sendError(player, "WRONG_ROLE");
            return false;
        }

        return true;
    }

    private boolean checkPhase(ClientHandler player, String phase) {
        if (!gameState.getPhase().equals(phase)) {
            sendError(player, "WRONG_PHASE");
            return false;
        }

        return true;
    }


    // Отправка сообщений

    private void sendError(ClientHandler player, String reason) {
        player.sendMessage(new Message(MessageType.ERROR, reason));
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