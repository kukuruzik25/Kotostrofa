package client;

import common.Creature;
import common.Message;
import common.MessageType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;

public class EngineerWindow extends VBox {
    private final NetworkClient client;
    private final String round;
    private final Button start = new Button("Запустить инкубацию");

    public EngineerWindow(NetworkClient client, String round, Creature creature,
                          int temperature, int humidity) {
        this.client = client;
        this.round = round;
        setSpacing(8);

        addSlider("Температура", " °C", new Slider(20, 60, temperature),
                creature.getMinTemperature(), creature.getMaxTemperature(), MessageType.SET_TEMPERATURE);
        addSlider("Влажность", " %", new Slider(0, 100, humidity),
                creature.getMinHumidity(), creature.getMaxHumidity(), MessageType.SET_HUMIDITY);

        start.setMaxWidth(Double.MAX_VALUE);
        start.getStyleClass().add("primary");
        start.setOnAction(event -> {
            start.setDisable(true);
            client.sendLater(new Message(MessageType.START_INCUBATION, round).toString());
        });
        getChildren().add(start);
    }

    private void addSlider(String title, String unit, Slider slider, int min, int max, MessageType type) {
        Label label = new Label();
        label.setStyle("-fx-text-fill: #eee7ff;");
        label.textProperty().bind(slider.valueProperty().asString(title + "   %.0f")
                .concat(unit + "     •     Норма " + min + "–" + max + unit));
        slider.setBlockIncrement(1);
        slider.setOnMouseReleased(event -> sendValue(type, slider));
        slider.setOnKeyReleased(event -> sendValue(type, slider));
        getChildren().addAll(label, slider);
    }

    private void sendValue(MessageType type, Slider slider) {
        long value = Math.round(slider.getValue());
        slider.setValue(value);
        client.sendLater(new Message(type, round, String.valueOf(value)).toString());
    }

    public void showRunning() {
        getChildren().remove(start);
    }
}
