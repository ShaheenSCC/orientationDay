package scenes;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;
import panes.CreditsMenu;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Credits Menu Scene
 */
public class CreditsMenuScene extends Scene {
    public CreditsMenuScene() {
        super(new CreditsMenu(), Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT);
        setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                HelloApplication.mainStage.setScene(HelloApplication.mainMenuScene);
            }
        });
    }
}
