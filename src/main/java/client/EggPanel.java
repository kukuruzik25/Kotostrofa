package client;

import common.GameConfig;
import common.GameText;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class EggPanel extends HBox {
    private final Canvas canvas = new Canvas(124, 112);
    private final Label timer = new Label();
    private final Label message = new Label();
    private final ProgressBar progress = new ProgressBar(0);
    private final Timeline animation;
    private int frame;

    public EggPanel() {
        setAlignment(Pos.CENTER_LEFT);
        setSpacing(14);
        timer.setStyle("-fx-text-fill: #86ead5; -fx-font-size: 19px; -fx-font-weight: bold;");
        message.setStyle("-fx-text-fill: #eee7ff;");
        message.setWrapText(true);
        progress.setMaxWidth(Double.MAX_VALUE);
        progress.setPrefHeight(10);
        progress.setStyle("-fx-accent: #86ead5;");
        VBox info = new VBox(6, timer, progress, message);
        info.setAlignment(Pos.CENTER_LEFT);
        info.setMinWidth(0);
        HBox.setHgrow(info, Priority.ALWAYS);
        getChildren().addAll(canvas, info);

        animation = new Timeline(new KeyFrame(Duration.millis(40), event -> {
            frame++;
            draw();
        }));
        animation.setCycleCount(Timeline.INDEFINITE);
    }

    public void update(int seconds) {
        timer.setText(seconds == 0 ? "Инкубация завершена" : "Осталось " + seconds + " с");
        progress.setProgress(1.0 - (double) seconds / GameConfig.INCUBATION_TIME);
        message.setText(GameText.getIncubationMessage(seconds));
        draw();
        if (seconds == 0) stop();
        else animation.play();
    }

    public void stop() {
        animation.stop();
    }

    private void draw() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0, 0, 124, 112);
        g.setFill(Color.web("#221839"));
        g.fillRoundRect(9, 3, 106, 101, 55, 55);
        g.setStroke(Color.web("#a78eee"));
        g.setLineWidth(2);
        g.strokeRoundRect(9, 3, 106, 101, 55, 55);
        g.setFill(Color.web("#7254ad"));
        g.fillRoundRect(4, 91, 116, 19, 16, 16);
        g.setFill(Color.web("#86ead5"));
        g.fillOval(13, 86, 98, 13);

        g.setStroke(Color.web("#72cece"));
        g.setLineWidth(1);
        for (int i = 0; i < 6; i++) {
            double x = (i % 2 == 0 ? 20 : 97) + 3 * Math.sin(frame * 0.08 + i);
            double y = 81 - (frame + i * 23) % 69;
            g.strokeOval(x, y, 4 + i % 3, 4 + i % 3);
        }

        g.save();
        g.translate(62, 56 - 3 * Math.sin(frame * 0.12));
        g.rotate((3 + 6 * progress.getProgress()) * Math.sin(frame * 0.16));
        g.setFill(Color.web("#f4eaff"));
        g.beginPath();
        g.moveTo(0, -37);
        g.bezierCurveTo(25, -37, 46, 34, 0, 34);
        g.bezierCurveTo(-46, 34, -25, -37, 0, -37);
        g.fill();
        g.setFill(Color.web("#b592ef"));
        g.fillOval(-18, -19, 12, 9);
        g.fillOval(9, -9, 8, 7);
        g.setFill(Color.web("#36254d"));
        g.fillOval(-13, 3, 5, 7);
        g.fillOval(8, 3, 5, 7);
        g.fillPolygon(new double[]{-4, 4, 0}, new double[]{11, 11, 15}, 3);

        g.setStroke(Color.web("#573674"));
        g.setLineWidth(2);
        if (progress.getProgress() >= 0.5) {
            g.strokePolyline(new double[]{0, -4, 5, 0}, new double[]{-37, -27, -21, -12}, 4);
        }
        if (progress.getProgress() >= 0.8) {
            g.strokePolyline(new double[]{5, 13, 17}, new double[]{-21, -24, -18}, 3);
        }
        g.restore();
    }
}
