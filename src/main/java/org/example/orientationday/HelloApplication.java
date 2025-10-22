package org.example.orientationday;

import javafx.application.Application;
import javafx.stage.Stage;
import scenes.*;

import java.io.File;

import static panes.LevelOne.readCharacterName;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Hello Application runs the game! (It wasn't letting me use anything else for some reason idk)
 */
public class HelloApplication extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    public static CreditsMenuScene creditsMenuScene;
    public static MainMenuScene mainMenuScene;
    public static LevelOneScene levelOneScene;
    public static SelectNameScene selectNameScene;
    public static SettingsScene settingsScene;


    public static Stage mainStage;

    @Override
    public void start(Stage primaryStage) {
        // Initialize all scenes here
        mainMenuScene = new MainMenuScene();
        settingsScene = new SettingsScene();
        creditsMenuScene = new CreditsMenuScene();
        selectNameScene = new SelectNameScene();

        mainStage = primaryStage;
        mainStage.setTitle("Orientation Day");
        mainStage.setScene(mainMenuScene);
        mainStage.show();

    }
}