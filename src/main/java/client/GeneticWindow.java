package client;

import common.GameConfig;
import common.Message;
import common.MessageType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Map;

public class GeneticWindow extends VBox {
    private final ArrayList<String> selected = new ArrayList<>();
    private final ArrayList<ToggleButton> buttons = new ArrayList<>();
    private final Button confirm = new Button("Подтвердить ДНК");
    private final Label hint = new Label();

    public GeneticWindow(NetworkClient client, String round) {
        setSpacing(8);
        GridPane samples = new GridPane();
        samples.setHgap(6);
        samples.setVgap(6);
        for (int i = 0; i < 4; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(25);
            samples.getColumnConstraints().add(column);
        }
        hint.setWrapText(true);
        hint.setStyle("-fx-text-fill: #eee7ff;");

        Map<String, String> names = GameConfig.DNA_NAMES;
        ArrayList<String> ids = new ArrayList<>(names.keySet());
        ids.sort((a, b) -> names.get(a).compareTo(names.get(b)));

        for (String id : ids) {
            ToggleButton button = new ToggleButton(names.get(id));
            button.setMaxWidth(Double.MAX_VALUE);
            button.setOnAction(event -> {
                if (button.isSelected()) {
                    selected.add(id);
                } else {
                    selected.remove(id);
                }
                updateButtons();
            });
            int index = buttons.size();
            samples.add(button, index % 4, index / 4);
            buttons.add(button);
        }

        confirm.setMaxWidth(Double.MAX_VALUE);
        confirm.getStyleClass().add("primary");
        confirm.setOnAction(event -> {
            setDisable(true);
            hint.setText("Ждём ответ сервера…");
            Message message = new Message(MessageType.SELECT_DNA, round, selected.get(0), selected.get(1));
            client.sendLater(message.toString());
        });
        updateButtons();
        getChildren().addAll(hint, samples, confirm);
    }

    private void updateButtons() {
        boolean ready = selected.size() == 2;
        confirm.setDisable(!ready);
        for (ToggleButton button : buttons) {
            // Выбранный образец можно снять повторным нажатием.
            button.setDisable(ready && !button.isSelected());
        }
        hint.setText("Выбери два образца ДНК  •  " + selected.size() + " из 2");
    }

    public void showError() {
        setDisable(false);
        hint.setText("Сервер отклонил выбор. Выбери другую пару.");
    }
}
