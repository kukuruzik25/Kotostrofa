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
        setSpacing(8);
        setPadding(new Insets(16));
        setMaxWidth(720);
        setStyle("-fx-base: #493768; -fx-background-color: #35274f; -fx-background-radius: 18; -fx-font-size: 15px;");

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
        getChildren().addAll(number, roleLabel, customer, description, requirements);
    }
}
