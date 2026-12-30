package client;

import common.GameConfig;
import common.Message;
import common.MessageType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.FlowPane;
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
        FlowPane samples = new FlowPane(6, 6);
        hint.setWrapText(true);
        hint.setStyle("-fx-text-fill: #eee7ff;");

        Map<String, String> names = GameConfig.DNA_NAMES;
        ArrayList<String> ids = new ArrayList<>(names.keySet());
        ids.sort((a, b) -> names.get(a).compareTo(names.get(b)));

        for (String id : ids) {
            ToggleButton button = new ToggleButton(names.get(id));
            button.setOnAction(event -> {
                if (button.isSelected()) {
                    selected.add(id);
                } else {
                    selected.remove(id);
                }
                updateButtons();
            });
            buttons.add(button);
            samples.getChildren().add(button);
        }

        confirm.setMaxWidth(Double.MAX_VALUE);
        confirm.setOnAction(event -> {
            setDisable(true);
            hint.setText("Ждём ответ сервера…");
            Message message = new Message(MessageType.SELECT_DNA, round, selected.get(0), selected.get(1));
            Thread sender = new Thread(() -> client.sendMessage(message.toString()));
            sender.setDaemon(true);
            sender.start();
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
            if (button.isSelected()) {
                button.setStyle("-fx-background-color: #86ead5; -fx-text-fill: #211a33;");
            } else {
                button.setStyle("");
            }
        }
        hint.setText("Выбери два образца ДНК  •  " + selected.size() + " из 2");
    }

    public void showError() {
        setDisable(false);
        hint.setText("Сервер отклонил выбор. Выбери другую пару.");
    }
}
