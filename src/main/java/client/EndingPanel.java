package client;

import common.GameConfig;
import common.GameText;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

public class EndingPanel extends VBox {
    public EndingPanel(boolean won, int score, int chaos, String reason,
                       ResultPanel lastOrder, Runnable openMenu, Runnable openCatalog) {
        setAlignment(Pos.CENTER);
        setPadding(new Insets(24));
        setSpacing(12);
        setMaxWidth(560);
        setStyle("-fx-base: #493768; -fx-background-color: #35274f; -fx-background-radius: 18;");

        String color = won ? "#86ead5" : "#ff9ea9";
        Label outcome = text(won ? "Победа!" : "Поражение", 28, color);
        Label title = text(GameText.getEndingTitle(score, reason), 21, "#ffffff");
        Label story = text(GameText.getEndingDescription(score, reason), 16, "#eee7ff");
        Label stats = text("Выполнено заказов — " + score + " из " + GameConfig.TOTAL_ORDERS
                + "     •     Хаос " + chaos + "%", 16, "#cfb3ff");
        getChildren().addAll(outcome, title, story, stats);

        if (reason.equals("CHAOS_LIMIT")) {
            getChildren().add(text("Хаос достиг 100%. Эксперимент остановлен.", 15, color));
        }
        if (lastOrder != null) {
            Label summary = text(lastOrder.getSummary(), 15, "#eee7ff");
            CreaturePicture picture = new CreaturePicture(lastOrder.getCreature(), 126);
            if (picture.getImage() != null) {
                summary.setGraphic(picture);
                summary.setGraphicTextGap(12);
            }
            getChildren().add(summary);
        }

        Button menu = new Button("В меню");
        menu.setOnAction(event -> openMenu.run());
        Button exit = new Button("Выйти из игры");
        exit.setOnAction(event -> Platform.exit());
        Button catalog = new Button("Каталог");
        catalog.setOnAction(event -> openCatalog.run());
        HBox buttons = new HBox(12, menu, catalog, exit);
        buttons.setAlignment(Pos.CENTER);
        buttons.setStyle("-fx-font-size: 15px;");
        getChildren().add(buttons);
    }

    private Label text(String value, int size, String color) {
        Label label = new Label(value);
        label.setWrapText(true);
        label.setTextAlignment(TextAlignment.CENTER);
        label.setStyle("-fx-text-fill: " + color + "; -fx-font-size: " + size + "px;");
        return label;
    }
}
