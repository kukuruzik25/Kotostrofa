package client;

import common.GameConfig;
import common.GameText;
import common.Order;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class OrderPanel extends VBox {
    public OrderPanel(String role, String round, Order order) {
        setSpacing(14);
        setPadding(new Insets(24));
        setMaxWidth(480);
        setStyle("-fx-background-color: #35274f; -fx-background-radius: 18; -fx-font-size: 16px;");

        Label number = new Label("Заказ " + round + " из " + GameConfig.TOTAL_ORDERS);
        number.setStyle("-fx-text-fill: #cfb3ff; -fx-font-weight: bold;");

        Label roleLabel = new Label();
        Label task = new Label();
        if (role.equals("GENETIC")) {
            roleLabel.setText("Ты — генетик");
            task.setText("Твоя задача — подобрать два образца ДНК под требования заказчика.");
        } else {
            roleLabel.setText("Ты — инженер");
            task.setText("Когда генетик выберет ДНК, настрой температуру и влажность инкубатора.");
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

        for (Label label : new Label[]{task, description, requirements}) {
            label.setWrapText(true);
            label.setStyle("-fx-text-fill: #eee7ff;");
        }
        customer.setWrapText(true);
        getChildren().addAll(number, roleLabel, task, customer, description, requirements);
    }
}