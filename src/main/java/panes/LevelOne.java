package panes;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.example.orientationday.Properties;
import scenes.BattleScene;
import scenes.CreditsMenuScene;

import java.io.*;

import static org.example.orientationday.Helper.positionLabelAboveImage;
import static panes.Battle.enemy;
import static panes.Battle.skellyDefeated;
import static panes.Battle.bossDefeated;

import static panes.SelectName.FILE_NAME;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-22-25
 * Exploration part of the game
 */
public class LevelOne extends BorderPane {
    Stage stage = new Stage();
    public static String weapon = "none";
    boolean isRight = false;
    public static Text nameLabel;
    public static MediaPlayer backgroundMusic;

    public ImageView skellyView;
    public ImageView bossView;

    // Container for sprites and labels
    private Pane gamePane;

    public static String readCharacterName(File filename) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))) {
            return bufferedReader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
            return "Unknown";
        }
    }

    String characterName = readCharacterName(new File(FILE_NAME));


    public LevelOne() {
        // Background images
        Image image1 = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/Hallway1.png"));
        Image image2 = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/Hallway2.png"));

        BackgroundImage bgImage1 = new BackgroundImage(image1, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT, false, false, true, true));
        BackgroundImage bgImage2 = new BackgroundImage(image2, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Properties.SCREEN_WIDTH, Properties.SCREEN_HEIGHT, false, false, true, true));

        this.setBackground(new Background(bgImage1));

        // Music setup
        if (backgroundMusic == null) {
            File musicFile = new File("Music/mainTheme.mp3");
            Media media = new Media(musicFile.toURI().toString());
            backgroundMusic = new MediaPlayer(media);
            backgroundMusic.setCycleCount(MediaPlayer.INDEFINITE);
            backgroundMusic.play();
        } else {
            if (!backgroundMusic.isMute()) {
                backgroundMusic.play();
            }
        }

        // Character name label
        nameLabel = new Text(characterName);
        nameLabel.setFont(Properties.gameFont);

        // Images for player and enemies
        Image lotus = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/lotus.png"));
        Image mirroredLotus = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/mirroredLotus.png"));
        Image lotus2 = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/lotus2.png"));
        Image mirroredLotus2 = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/mirroredLotus2.png"));
        Image skellyImg = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/mirroredSkelly.png"));

        // Player ImageView
        ImageView lotusView = new ImageView(mirroredLotus);
        lotusView.setFitHeight(425);
        lotusView.setFitWidth(225);

        // Initialize gamePane for sprites
        gamePane = new Pane();
        this.setCenter(gamePane);

        // Add player and label to gamePane
        gamePane.getChildren().add(lotusView);
        gamePane.getChildren().add(nameLabel);

        // Setup Skelly if not defeated
        if (!skellyDefeated) {
            skellyView = new ImageView(skellyImg);
            skellyView.setFitHeight(400);
            skellyView.setFitWidth(345);
            enemy = "skelly";
            skellyView.setLayoutX(Properties.SCREEN_WIDTH - skellyView.getFitWidth());
            skellyView.setLayoutY(Properties.SCREEN_HEIGHT - skellyView.getFitHeight());
            gamePane.getChildren().add(skellyView);
        }

        // Setup boss if skelly defeated and boss not defeated
        Background currentBg = this.getBackground();
        if (skellyDefeated && !bossDefeated && currentBg.getImages().contains(bgImage2)) {
            enemy = "boss";
            Image bossImage = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/boss.png"));
            bossView = new ImageView(bossImage);
            bossView.setFitHeight(700);
            bossView.setFitWidth(400);
            bossView.setLayoutX(Properties.SCREEN_WIDTH - bossView.getFitWidth());
            bossView.setLayoutY(Properties.SCREEN_HEIGHT - bossView.getFitHeight());
            gamePane.getChildren().add(bossView);
        }

        // Setup enemy click handlers for both enemies
        setupEnemyClickHandler();

        // Position player and label
        lotusView.setLayoutX(0);
        lotusView.setLayoutY(Properties.SCREEN_HEIGHT - lotusView.getFitHeight());

        positionLabelAboveImage(nameLabel, lotusView, weapon, isRight);

        // Movement handling
        this.setFocusTraversable(true);
        this.requestFocus();

        this.setOnKeyPressed(e -> {
            double newX = lotusView.getLayoutX();
            double newY = lotusView.getLayoutY();

            switch (e.getCode()) {
                case DIGIT1:
                    weapon = "none";
                    if (isRight) {
                        lotusView.setImage(mirroredLotus);
                    } else {
                        lotusView.setImage(lotus);
                    }
                    lotusView.setFitWidth(225);
                    break;
                case DIGIT2:
                    weapon = "sword";
                    if (isRight) {
                        lotusView.setImage(mirroredLotus2);
                    } else {
                        lotusView.setImage(lotus2);
                    }
                    lotusView.setFitWidth(350);
                    break;
                case LEFT:
                    if (weapon.equals("sword")) {
                        newX -= 225;
                    } else {
                        newX -= 75;
                    }
                    if (newX < 0) {
                        newX = 0;  // prevent leaving to left
                    }
                    isRight = false;
                    if (weapon.equals("sword")) {
                        lotusView.setImage(lotus2);
                    } else {
                        lotusView.setImage(lotus);
                    }
                    break;
                case RIGHT:
                    if (weapon.equals("sword")) {
                        newX += 225;
                    } else {
                        newX += 75;
                    }
                    isRight = true;
                    if (weapon.equals("sword")) {
                        lotusView.setImage(mirroredLotus2);
                    } else {
                        lotusView.setImage(mirroredLotus);
                    }

                    // Handle background transition logic
                    if (newX > Properties.SCREEN_WIDTH - lotusView.getFitWidth()) {
                        if (!skellyDefeated) {
                            // Block movement to next area if Skelly not defeated
                            newX = Properties.SCREEN_WIDTH - lotusView.getFitWidth();
                        } else if (this.getBackground().getImages().contains(bgImage1)) {
                            // Switch to background 2
                            this.setBackground(new Background(bgImage2));
                            newX = 10; // Reset player X position
                            enemy = "boss";

                            // Add boss if needed
                            if (bossView == null && !bossDefeated) {
                                Image bossImage = new Image(getClass().getResourceAsStream("/org/example/orientationday/images/boss.png"));
                                bossView = new ImageView(bossImage);
                                bossView.setFitHeight(700);
                                bossView.setFitWidth(400);
                                bossView.setLayoutX(Properties.SCREEN_WIDTH - bossView.getFitWidth());
                                bossView.setLayoutY(Properties.SCREEN_HEIGHT - bossView.getFitHeight());
                                setupEnemyClickHandler();
                                gamePane.getChildren().add(bossView);

                            }

                        } else if (this.getBackground().getImages().contains(bgImage2)) {
                            // Already on background 2 and walking right
                            if (bossDefeated) {
                                // All enemies defeated and player walks off-screen → show credits
                                stage = new Stage();
                                stage.setScene(new CreditsMenuScene());
                                stage.setTitle("Credits");
                                stage.show();
                            } else {
                                newX = Properties.SCREEN_WIDTH - lotusView.getFitWidth(); // block right
                            }
                        }
                    }
                    break;

            }


            lotusView.setLayoutX(newX);
            lotusView.setLayoutY(newY);
            positionLabelAboveImage(nameLabel, lotusView, weapon, isRight);
        });
    }

    private void setupEnemyClickHandler() {
        if (skellyView != null) {
            skellyView.setOnMouseClicked(event -> openBattleStage("Skelly Fight"));
        }
        if (bossView != null) {
            bossView.setOnMouseClicked(event -> openBattleStage("Boss Fight"));
        }
    }

    private void openBattleStage(String title) {
        if (!stage.isShowing()) {
            stage.setTitle(title);
            stage.setScene(new BattleScene());
            stage.show();
            backgroundMusic.pause();
        }

        stage.setOnHidden(event -> {
            backgroundMusic.play();
            if (Battle.backgroundMusic != null) {
                Battle.backgroundMusic.stop();
            }
            // Remove defeated enemies from gamePane
            if (skellyDefeated && skellyView != null) {
                gamePane.getChildren().remove(skellyView);
                skellyView = null;
            }
            if (bossDefeated && bossView != null) {
                gamePane.getChildren().remove(bossView);
                bossView = null;
            }
        });
    }

    public static void updateCharacterName(String newName) {
        nameLabel.setText(newName);
    }
}
