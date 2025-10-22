package scenes;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;
import panes.SettingsMenu;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Settings Menu Scene
 */
public class SettingsScene extends Scene {
    public SettingsScene() {
        super(new SettingsMenu(), Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT);

        setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                HelloApplication.mainStage.setScene(HelloApplication.mainMenuScene);
            }
        });

    }
}
