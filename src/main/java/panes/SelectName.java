package panes;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;
import scenes.IntroScene;
import scenes.LevelOneScene;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.example.orientationday.HelloApplication.levelOneScene;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-28-25
 * Select Name
 */
public class SelectName extends BorderPane {

    public static final String FILE_NAME = "character_name.txt";

    public SelectName() {
        //Sound bit
        File clickFile = new File("Sounds/click.wav");
        Media click = new Media(clickFile.toURI().toString());

        this.setBackground(Background.fill(Color.MAROON));

        Label promptLabel = new Label("Enter your character's name");
        promptLabel.setFont(Properties.gameFont);
        promptLabel.setTextFill(Color.WHITE);
        promptLabel.setBackground(Background.fill(Color.BLACK));
        promptLabel.setMinSize(50,30);
        TextField nameField = new TextField();
        nameField.setMaxSize(300,10);
        Button confirmButton = new Button("Confirm");
        confirmButton.setFont(Properties.gameFont);
        confirmButton.setBackground(Background.fill(Color.BLACK));
        confirmButton.setTextFill(Color.WHITE);
        Label resultLabel = new Label();

        confirmButton.setOnAction(event -> {
            MediaPlayer clickPlayer = new MediaPlayer(click);
            clickPlayer.play();
            String characterName = nameField.getText().trim();
            resultLabel.setFont(Properties.gameFont);
            resultLabel.setBackground(Background.fill(Color.BLACK));
            resultLabel.setTextFill(Color.WHITE);

            if (!characterName.isEmpty()) {
                // Save name to file
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                    writer.write(characterName);
                    resultLabel.setText("Name saved! Your character is: " + characterName);

                    // Build a fresh Intro after saving the name
                    writer.close();
                    HelloApplication.mainStage.setScene(new LevelOneScene());
                    HelloApplication.mainStage.setTitle("Intro");

                } catch (IOException e) {
                    resultLabel.setText("Failed to save name: " + e.getMessage());
                }
            } else {
                resultLabel.setText("Please enter a name.");

            }
        });

        VBox root = new VBox(10, promptLabel, nameField, confirmButton, resultLabel);
        promptLabel.setAlignment(Pos.CENTER);
        nameField.setAlignment(Pos.CENTER);
        confirmButton.setAlignment(Pos.CENTER);
        resultLabel.setAlignment(Pos.CENTER);
        root.setAlignment(Pos.CENTER);
        this.setCenter(root);




    }

}
