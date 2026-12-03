package nl.saxion.game.pressprotocol;

import com.badlogic.gdx.Input;

import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class PressProtocolGameScreen extends ScalableGameScreen {

        public static final float SCREEN_WORLD_WIDTH = 1920;
        public static final float SCREEN_WORLD_HEIGHT = 1000;

        public static final int QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
        public static final int HALF_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
        public static final int THREE_QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH * 3 / 4);

        public static final int QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 4);
        public static final int HALF_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 2);
        public static final int THREE_QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 3 / 4);

        public static final int THIRD_WIDTH = (int)(SCREEN_WORLD_WIDTH * 1.0 / 3);
        public static final int TWO_THIRDS_WIDTH = (int)(SCREEN_WORLD_WIDTH * 2.0 / 3);

        public static final int THIRD_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 1.0 / 3);
        public static final int TWO_THIRDS_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 2.0 / 3);

        public static final int CENTER_X = (int)(SCREEN_WORLD_WIDTH / 2);
        public static final int CENTER_Y = (int)(SCREEN_WORLD_HEIGHT / 2);

        public static final int CIRCLE_MARGIN = 20;
        
        public static final int CIRCLE_RADIUS = 150; //radius, in pixels
        public static final int CIRCLE1_X = CENTER_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE1_Y = CENTER_Y - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE2_X = CENTER_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE2_Y = CENTER_Y - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE3_X = CENTER_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE3_Y = CENTER_Y + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE4_X = CENTER_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE4_Y = CENTER_Y + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);


        // public static final int CIRCLE2_X = CENTER_X + (int)(R * 0.5);


        public PressProtocolGameScreen() {
            super((int)SCREEN_WORLD_WIDTH, (int)SCREEN_WORLD_HEIGHT);
        }   

    @Override
    public void show() {
        GameApp.addFont("roboto32","src/main/resources/fonts/Roboto_SemiBold.ttf", 32);
        GameApp.addFont("roboto64","src/main/resources/fonts/Roboto_SemiBold.ttf", 64);
        GameApp.addFont("roboto12","src/main/resources/fonts/Roboto_SemiBold.ttf", 12);
        GameApp.addTexture("background", "textures/Background.jpg");
    }

    @Override
    public void render(float delta) {
        GameApp.setResizable(true);
        super.render(delta);
        GameApp.clearScreen();
        GameApp.startShapeRenderingFilled();
        GameApp.startSpriteRendering();

        
        GameApp.drawCircle(CIRCLE1_X, CIRCLE1_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE2_X, CIRCLE2_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE3_X, CIRCLE3_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE4_X, CIRCLE4_Y, CIRCLE_RADIUS, "yellow-200");

        if (GameApp.isButtonPressed(Input.Buttons.LEFT) && (int)hypotenuse((double)GameApp.getMousePositionInWindowX(), (double)GameApp.getMousePositionInWindowX()) < CIRCLE_RADIUS) {
            GameApp.drawRect(40,40,40,200, "yellow-700");
        }
        
        GameApp.drawText("roboto64", "Hallo - time left: ", 40, 40, "yellow-700");
        GameApp.drawTexture("Background", 0, 0, getWorldWidth(), getWorldHeight());
        GameApp.endSpriteRendering();
        GameApp.endShapeRendering(); 
    }
    @Override
    public void hide() {
        GameApp.disposeTexture("Background");
    }

    public class Level {
        String instruction = "";
        int level_duration = 0;
        
    }

    public double hypotenuse (double  a , double b) {
        return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    }
}

