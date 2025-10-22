package org.example.orientationday;

import javafx.scene.text.Font;

/**
 * @author : Eve Greenacre, Shaheen Murad
 * @since : 06-18-25
 * Properties for the program
 */
public class Properties {
    //Screen size
    public static final int SCREEN_WIDTH = 1536;
    public static final int SCREEN_HEIGHT = 870;

    //Screen size for battle
    public static final int BATTLE_SCREEN_WIDTH = 900;
    public static final int BATTLE_SCREEN_HEIGHT = 600;

    //in battle bool
    public static boolean IN_BATTLE = false;

    //Title Font
    //menu buttons font
    //menu buttons size
    public static final int MENU_BUTTON_WIDTH = 250;
    public static final int MENU_BUTTON_HEIGHT = 50;

    public static Font logoFont = Font.loadFont(Properties.class.getResourceAsStream("fonts/PixelifySans-VariableFont_wght.ttf"),72);
    public static Font gameFont = Font.loadFont(Properties.class.getResourceAsStream("fonts/PixelifySans-VariableFont_wght.ttf"),20);
    public static Font titleFont = Font.loadFont(Properties.class.getResourceAsStream("fonts/PixelifySans-VariableFont_wght.ttf"),40);
}