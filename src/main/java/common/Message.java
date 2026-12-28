package common;

import java.util.Arrays;

public class Message {
    private final MessageType type;
    private final String[] data;

    public Message(MessageType type, String... data) {
        this.type = type;
        this.data = data;
    }

    public MessageType getType() {
        return type;
    }

    public String[] getData() {
        return data;
    }

    public static Message parse(String text) {
        String[] parts = text.split(":", -1);

        MessageType type = MessageType.valueOf(parts[0]);
        String[] data = Arrays.copyOfRange(parts, 1, parts.length);

        return new Message(type, data);
    }

    @Override
    public String toString() {
        if (data.length == 0) {
            return type.name();
        }

        return type.name() + ":" + String.join(":", data);
    }
}