package nl.saxion.game.pressprotocol;

import com.badlogic.gdx.Input;

import nl.saxion.gameapp.GameApp;
import nl.saxion.gameapp.screens.ScalableGameScreen;

public class PressProtocolGameScreen extends ScalableGameScreen {

        public static final float SCREEN_WORLD_WIDTH = 1920;
        public static final float SCREEN_WORLD_HEIGHT = 1000;
        //berrekeningen voor coördinaten één vierde, de helft, en drie vierde, van scherm breete, en scherm hoogte.
        public static final int QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
        public static final int HALF_WIDTH = (int)(SCREEN_WORLD_WIDTH / 4);
        public static final int THREE_QUARTER_WIDTH = (int)(SCREEN_WORLD_WIDTH * 3 / 4);

        public static final int QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 4);
        public static final int HALF_HEIGHT = (int)(SCREEN_WORLD_HEIGHT / 2);
        public static final int THREE_QUARTER_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 3 / 4);
        //berrekeningen voor coördinaten één derde, en twee derde breete en hoogte.
        public static final int THIRD_WIDTH = (int)(SCREEN_WORLD_WIDTH * 1.0 / 3);
        public static final int TWO_THIRDS_WIDTH = (int)(SCREEN_WORLD_WIDTH * 2.0 / 3);

        public static final int THIRD_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 1.0 / 3);
        public static final int TWO_THIRDS_HEIGHT = (int)(SCREEN_WORLD_HEIGHT * 2.0 / 3);
        //berekeningen voor scherm centrum.
        public static final int CENTER_X = (int)(SCREEN_WORLD_WIDTH / 2);
        public static final int CENTER_Y = (int)(SCREEN_WORLD_HEIGHT / 2);

        public static final int CIRCLE_MARGIN = 100; //hoeveel ruimte tussen de knoppen, in pixels
        
        public static final int CIRCLE_RADIUS = 150; //radius, in pixels
        //vastgezette berrekeningen voor de locaties van de 4 circels (knoppen)
        public static final int CIRCLE1_X = CENTER_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE1_Y = CENTER_Y - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE2_X = CENTER_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE2_Y = CENTER_Y - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE3_X = CENTER_X - (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE3_Y = CENTER_Y + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        public static final int CIRCLE4_X = CENTER_X + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);
        public static final int CIRCLE4_Y = CENTER_Y + (int)(CIRCLE_RADIUS + CIRCLE_MARGIN);

        //overige variablen
        public double remainingTime = 5;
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
        remainingTime = 5d;
    }

    @Override
    public void render(float delta) {
        GameApp.setResizable(true);
        super.render(delta);
        GameApp.clearScreen();
        GameApp.startShapeRenderingFilled();
        GameApp.startSpriteRendering();

        //reynouts code, tel af per delta (timer die afteld)
        remainingTime -= delta;
        if (remainingTime <= 0) {
            System.out.println("Time's up!");
            //run function for next task, and check if task is finished
            gameOver();
            remainingTime = 5d;
        }
        
        GameApp.drawCircle(CIRCLE1_X, CIRCLE1_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE2_X, CIRCLE2_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE3_X, CIRCLE3_Y, CIRCLE_RADIUS, "yellow-200");
        GameApp.drawCircle(CIRCLE4_X, CIRCLE4_Y, CIRCLE_RADIUS, "yellow-200");

        if (GameApp.isButtonPressed(Input.Buttons.LEFT) ) {
            GameApp.drawRect(40,40,40,200, "yellow-700");
        }
        String timeLeft = "Hallo - time left: "+ (int) Math.ceil(remainingTime);
        GameApp.drawText("roboto64",  timeLeft, (int)getTextCentre_X_FromtText("roboto64", timeLeft, (double)CENTER_X), (int)getTextCentre_Y_FromtText("roboto64", timeLeft, (double)CENTER_Y), "white");

        
        GameApp.endSpriteRendering();
        GameApp.endShapeRendering();
    }
    @Override
    public void hide() {
        GameApp.disposeTexture("Background");
        GameApp.disposeFont("roboto32");
        GameApp.disposeFont("roboto64");
        GameApp.disposeFont("roboto12");
    }

    public class Level {
        String instruction = "";
        int remainingTime = 0;
        
    }

    //functie voor afstand tussen 2 punten — combinatie van punt1(x1,y1) en punt2(x2,y2).
    public double hypotenuse (double  x1, double y1, double x2 , double y2) {
        return Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1-y2), 2));
    }

    //omdat text links onder begint met tekenen gebruiken we helper functie die de text centrum voor x en y returns..
    public double getTextCentre_X_FromtText(String font, String text, double x) {
        return x - (GameApp.getTextWidth(font, text) / 2d);
    };
    public double getTextCentre_Y_FromtText(String font, String text, double y) {
        return y -GameApp.getTextHeight(font, text) / 2d;
    };


    //code van , fred jumpscare.
    private void gameOver() {

    }

}

