package common;

import java.util.List;

public class Anomaly {

    private final String id;
    private final String role;
    private final String description;
    private final List<String> actions;

    public Anomaly(String id, String role, String description, String... actions) {
        this.id = id;
        this.role = role;
        this.description = description;
        this.actions = List.of(actions);
    }

    public String getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getActions() {
        return actions;
    }
}