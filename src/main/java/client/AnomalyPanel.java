package client;

import common.Anomaly;
import common.AnomalyConfig;
import common.Message;
import common.MessageType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AnomalyPanel extends VBox {
    private final NetworkClient client;
    private final String role;
    private final String round;
    private final Label timer = new Label();
    private final VBox answers = new VBox(4);
    private String currentId = "-";

    public AnomalyPanel(NetworkClient client, String role, String round) {
        this.client = client;
        this.role = role;
        this.round = round;
        setSpacing(5);
        timer.setStyle("-fx-text-fill: #ffd28c; -fx-font-weight: bold;");
    }

    public void update(String id, String seconds, String result) {
        if (id.equals("-")) {
            currentId = "-";
            if (result.equals("NONE")) {
                getChildren().clear();
                return;
            }
            if (result.equals("CORRECT")) timer.setText("Аномалия устранена!");
            if (result.equals("WRONG")) timer.setText("Неверный ответ. Хаос вырос.");
            if (result.equals("TIMEOUT")) timer.setText("Время вышло. Хаос вырос.");
            getChildren().setAll(timer);
            return;
        }

        Anomaly anomaly = AnomalyConfig.getAnomalyById(id);
        if (anomaly == null) return;
        boolean myTurn = role.equals(anomaly.getRole());
        String who = anomaly.getRole().equals("GENETIC") ? "генетик" : "инженер";
        String prompt = myTurn ? "Твой ход" : "Отвечает " + who;
        timer.setText("Аномалия  •  " + prompt + "  •  " + seconds + " с");

        // На каждом тике меняется время, кнопки создаём только один раз.
        if (id.equals(currentId)) return;
        currentId = id;
        Label description = new Label(anomaly.getDescription());
        description.setWrapText(true);
        description.setStyle("-fx-text-fill: #ffffff;");
        getChildren().setAll(timer, description);
        if (!myTurn) return;

        answers.getChildren().clear();
        answers.setDisable(false);
        for (int i = 0; i < anomaly.getActions().size(); i++) {
            String number = String.valueOf(i + 1);
            Button button = new Button(anomaly.getActions().get(i));
            button.setWrapText(true);
            button.setMaxWidth(Double.MAX_VALUE);
            button.setStyle("-fx-font-size: 14px; -fx-padding: 4 8;");
            button.setOnAction(event -> {
                answers.setDisable(true);
                Message reply = new Message(MessageType.FIX_ANOMALY, round, id, number);
                client.sendLater(reply.toString());
            });
            answers.getChildren().add(button);
        }
        getChildren().add(answers);
    }
}
