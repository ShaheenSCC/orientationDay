package panes;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;
import scenes.SelectNameScene;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Settings Menu
 */
public class SettingsMenu extends BorderPane {
    public static boolean backgroundMusic = true;

    public SettingsMenu() {
        this.setBackground(Background.fill(Color.MAROON));

        VBox vbox = new VBox();
        ToggleButton musicToggle = new ToggleButton();
        musicToggle.setText("Music On");
        musicToggle.setOnAction(e -> {
            if (LevelOne.backgroundMusic.isMute()) {
                LevelOne.backgroundMusic.setMute(false);
                musicToggle.setText("Music On");
            } else {
                LevelOne.backgroundMusic.setMute(true);
                musicToggle.setText("Music Off");
            }

        });
        Button changeNameBtn = new Button("Change Name");
        changeNameBtn.setOnAction(e -> {
            // Switch to the SelectNameScene
            HelloApplication.mainStage.setScene(new SelectNameScene());
            HelloApplication.mainStage.setTitle("Select Character Name");
        });

        musicToggle.setFont(Properties.gameFont);
        musicToggle.setBackground(Background.fill(Color.BLACK));
        musicToggle.setTextFill(Color.WHITE);

        changeNameBtn.setFont(Properties.gameFont);
        changeNameBtn.setBackground(Background.fill(Color.BLACK));
        changeNameBtn.setTextFill(Color.WHITE);

        vbox.getChildren().addAll(musicToggle, changeNameBtn);
        vbox.setSpacing(10);
        vbox.setAlignment(Pos.CENTER);
        musicToggle.setAlignment(Pos.CENTER);
        this.setCenter(vbox);
    }
}