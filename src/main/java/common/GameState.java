package common;

import java.util.LinkedHashSet;
import java.util.Set;

public class GameState {

    private String phase = "WAITING";

    private int round = 0;
    private int successfulOrders = 0;
    private int chaos = 0;

    private String dna1 = "-";
    private String dna2 = "-";
    private String creatureId = "-";

    private int temperature = 37;
    private int humidity = 60;

    private int remainingTime = 0;

    private String anomalyId = "-";
    private int anomalyTime = 0;
    private String anomalyResult = "NONE";

    private boolean player1Ready = false;
    private boolean player2Ready = false;

    private int unknownMessageId = 0;

    private final Set<String> catalog = new LinkedHashSet<>();


    public void startGame() {
        round = 1;
        successfulOrders = 0;
        chaos = 0;
        catalog.clear();

        resetExperiment();
    }

    private void resetExperiment() {
        phase = "PREPARATION";

        dna1 = "-";
        dna2 = "-";
        creatureId = "-";

        temperature = 37;
        humidity = 60;

        remainingTime = 0;

        anomalyId = "-";
        anomalyTime = 0;
        anomalyResult = "NONE";

        player1Ready = false;
        player2Ready = false;

        unknownMessageId = 0;
    }

    public void nextRound() {
        round++;
        resetExperiment();
    }

    public void setGenome(String dna1, String dna2,
                          String creatureId, int unknownMessageId) {
        this.dna1 = dna1;
        this.dna2 = dna2;
        this.creatureId = creatureId;
        this.unknownMessageId = unknownMessageId;
    }

    public boolean hasGenome() {
        return !creatureId.equals("-");
    }

    public void startIncubation() {
        phase = "INCUBATION";
        remainingTime = GameConfig.INCUBATION_TIME;
    }

    public void decreaseTime() {
        if (remainingTime > 0) {
            remainingTime--;
        }
    }

    public void startAnomaly(String anomalyId) {
        this.anomalyId = anomalyId;
        anomalyTime = GameConfig.ANOMALY_TIME;
        anomalyResult = "NONE";
    }

    public void decreaseAnomalyTime() {
        if (anomalyTime > 0) {
            anomalyTime--;
        }
    }

    public boolean hasActiveAnomaly() {
        return !anomalyId.equals("-");
    }

    public void finishAnomaly(String result) {
        anomalyId = "-";
        anomalyTime = 0;
        anomalyResult = result;
    }

    public void finishOrder(boolean success) {
        phase = "RESULT";
        remainingTime = 0;

        anomalyId = "-";
        anomalyTime = 0;

        if (success) {
            successfulOrders++;
            catalog.add(creatureId);
        }
    }

    public void finishGame() {
        phase = "FINISHED";

        remainingTime = 0;
        anomalyId = "-";
        anomalyTime = 0;
    }

    public void setReady(int playerNumber) {
        if (playerNumber == 1) {
            player1Ready = true;
        }

        if (playerNumber == 2) {
            player2Ready = true;
        }
    }

    public boolean isReady(int playerNumber) {
        if (playerNumber == 1) {
            return player1Ready;
        }

        if (playerNumber == 2) {
            return player2Ready;
        }

        return false;
    }

    public boolean bothReady() {
        return player1Ready && player2Ready;
    }


    public String getPhase() {
        return phase;
    }

    public int getRound() {
        return round;
    }

    public int getSuccessfulOrders() {
        return successfulOrders;
    }

    public int getChaos() {
        return chaos;
    }

    public void setChaos(int chaos) {
        this.chaos = chaos;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public String getCreatureId() {
        return creatureId;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public String getAnomalyId() {
        return anomalyId;
    }

    public int getAnomalyTime() {
        return anomalyTime;
    }


    public Message toMessage(int connectedPlayers) {
        String catalogData = "-";

        if (!catalog.isEmpty()) {
            catalogData = String.join(",", catalog);
        }

        return new Message(
                MessageType.STATE_UPDATE,
                phase,
                String.valueOf(round),
                String.valueOf(successfulOrders),
                String.valueOf(chaos),
                String.valueOf(remainingTime),
                dna1,
                dna2,
                creatureId,
                String.valueOf(temperature),
                String.valueOf(humidity),
                anomalyId,
                String.valueOf(anomalyTime),
                player1Ready ? "1" : "0",
                player2Ready ? "1" : "0",
                catalogData,
                String.valueOf(connectedPlayers),
                anomalyResult,
                String.valueOf(unknownMessageId)
        );
    }
}