package client;

import common.Creature;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;

public class CreaturePicture extends ImageView {
    public CreaturePicture(Creature creature, int size) {
        URL file = getClass().getResource("/creatures/" + creature.getId() + ".png");
        if (file == null) return;

        Image image = new Image(file.toString(), size * 2, size * 2, true, true);
        if (image.isError()) return;

        setImage(image);
        setFitWidth(size);
        setFitHeight(size);
        setPreserveRatio(true);
        setAccessibleText(creature.getName());
    }
}
