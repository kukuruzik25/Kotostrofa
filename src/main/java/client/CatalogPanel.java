package client;

import common.Creature;
import common.GameConfig;
import common.GameText;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

import java.util.Arrays;
import java.util.List;

public class CatalogPanel extends VBox {
    public CatalogPanel(String catalog, Runnable back) {
        this(catalog, back, false);
    }

    public CatalogPanel(Runnable back) {
        this("-", back, true);
    }

    private CatalogPanel(String catalog, Runnable back, boolean full) {
        setSpacing(12);
        setMaxWidth(780);
        setAlignment(Pos.CENTER);
        setStyle("-fx-base: #493768; -fx-font-size: 15px;");
        List<String> opened = catalog.equals("-") ? List.of() : Arrays.asList(catalog.split(","));
        int count = full ? GameConfig.CREATURES.size() : opened.size();

        Label title = new Label("Каталог существ   •   " + count + " из " + GameConfig.CREATURES.size());
        title.setStyle("-fx-text-fill: #86ead5; -fx-font-size: 21px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        for (int i = 0; i < 2; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(50);
            grid.getColumnConstraints().add(column);
        }
        int index = 0;
        for (Creature creature : GameConfig.CREATURES) {
            VBox card = createCard(creature, full || opened.contains(creature.getId()), full);
            grid.add(card, index % 2, index / 2);
            index++;
        }

        ScrollPane scroll = new ScrollPane(grid);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #211a33; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);
        Button close = new Button("Назад");
        close.setOnAction(event -> back.run());
        getChildren().addAll(title, scroll, close);
    }

    private VBox createCard(Creature creature, boolean opened, boolean full) {
        VBox card = new VBox(6);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(12));
        card.setMinHeight(104);
        card.setStyle("-fx-background-color: #35274f; -fx-background-radius: 14;");
        if (!opened) {
            Label hidden = new Label("?   Вид не открыт");
            hidden.setStyle("-fx-text-fill: #bcacd8;");
            card.getChildren().add(hidden);
            return card;
        }

        CreaturePicture picture = new CreaturePicture(creature, 104);
        if (picture.getImage() != null) card.getChildren().add(picture);
        Label name = new Label(creature.getName());
        name.setStyle("-fx-text-fill: #86ead5; -fx-font-weight: bold;");
        Label description = new Label(creature.getDescription());
        description.setStyle("-fx-text-fill: #eee7ff;");
        Label dna = new Label(GameConfig.DNA_NAMES.get(creature.getDna1()) + " + "
                + GameConfig.DNA_NAMES.get(creature.getDna2()));
        dna.setStyle("-fx-text-fill: #cfb3ff;");
        for (Label label : List.of(name, description, dna)) {
            label.setWrapText(true);
            label.setTextAlignment(TextAlignment.CENTER);
            card.getChildren().add(label);
        }
        if (full) {
            List<String> traits = creature.getTraits().stream()
                    .map(GameText::getTraitName)
                    .sorted()
                    .toList();

            Label properties = new Label("Свойства: " + String.join(", ", traits));

            properties.setStyle("-fx-text-fill: #ffd28c;");
            properties.setWrapText(true);
            properties.setTextAlignment(TextAlignment.CENTER);

            card.getChildren().add(properties);
        }
        return card;
    }
}
