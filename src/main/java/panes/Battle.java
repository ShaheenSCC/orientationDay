package panes;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.orientationday.Properties;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

import static org.example.orientationday.Helper.*;
import static panes.LevelOne.weapon;
import static panes.SelectName.FILE_NAME;


/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 07-07-25
 * Battle system and GUI
 */
public class Battle extends BorderPane {
    public static boolean skellyDefeated = false;
    public static boolean bossDefeated = false;
    public static String enemy = "skelly";

    int enemyHealth = 100;
    int partyHealth = 100;
    int turn = 1;
    Random r = new Random();
    int dmg;
    public static MediaPlayer backgroundMusic;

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

    public Battle(){
        //Sets in battle bool to true
        Properties.IN_BATTLE = true;

        //Background music and image
        Image background = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/battleBackground.png"));
        BackgroundImage bgImg = new BackgroundImage(
                background,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(Properties.BATTLE_SCREEN_WIDTH, Properties.BATTLE_SCREEN_HEIGHT, false, false, true, true));
        this.setBackground(new Background(bgImg));

        if (backgroundMusic == null) {
            File musicFile = new File("Music/battleTheme.mp3");
            Media media = new Media(musicFile.toURI().toString());
            backgroundMusic = new MediaPlayer(media);
            backgroundMusic.setCycleCount(MediaPlayer.INDEFINITE); // loop music
            backgroundMusic.play();
        }

        if (!backgroundMusic.isMute()) {
            backgroundMusic.play(); // resume if not muted
        }

        //Sound bits
        String swordSoundFile = "Sounds/swordHit.wav";
        String thudSoundFile = "Sounds/thud.wav";
        String sparkleSoundFile = "Sounds/sparkle.wav";
        String whipSoundFile = "Sounds/whip.wav";

        //Character sprites
        Image lotus = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/lotus2.png"));
        ImageView lotusView = new ImageView(lotus);
        lotusView.setFitHeight(170);
        lotusView.setFitWidth(150);

        Image will = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/will2.png"));
        ImageView willView = new ImageView(will);
        willView.setFitHeight(170);
        willView.setFitWidth(150);

        Image ruben = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/ruben2.png"));
        ImageView rubenView = new ImageView(ruben);
        rubenView.setFitHeight(170);
        rubenView.setFitWidth(150);

        //Adds sprites to VBox
        VBox characters = new VBox();
        characters.setSpacing(25);
        characters.getChildren().addAll(lotusView, willView, rubenView);
        this.getChildren().add(characters);

        //Moves VBox over for better look
        characters.setLayoutX(700);
        characters.setLayoutY(30);

        //Skelly sprite
        Image skelly = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/skelly.png"));
        ImageView skellyView = new ImageView(skelly);
        skellyView.setFitHeight(200);
        skellyView.setFitWidth(220);

        //Boss sprite
        Image boss = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/boss.png"));
        ImageView bossView = new ImageView(boss);
        bossView.setFitHeight(500);
        bossView.setFitWidth(275);

        //Adds skelly to screen if boss isn't defeated
        if (enemy.equals("skelly")){
            this.getChildren().add(skellyView);
            skellyView.setLayoutX(100);
            skellyView.setLayoutY(300);
        } else {
            this.getChildren().add(bossView);
            bossView.setLayoutX(100);
            bossView.setLayoutY(100);
        }

        //Text to display turn
        Text textTurn = new Text();
        textTurn.setFont(Properties.gameFont);

        //Text to display damage taken
        Text dmgTaken = new Text();
        dmgTaken.setFont(Properties.gameFont);

        //Text to display party health
        Text prtyHealthText = new Text("Party health: " + partyHealth + "/100");
        prtyHealthText.setFont(Properties.gameFont);

        //Text to display enemy health
        Text skellyHealthText = new Text("Enemy health: " + enemyHealth + "/100");
        skellyHealthText.setFont(Properties.gameFont);

        //Adds health bars to and dmg taken to Hbox and Vbox and adds to screen
        HBox healthText = new HBox(skellyHealthText, prtyHealthText);
        healthText.setSpacing(20);
        VBox dmgAndHealth = new VBox(dmgTaken, healthText);
        dmgAndHealth.setSpacing(10);
        this.getChildren().add(dmgAndHealth);
        dmgAndHealth.setLayoutX(200);
        dmgAndHealth.setLayoutY(90);

        //Button
        Button attack = new Button("ATTACK!");
        VBox buttonBox = new VBox(textTurn, attack);
        buttonBox.setSpacing(15);
        this.getChildren().add(buttonBox);
        buttonBox.setLayoutY(500);
        buttonBox.setLayoutX(350);
        attack.setMinWidth(200);
        attack.setMinHeight(50);
        attack.setFont(Properties.gameFont);
        attack.setTextFill(Color.WHITE);
        attack.setBackground(Background.fill(Color.BLACK));

        //Close button that will show after battle
        Button exit = new Button("CLOSE");
        exit.setFont(Properties.gameFont);
        exit.setMinWidth(200);
        exit.setMinHeight(50);
        exit.setTextFill(Color.WHITE);
        exit.setBackground(Background.fill(Color.BLACK));

        //Text that will display when game ends
        Text wins = new Text();
        wins.setFont(Properties.gameFont);

        //Adds exit and wins to a Vbox
        VBox ending = new VBox(wins, exit);
        ending.setSpacing(15);

        //Battle system
        attack.setOnAction(actionEvent -> {
            switch (turn) {
                //MC turn
                case 1:
                    playSound(swordSoundFile);
                    playSound(swordSoundFile);
                    friendlyHit(lotusView);
                    textTurn.setText(characterName + "'s turn!");
                    if (weapon.equals("none")) {
                        dmg = r.nextInt(15) + 7;
                    } else {
                        dmg = r.nextInt(15) + 30;
                    }
                    enemyHealth -= dmg;
                    dmgTaken.setText("The enemy has taken " + dmg + " damage!");
                    break;
                //Enemy turn
                case 2:
                    playSound(whipSoundFile);
                    enemyHit(skellyView);
                    enemyHit(bossView);
                    textTurn.setText("Enemy's turn!");
                    dmg = r.nextInt(15) + 8;
                    partyHealth -= dmg;
                    dmgTaken.setText("The party has taken " + dmg + " damage!");
                    break;
                //Wills turn
                case 3:
                    playSound(thudSoundFile);
                    friendlyHit(willView);
                    textTurn.setText("Will's turn!");
                    if (weapon.equals("none")) {
                        dmg = r.nextInt(15) + 8;
                    } else {
                        dmg = r.nextInt(15) + 30;
                    }                    enemyHealth -= dmg;
                    dmgTaken.setText("The enemy has taken " + dmg + " damage!");
                    break;
                //Enemy turn 2
                case 4:
                    playSound(whipSoundFile);
                    enemyHit(skellyView);
                    enemyHit(bossView);
                    textTurn.setText("Enemy's turn!");
                        dmg = r.nextInt(15) + 8;
                    partyHealth -= dmg;
                    dmgTaken.setText("The party has taken " + dmg + " damage!");
                    break;
                //Ruben's turn
                case 5:
                    playSound(sparkleSoundFile);
                    friendlyHit(rubenView);
                    textTurn.setText("Ruben's turn!");
                    if (weapon.equals("none")) {
                        dmg = r.nextInt(15) + 6;
                    } else {
                        dmg = r.nextInt(15) + 30;
                    }                    enemyHealth -= dmg;
                    dmgTaken.setText("The enemy has taken " + dmg + " damage!");
                    break;
                //Enemy's turn 3
                case 6:
                    playSound(whipSoundFile);
                    enemyHit(skellyView);
                    enemyHit(bossView);
                    textTurn.setText("Enemy's turn!");
                    dmg = r.nextInt(15) + 8;
                    partyHealth -= dmg;
                    dmgTaken.setText("The party has taken " + dmg + " damage!");
                    break;
            }

            // Update UI
            prtyHealthText.setText("Party health: " + partyHealth + "/100");
            skellyHealthText.setText("Enemy health: " + enemyHealth + "/100");

            // Check for win/lose
            if (partyHealth <= 0) {
                wins.setText("Enemy wins!");
                rotateOnDefeat(rubenView,90);
                rotateOnDefeat(willView, 90);
                rotateOnDefeat(lotusView,90);
                this.getChildren().add(ending);
                ending.setLayoutX(350);
                ending.setLayoutY(400);
                attack.setDisable(true);
            } else if (enemyHealth <= 0) {
                if (skellyDefeated) {
                    bossDefeated = true;
                    rotateOnDefeat(bossView, -90);
                }
                skellyDefeated = true;
                wins.setText("You win!");
                rotateOnDefeat(skellyView,-90);
                this.getChildren().add(ending);
                ending.setLayoutX(350);
                ending.setLayoutY(400);
                attack.setDisable(true);
            } else {
                // Go to next turn
                turn = (turn % 6) + 1;
            }
        });
        exit.setOnAction(actionEvent -> {
            Stage stage = (Stage) getScene().getWindow();
            stage.close();
        });
    }
}