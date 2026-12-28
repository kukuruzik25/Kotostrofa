package server;

import common.GameConfig;
import common.GameState;

public class ChaosManager {

    private void changeChaos(GameState gameState, int value) {
        int chaos = gameState.getChaos() + value;

        if (chaos < 0) {
            chaos = 0;
        }

        if (chaos > GameConfig.MAX_CHAOS) {
            chaos = GameConfig.MAX_CHAOS;
        }

        gameState.setChaos(chaos);
    }

    public void badConditions(GameState gameState) {
        changeChaos(gameState, 2);
    }

    public void correctAnswer(GameState gameState) {
        changeChaos(gameState, -5);
    }

    public void wrongAnswer(GameState gameState) {
        changeChaos(gameState, 15);
    }

    public void anomalyTimeout(GameState gameState) {
        changeChaos(gameState, 15);
    }

    public void failedOrder(GameState gameState) {
        changeChaos(gameState, 10);
    }

    public boolean isLimitReached(GameState gameState) {
        return gameState.getChaos() >= GameConfig.MAX_CHAOS;
    }
}