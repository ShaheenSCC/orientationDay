package org.example.orientationday;

import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.io.File;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Used for Methods
 */
public class Helper {
    //Rotate on death
    public static void rotateOnDefeat(ImageView view, int angle) {
        RotateTransition rotate = new RotateTransition(Duration.seconds(1), view);
        rotate.setByAngle(angle);
        rotate.play();
    }

    //Hit ani 1
    public static void enemyHit(ImageView target) {
        TranslateTransition hit = new TranslateTransition(Duration.millis(100), target);
        hit.setByX(20);
        TranslateTransition back = new TranslateTransition(Duration.millis(100), target);
        back.setByX(-20);

        hit.setOnFinished(e -> back.play());
        hit.play();
    }

    //Hit ani 2
    public static void friendlyHit(ImageView character) {
        TranslateTransition forward = new TranslateTransition(Duration.millis(150), character);
        forward.setByX(-50);
        TranslateTransition back = new TranslateTransition(Duration.millis(150), character);
        back.setByX(50);

        forward.setOnFinished(e -> back.play());
        forward.play();
    }

    //Audio player
    public static void playSound(String path) {
        Media sound = new Media(new File(path).toURI().toString());
        MediaPlayer player = new MediaPlayer(sound);
        player.play();
    }

    public static void slideText(Node node, double duration) {
        TranslateTransition translateTransition = new TranslateTransition();
        translateTransition.setNode(node);
        translateTransition.setDuration(Duration.seconds(duration));
        translateTransition.setInterpolator(Interpolator.EASE_OUT);
        translateTransition.setFromX(-1500);
        translateTransition.setToX(0);
        translateTransition.play();
    }

    public static void moveTextUp (Node node, int toY, double delay) {
        TranslateTransition translateTransition = new TranslateTransition();
        translateTransition.setNode(node);
        translateTransition.setDuration(Duration.seconds(2.5));
        translateTransition.setFromY(node.getLayoutY());
        translateTransition.setToY(toY);
        translateTransition.setDelay(Duration.seconds(delay));
        translateTransition.play();
    }

    public static void positionLabelAboveImage(Text label, ImageView image, String weapon, Boolean isRight) {
        if (weapon == "none") {
            double labelX = image.getLayoutX() + (image.getFitWidth() - label.getLayoutBounds().getWidth()) / 2;
            double labelY = image.getLayoutY() - 10;
            label.setLayoutX(labelX);
            label.setLayoutY(labelY);
        }
        if (weapon == "sword") {
            if (!isRight) {
                double labelX = image.getLayoutX() + (image.getFitWidth() - label.getLayoutBounds().getWidth()) / 2 + 45;
                double labelY = image.getLayoutY() - 10;
                label.setLayoutX(labelX);
                label.setLayoutY(labelY);
            }
            if (isRight) {
                double labelX = image.getLayoutX() + (image.getFitWidth() - label.getLayoutBounds().getWidth()) / 2 -40 ;
                double labelY = image.getLayoutY() - 10;
                label.setLayoutX(labelX);
                label.setLayoutY(labelY);
            }


        }
    }
}
