package scenes;

import javafx.scene.Scene;
import org.example.orientationday.Properties;
import panes.MainMenu;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Main Menu Scene
 */
public class MainMenuScene extends Scene{
    public MainMenuScene(){
        super(new MainMenu(), Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT);
    }
}
