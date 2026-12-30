package client;

import common.Creature;
import common.GameConfig;
import common.Message;
import common.MessageType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class ResultPanel extends VBox {
    private final String summary;
    private final Creature creature;

    public Creature getCreature() {
        return creature;
    }

    public String getSummary() {
        return summary;
    }

    private final Label score = new Label();
    private final Label waiting = new Label();
    private final Button ready = new Button("Готов");
    private boolean sent;

    public ResultPanel(NetworkClient client, String round, Creature creature, String reason) {
        this.creature = creature;
        setSpacing(10);
        Label title = new Label();
        Label explanation = new Label();
        if (reason.equals("OK")) {
            title.setText("Заказ выполнен!");
            title.setStyle("-fx-text-fill: #86ead5; -fx-font-size: 24px; -fx-font-weight: bold;");
            explanation.setText(creature.getName() + " подходит заказчику. Условия инкубации соблюдены.");
        } else {
            title.setText("Заказ не выполнен");
            title.setStyle("-fx-text-fill: #ff9ea9; -fx-font-size: 24px; -fx-font-weight: bold;");
            if (reason.equals("WRONG_CREATURE")) {
                explanation.setText(creature.getName() + " не подходит под требования заказчика.");
            } else {
                explanation.setText(creature.getName() + " — температура или влажность вне нормы.");
            }
        }
        summary = title.getText() + " " + explanation.getText();
        explanation.setWrapText(true);
        explanation.setStyle("-fx-text-fill: #eee7ff;");
        score.setStyle("-fx-text-fill: #cfb3ff; -fx-font-weight: bold;");
        waiting.setStyle("-fx-text-fill: #eee7ff;");
        getChildren().addAll(title, explanation, score);
        CreaturePicture picture = new CreaturePicture(creature, 150);
        if (picture.getImage() != null) {
            explanation.setGraphic(picture);
            explanation.setGraphicTextGap(16);
            explanation.setAlignment(Pos.CENTER_LEFT);
        }

        if (!round.equals(String.valueOf(GameConfig.TOTAL_ORDERS))) {
            ready.setMaxWidth(Double.MAX_VALUE);
            ready.getStyleClass().add("primary");
            ready.setDisable(true);
            ready.setOnAction(event -> {
                sent = true;
                ready.setDisable(true);
                waiting.setText("Ждём второго игрока…");
                client.sendLater(new Message(MessageType.READY, round).toString());
            });
            getChildren().addAll(waiting, ready);
        }
    }

    public void update(String successful, boolean myReady, boolean partnerReady) {
        score.setText("Выполнено заказов — " + successful + " из " + GameConfig.TOTAL_ORDERS);
        ready.setDisable(sent || myReady);
        if (sent || myReady) {
            waiting.setText("Ждём второго игрока…");
        } else if (partnerReady) {
            waiting.setText("Напарник уже готов. Теперь твоя очередь!");
        } else {
            waiting.setText("Когда оба будут готовы, вы поменяетесь ролями.");
        }
    }
}
