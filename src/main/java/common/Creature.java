package common;

import java.util.Set;

public class Creature {
    private final String id;
    private final String name;
    private final String dna1;
    private final String dna2;
    private final int minTemperature;
    private final int maxTemperature;
    private final int minHumidity;
    private final int maxHumidity;
    private final String description;
    private final Set<String> traits;

    public Creature(String id, String name,
                    String dna1, String dna2,
                    int minTemperature, int maxTemperature,
                    int minHumidity, int maxHumidity,
                    String description, String... traits) {
        this.id = id;
        this.name = name;
        this.dna1 = dna1;
        this.dna2 = dna2;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.minHumidity = minHumidity;
        this.maxHumidity = maxHumidity;
        this.description = description;
        this.traits = Set.of(traits);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDna1() {
        return dna1;
    }

    public String getDna2() {
        return dna2;
    }

    public int getMinTemperature() {
        return minTemperature;
    }

    public int getMaxTemperature() {
        return maxTemperature;
    }

    public int getMinHumidity() {
        return minHumidity;
    }

    public int getMaxHumidity() {
        return maxHumidity;
    }

    public String getDescription() {
        return description;
    }

    public Set<String> getTraits() {
        return traits;
    }

    public boolean matchesDna(String first, String second) {
        return (dna1.equals(first) && dna2.equals(second))
                || (dna1.equals(second) && dna2.equals(first));
    }

    public boolean hasCorrectConditions(int temperature, int humidity) {
        return temperature >= minTemperature
                && temperature <= maxTemperature
                && humidity >= minHumidity
                && humidity <= maxHumidity;
    }
}