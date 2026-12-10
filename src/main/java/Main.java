import zero.ui.Label;
import javafx.scene.image.Image;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;
import zero.GameApp;
import zero.ImageRegion;
import javafx.scene.paint.Color;

public class Main extends GameApp {
    Image coverArt;

    @Override
    public void settings() {
        size(800, 500);
        title("Grand thug Auto VI");
    }

    public void setup() {

        Label greeting = new Label("Hello, world!");
        Button playButton = new Button("Play");
        Column column = new Column(greeting, playButton);

        coverArt = loadImage("/Screenshot 2026-12-09 142955.png");

        controls(column);
    }
    @Override
    public void draw() {
        background(Color.WHITE);
        image(coverArt, 50, 50, width(), height());


        circle(100, 80, 40);
    }


    public static void main(String[] args) { launch(args); }
}
