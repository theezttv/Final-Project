import zero.ui.Label;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import zero.App;
import zero.ui.Button;
import zero.ui.Column;
import zero.GameApp;
import zero.ImageRegion;
import javafx.scene.paint.Color;
import zero.Music;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

public class Main extends GameApp {
    Image coverArt;
    Music introMusic;

    @Override
    public void settings() {
        size(1280, 720);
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

        HBox bottom = new HBox(column.fxNode());
        bottom.setAlignment(Pos.CENTER);
        layout().setBottom(bottom);

        // controls(column);
    }
    @Override
    public void draw() {
        background(Color.BLACK);
        image(coverArt, 0, 0, width(), height());
    }


    public static void main(String[] args) { launch(args); }
}
