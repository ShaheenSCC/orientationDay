package scenes;

import javafx.scene.Scene;
import org.example.orientationday.Properties;
import panes.Battle;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 07-07-25
 * Battle system Scene
 */
public class BattleScene extends Scene {
    public BattleScene(){
        super(new Battle(), Properties.BATTLE_SCREEN_WIDTH, Properties.BATTLE_SCREEN_HEIGHT);
    }
}
