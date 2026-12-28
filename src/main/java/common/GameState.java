package common;

public class GameState {
    private String phase = "WAITING";
    private int round = 0;
    private int successfulOrders = 0;
    private int chaos = 0;
    private int remainingTime = 0;
    private int temperature = 30;
    private int humidity = 50;

    public void startGame() {
        phase = "PREPARATION";
        round = 1;
    }

    public Message toMessage(int connectedPlayers) {
        return new Message(
                MessageType.STATE_UPDATE,
                phase,
                String.valueOf(round),
                String.valueOf(successfulOrders),
                String.valueOf(chaos),
                String.valueOf(remainingTime),
                "-",
                "-",
                "-",
                String.valueOf(temperature),
                String.valueOf(humidity),
                "-",
                "0",
                "0",
                "0",
                "-",
                String.valueOf(connectedPlayers),
                "NONE",
                "0"
        );
    }
}