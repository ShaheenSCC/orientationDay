package scenes;

import javafx.scene.Scene;
import org.example.orientationday.Properties;
import panes.Intro;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 07-09-25
 * Intro for the game Scene
 */
public class IntroScene extends Scene {
    public IntroScene(){
        super(new Intro(), Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT);
    }

}
