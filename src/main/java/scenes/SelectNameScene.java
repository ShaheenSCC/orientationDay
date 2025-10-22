package scenes;

import javafx.scene.Scene;
import org.example.orientationday.Properties;
import panes.SelectName;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-28-25
 * Select Name Scene
 */
public class SelectNameScene extends Scene {
    public SelectNameScene() {
        super(new SelectName(), Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT);
    }
}
