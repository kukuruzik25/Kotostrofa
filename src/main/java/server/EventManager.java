package server;

import common.Anomaly;
import common.AnomalyConfig;
import common.GameConfig;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class EventManager {
    private static final Map<String, Integer> CORRECT_ANSWERS = Map.ofEntries(
                    Map.entry("LATIN", 1),
                    Map.entry("BOSS", 2),
                    Map.entry("LEGS", 3),
                    Map.entry("VISION", 2),
                    Map.entry("FUR", 2),
                    Map.entry("MIND", 3),
                    Map.entry("ACADEMIC", 2),
                    Map.entry("GENOME_SHIFT", 3),
                    Map.entry("LIGHT", 1),
                    Map.entry("GIANT", 3),
                    Map.entry("CRISIS", 1),
                    Map.entry("DUPLICATE", 2),
                    Map.entry("FEATHERS", 1),
                    Map.entry("MEOW", 3),
                    Map.entry("WIFI", 2),
                    Map.entry("UPDATE", 2),
                    Map.entry("HEATER", 3),
                    Map.entry("OLEG_SYSTEM", 2),
                    Map.entry("HUMIDIFIER", 3),
                    Map.entry("SENSOR", 2),
                    Map.entry("PRINT", 2),
                    Map.entry("POWER", 1),
                    Map.entry("FREEZE", 3),
                    Map.entry("FAN", 3),
                    Map.entry("CLOCK", 1),
                    Map.entry("DOOR", 2),
                    Map.entry("LOOP", 3),
                    Map.entry("LANGUAGE", 1));

    public boolean isCorrectAnswer(String anomalyId, int answer) {
        Integer correctAnswer = CORRECT_ANSWERS.get(anomalyId);

        return correctAnswer != null && correctAnswer == answer;
    }

    public List<Anomaly> selectAnomalies() {
        List<Anomaly> geneticAnomalies = new ArrayList<>();
        List<Anomaly> engineerAnomalies = new ArrayList<>();

        for (Anomaly anomaly : AnomalyConfig.ANOMALIES) {
            if (anomaly.getRole().equals("GENETIC")) {
                geneticAnomalies.add(anomaly);
            } else {
                engineerAnomalies.add(anomaly);
            }
        }

        Random random = new Random();

        List<Anomaly> selected = new ArrayList<>();

        selected.add(geneticAnomalies.get(random.nextInt(geneticAnomalies.size())));

        selected.add(engineerAnomalies.get(random.nextInt(engineerAnomalies.size())));

        Collections.shuffle(selected);

        return selected;
    }
}