package client;

import common.GameConfig;
import common.GameText;
import common.Order;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class OrderPanel extends VBox {
    private final Label chaos = new Label("Хаос 0%");
    private final ProgressBar bar = new ProgressBar(0);
    private final VBox orderInfo = new VBox(8);
    private final Button catalog = new Button("Каталог");

    public OrderPanel(String role, String round, Order order) {
        setSpacing(8);
        setPadding(new Insets(16));
        setMaxWidth(720);
        getStyleClass().add("card");

        Label number = new Label("Заказ " + round + " из " + GameConfig.TOTAL_ORDERS);
        number.setStyle("-fx-text-fill: #cfb3ff; -fx-font-weight: bold;");

        Label roleLabel = new Label();
        if (role.equals("GENETIC")) {
            roleLabel.setText("Ты — генетик");
        } else {
            roleLabel.setText("Ты — инженер");
        }
        roleLabel.setStyle("-fx-text-fill: #86ead5; -fx-font-size: 25px; -fx-font-weight: bold;");

        Label customer = new Label(order.getCustomer());
        customer.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
        Label description = new Label(order.getDescription());

        ArrayList<String> traits = new ArrayList<>();
        for (String trait : order.getRequiredTraits()) {
            traits.add(GameText.getTraitName(trait));
        }
        traits.sort(String.CASE_INSENSITIVE_ORDER);
        Label requirements = new Label("Нужные свойства — " + String.join(", ", traits));

        for (Label label : new Label[]{description, requirements}) {
            label.setWrapText(true);
            label.setStyle("-fx-text-fill: #eee7ff;");
        }
        customer.setWrapText(true);
        bar.setPrefSize(110, 10);
        HBox header = new HBox(12, number, chaos, bar, catalog);
        number.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(number, Priority.ALWAYS);
        header.setAlignment(Pos.CENTER_LEFT);
        orderInfo.getChildren().addAll(roleLabel, customer, description, requirements);
        orderInfo.setStyle("-fx-background-color: #241c38; -fx-background-radius: 12; -fx-padding: 12;");
        getChildren().addAll(header, orderInfo);
    }

    public void updateChaos(int value) {
        chaos.setText("Хаос " + value + "%");
        bar.setProgress((double) value / GameConfig.MAX_CHAOS);
        String color = value >= 75 ? "#ff8e99" : "#ffd28c";
        bar.setStyle("-fx-accent: " + color);
        chaos.setStyle("-fx-text-fill: " + color);
    }

    public void setCatalogAction(Runnable open) {
        catalog.setOnAction(event -> open.run());
    }

    public void showResult() {
        catalog.setDisable(false);
    }

    public void showIncubation() {
        catalog.setDisable(true);
        orderInfo.setVisible(false);
        orderInfo.setManaged(false);
    }
}
