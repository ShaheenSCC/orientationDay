package panes;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import org.example.orientationday.HelloApplication;
import org.example.orientationday.Properties;
import scenes.LevelOneScene;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import static org.example.orientationday.HelloApplication.levelOneScene;
import static panes.SelectName.FILE_NAME;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 07-09-25
 * Intro for the game
 */
public class Intro extends BorderPane {
    int textBox = 1;

    //Scans for users name
    public static String readCharacterName(File filename) {
        try {
            FileReader fileReader = new FileReader(filename);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            
            return bufferedReader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
            return "Unknown";
        }

    }

    //Declares name as var
    String characterName = readCharacterName(new File(FILE_NAME));

    public Intro(){
        //Background image
        Image background = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/introBackground.png"));
        Image background2 = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/Hallway3.png"));
        BackgroundImage bgImage = new BackgroundImage(
                background,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT, false, false, true, true)
        );
        this.setBackground(new Background(bgImage));

        //Character images
        Image lotus = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/lotus.png"));
        ImageView lotusView = new ImageView(lotus);
        lotusView.setFitHeight(425);
        lotusView.setFitWidth(225);

        Image will = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/will.png"));
        ImageView willView = new ImageView(will);
        willView.setFitHeight(425);
        willView.setFitWidth(225);

        Image ruben = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/mirroredRuben.png"));
        ImageView rubenView = new ImageView(ruben);
        rubenView.setFitHeight(425);
        rubenView.setFitWidth(225);

        //Text for voice lines
        Text lotusVoice = new Text();
        Text willVoice = new Text();
        Text rubenVoice = new Text();
        lotusVoice.setFont(Properties.gameFont);
        lotusVoice.setFill(Color.PURPLE);
        willVoice.setFont(Properties.gameFont);
        willVoice.setFill(Color.RED);
        rubenVoice.setFont(Properties.gameFont);
        rubenVoice.setFill(Color.BLUE);

        //Puts characters and text boxes into VBox
        VBox lotusBox = new VBox(lotusVoice, lotusView);
        VBox willBox = new VBox(willVoice, willView);
        VBox rubenBox = new VBox(rubenVoice, rubenView);

        //Places the vbox
        this.getChildren().add(lotusBox);
        this.getChildren().add(willBox);
        this.getChildren().add(rubenBox);
        lotusBox.setLayoutY(400);
        lotusBox.setLayoutX(1200);
        willBox.setLayoutY(400);
        willBox.setLayoutX(900);
        rubenBox.setLayoutX(400);
        rubenBox.setLayoutY(400);

        //Used this Platform - request focus because we could not use a normal one
        Platform.runLater(this::requestFocus);

        //this.setFocusTraversable(true);
        //this.requestFocus();

        //Intro scene and speech bubbles
        this.setOnKeyPressed(e ->{
            if (textBox >= 24){
                HelloApplication.mainStage.setScene(new LevelOneScene());
                HelloApplication.mainStage.setTitle("Level One");
            }
            switch (e.getCode()){
                case SPACE:
                    System.out.println(e.getCode());
                    switch (textBox){
                        case 1:
                            rubenVoice.setText("I don't know... this doesn't feel right...");
                            break;
                        case 2:
                            rubenVoice.setText("");
                            willVoice.setText("What? Breaking into \n our school at night?");
                            break;
                        case 3:
                            willVoice.setText("Awww are you scared Ruben?");
                            break;
                        case 4:
                            willVoice.setText("");
                            rubenVoice.setText("It's the night before orientation day.");
                            break;
                        case 5:
                            rubenVoice.setText("We haven't even started here yet,\n what if we get kicked out...?");
                            break;
                        case 6:
                            rubenVoice.setText("");
                            willVoice.setText("Hey, look at Ruben! He's such a wimp!");
                            break;
                        case 7:
                            willVoice.setText("");
                            rubenVoice.setText("SHUT UP!");
                            break;
                        case 8:
                            rubenVoice.setText("");
                            lotusVoice.setText("Listen you two... stop it.");
                            break;
                        case 9:
                            lotusVoice.setText("We are going to be here all \n night if y'all keep going.");
                            break;
                        case 10:
                            lotusVoice.setText("You both heard the rumors about\n this place at night.");
                            break;
                        case 11:
                            lotusVoice.setText("So let's go check this out before\n we have to get back to our dorms.");
                            break;
                        case 12:
                            lotusVoice.setText("");
                            willVoice.setText("K!");
                            rubenVoice.setText("...Okay...");
                        case 13:
                            willVoice.setText("");
                            rubenVoice.setText("");
                            BackgroundImage backgroundImage = new BackgroundImage(
                                    background2,
                                    BackgroundRepeat.NO_REPEAT,
                                    BackgroundRepeat.NO_REPEAT,
                                    BackgroundPosition.CENTER,
                                    new BackgroundSize(Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT, false, false, true, true)
                            );
                            this.setBackground(new Background(backgroundImage));
                            break;
                        case 14:
                            willVoice.setText("...And we made it in!");
                            break;
                        case 15:
                            willVoice.setText("");
                            rubenVoice.setText("Wait this door just locked!");
                            break;
                        case 16:
                            rubenVoice.setText("");
                            lotusVoice.setText("Well I guess we need\n to find a way out.");
                            break;
                        case 17:
                            lotusVoice.setText("");
                            willVoice.setText("Wait... what the hell is that?!");
                            break;
                        case 18:
                            willVoice.setText("");
                            rubenVoice.setText("HUH?! WHAT?!");
                            break;
                        case 19:
                            rubenVoice.setText("");
                            willVoice.setText("HA! GOT YA!");
                            break;
                        case 20:
                            willVoice.setText("");
                            lotusVoice.setText("No wait... look there is something!");
                            break;
                        case 21:
                            lotusVoice.setText("");
                            willVoice.setText("Lets go check it out!");
                            break;
                        case 22:
                            willVoice.setText("");
                            rubenVoice.setText("NO THE HELL WE ARE NOT!");
                            break;
                        case 23:
                            rubenVoice.setText("");
                            break;
                    }
                    textBox += 1;
                    break;
            }
        });
    }
}