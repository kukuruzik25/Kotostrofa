package client;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StartWindow extends Application {
    @Override
    public void start(Stage stage) {
        Label title = new Label("Котастрофа");
        title.setStyle("-fx-text-fill: #e0caff; -fx-font-size: 32px; -fx-font-weight: bold;");

        Label nameLabel = new Label("Имя игрока");
        TextField nameField = new TextField();
        nameField.setPromptText("Например, Мявр");

        Label addressLabel = new Label("Адрес сервера");
        TextField addressField = new TextField("localhost");

        Button connectButton = new Button("Подключиться");
        // Включим кнопку, когда добавим подключение к серверу.
        connectButton.setDisable(true);

        Button rulesButton = new Button("Правила игры");
        Label rules = new Label("- Выполните вместе хотя бы 3 заказа из 5.\n"
                + "- Генетик выбирает два образца ДНК, инженер настраивает инкубатор.\n"
                + "- После каждого заказа вы меняетесь ролями.\n"
                + "- Если хаос достиг 100% - вы проигрываете.");
        rules.setWrapText(true);
        rules.setVisible(false);
        rules.managedProperty().bind(rules.visibleProperty());

        rulesButton.setOnAction(event -> {
            rules.setVisible(!rules.isVisible());
            rulesButton.setText(rules.isVisible() ? "Скрыть правила" : "Правила игры");
        });

        VBox form = new VBox(10, title, nameLabel, nameField, addressLabel, addressField,
                connectButton, rulesButton, rules);
        form.setMaxWidth(360);
        form.setAlignment(Pos.CENTER_LEFT);
        form.setStyle("-fx-base: #493768; -fx-font-size: 15px;");
        connectButton.setMaxWidth(Double.MAX_VALUE);
        rulesButton.setMaxWidth(Double.MAX_VALUE);

        VBox root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.setStyle("-fx-background-color: #211a33;");

        stage.setTitle("Котастрофа — НИИ имени Мяу");
        stage.setScene(new Scene(root, 640, 560));
        stage.setMinWidth(400);
        stage.setMinHeight(560);
        stage.show();
    }
}
