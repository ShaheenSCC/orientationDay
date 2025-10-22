package panes;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import org.example.orientationday.Helper;
import org.example.orientationday.Properties;

import static org.example.orientationday.Helper.moveTextUp;
import static org.example.orientationday.Helper.slideText;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Credits Menu
 */
public class CreditsMenu extends BorderPane {

    public CreditsMenu() {
        this.setBackground(Background.fill(Color.MAROON));

        //Create Text Nodes
        Text credits = new Text("CREDITS");
        Text programmedBy = new Text("Programmed by: ");
        Text eveName = new Text("Eve Greenacre");
        Text shaheenName = new Text("Shaheen Murad");
        Text musicBy = new Text("Music & Sound Effects By: Eve Greenacre");
        Text animationsBy = new Text("Animations & Transitions By: Shaheen Murad");
        Text artworkBy = new Text("Artwork By: Eve Greenacre");
        Text java200 = new Text("JAVA 200 Final Project :D");
        Node[] firstBlock = {credits,programmedBy, eveName, shaheenName };
        Node[] secondBlock = {musicBy, animationsBy, artworkBy};

        //fonts
        for (Node node : firstBlock) {
            ((Text) node).setFont(Properties.titleFont);
        }
        credits.setFont(Properties.titleFont);
        for (Node node : secondBlock) {
            ((Text) node).setFont(Properties.titleFont);
        }
        java200.setFont(Properties.logoFont);


        //Translate Transitions
        for (int i = 0; i < firstBlock.length; i++) {
            slideText(firstBlock[i], 1.5 + i * 0.5);
            moveTextUp(firstBlock[i], -250, 1.6 + i * 0.5);
        }


        for (int i = 0; i < secondBlock.length; i++) {
            slideText(secondBlock[i], 7 + i * 0.5);
            moveTextUp(secondBlock[i], -175, 6 + i );
        }

        slideText(java200,9);
        moveTextUp(java200, -125, 10);


        VBox creditsVbox = new VBox(credits, programmedBy, eveName, shaheenName,musicBy, animationsBy, artworkBy,java200);
        creditsVbox.setSpacing(5);
        creditsVbox.setAlignment(Pos.CENTER);
        this.setCenter(creditsVbox);

    }

}
