package common;

import java.util.Set;

public class Order {
    private final String id;
    private final String creatureId;
    private final String customer;
    private final String description;
    private final Set<String> requiredTraits;

    public Order(String id, String creatureId,
                 String customer, String description,
                 String... requiredTraits) {
        this.id = id;
        this.creatureId = creatureId;
        this.customer = customer;
        this.description = description;
        this.requiredTraits = Set.of(requiredTraits);
    }

    public String getId() {
        return id;
    }

    public String getCreatureId() {
        return creatureId;
    }

    public String getCustomer() {
        return customer;
    }

    public String getDescription() {
        return description;
    }

    public Set<String> getRequiredTraits() {
        return requiredTraits;
    }

    public boolean matchesCreature(Creature creature) {
        return !creature.getId().equals("UNKNOWN")
                && creature.getTraits().containsAll(requiredTraits);
    }
}