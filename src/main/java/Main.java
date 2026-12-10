import zero.ui.Label;
import javafx.scene.image.Image;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;
import zero.GameApp;
import zero.ImageRegion;
import javafx.scene.paint.Color;
import zero.Music;

public class Main extends GameApp {
    Image coverArt;
    Music introMusic;

    @Override
    public void settings() {
        size(800, 500);
        title("Grand thug Auto VI");
    }

    public void setup() {

        Label greeting = new Label("Play Now");
        Button playButton = new Button("Play");
        Column column = new Column(greeting, playButton);
        introMusic = loadMusic("/gta_iv_theme.mp3");
        introMusic.loop();
        introMusic.play();

        coverArt = loadImage("/Screenshot 2026-12-10 134848.png");
        playButton.onClick(() -> introMusic.pause());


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
