package panes;

import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;

import scenes.CreditsMenuScene;
import scenes.IntroScene;
import scenes.LevelOneScene;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import static org.example.orientationday.HelloApplication.*;
import static panes.SelectName.FILE_NAME;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Main Menu
 */
public class MainMenu extends BorderPane {

    public MainMenu() {
        this.setBackground(Background.fill(Color.MAROON));
        //FX Setup
        Text title = new Text("Orientation Day");
        Button start = new Button("Start");
        Button settings = new Button("Settings");
        Button credits = new Button("Credits");

        //Sound bit
        File clickFile = new File("Sounds/click.wav");
        Media click = new Media(clickFile.toURI().toString());

        //button colors
        start.setBackground(Background.fill(Color.BLACK));
        settings.setBackground(Background.fill(Color.BLACK));
        credits.setBackground(Background.fill(Color.BLACK));

        //button text color
        start.setTextFill(Color.WHITE);
        settings.setTextFill(Color.WHITE);
        credits.setTextFill(Color.WHITE);

        //Fonts
        title.setFont(Properties.logoFont);
        start.setFont(Properties.gameFont);
        settings.setFont(Properties.gameFont);
        credits.setFont(Properties.gameFont);

        //Button sizing
        start.setMinWidth(Properties.MENU_BUTTON_WIDTH);
        settings.setMinWidth(Properties.MENU_BUTTON_WIDTH);
        credits.setMinWidth(Properties.MENU_BUTTON_WIDTH);

        start.setMinHeight(Properties.MENU_BUTTON_HEIGHT);
        settings.setMinHeight(Properties.MENU_BUTTON_HEIGHT);
        credits.setMinHeight(Properties.MENU_BUTTON_HEIGHT);

        //Transitions

        //Title Trans
        TranslateTransition titleTrans = new TranslateTransition();
        titleTrans.setDuration(Duration.seconds(2.5));
        titleTrans.setInterpolator(Interpolator.EASE_IN);
        titleTrans.setNode(title);
        titleTrans.setFromX(0);
        titleTrans.setToX(0);
        titleTrans.setFromY(-1500);
        titleTrans.setToY(0);
        titleTrans.play();
        //Play Button Trans
        TranslateTransition playTrans = new TranslateTransition();
        playTrans.setDuration(Duration.seconds(2));
        playTrans.setInterpolator(Interpolator.EASE_IN);
        playTrans.setNode(start);
        playTrans.setFromX(2000);
        playTrans.setToX(0);
        playTrans.setFromY(1500);
        playTrans.setToY(0);
        playTrans.play();

        //Settings Button Trans
        TranslateTransition settingsTrans = new TranslateTransition();
        settingsTrans.setDuration(Duration.seconds(1.5));
        settingsTrans.setInterpolator(Interpolator.EASE_IN);
        settingsTrans.setNode(settings);
        settingsTrans.setFromX(-2000);
        settingsTrans.setToX(0);
        settingsTrans.setFromY(-1500);
        settingsTrans.setToY(0);
        settingsTrans.play();

        //Credits Button Trans
        TranslateTransition creditsTrans = new TranslateTransition();
        creditsTrans.setDuration(Duration.seconds(1));
        creditsTrans.setInterpolator(Interpolator.EASE_IN);
        creditsTrans.setNode(credits);
        creditsTrans.setFromX(4000);
        creditsTrans.setToX(0);
        creditsTrans.setFromY(4500);
        creditsTrans.setToY(0);
        creditsTrans.play();

        //Credits Button Action
        credits.setOnAction(e -> {
            MediaPlayer clickPlayer = new MediaPlayer(click);
            clickPlayer.play();
            HelloApplication.mainStage.setScene(new CreditsMenuScene());
        });

        //Play button action
        start.setOnAction(e -> {
            MediaPlayer clickPlayer = new MediaPlayer(click);
            clickPlayer.play();
            File nameFile = new File(FILE_NAME);
            String characterName = "";

            // Check if the file exists and contains a non-empty name
            if (levelOneScene == null) {
                if (nameFile.exists()) {
                    try (BufferedReader reader = new BufferedReader(new FileReader(nameFile))) {
                        characterName = reader.readLine();
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }


                if (characterName != null && !characterName.trim().isEmpty()) {
                    HelloApplication.mainStage.setScene(new LevelOneScene());
                    HelloApplication.mainStage.setTitle("Intro");
                } else {
                    HelloApplication.mainStage.setScene(selectNameScene);
                    HelloApplication.mainStage.setTitle("Character Name");
                }
            }

        });

        //settings button action
        settings.setOnAction(e -> {
            MediaPlayer clickPlayer = new MediaPlayer(click);
            clickPlayer.play();
            HelloApplication.mainStage.setScene(settingsScene);
        });

        //Adds nodes
        VBox menuButtons = new VBox(start, settings, credits);
        menuButtons.setAlignment(Pos.CENTER);
        menuButtons.setSpacing(10);
        VBox menuBox = new VBox(title, menuButtons);
        this.setCenter(menuBox);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setSpacing(100);

    }
}