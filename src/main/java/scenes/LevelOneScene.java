package scenes;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;
import panes.LevelOne;

import static org.example.orientationday.Helper.positionLabelAboveImage;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-22-25
 * Level 1 Scene
 */
public class LevelOneScene extends Scene {
    public LevelOneScene() {

        super(new LevelOne(), Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT);
        LevelOne level = (LevelOne) this.getRoot();
        level.requestFocus();
        setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                HelloApplication.mainStage.setScene(HelloApplication.mainMenuScene);
            }
        });



    }

}
