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

public class startScreen {

    sigma();

    public void sigma() {

        Label greeting = new Label("Jump into the action");
        Button playButton = new Button("Play");
        Button quitButton = new Button("Quit");
        Column column = new Column(greeting, playButton);
        introMusic = loadMusic("/gta_iv_theme.mp3");
        introMusic.loop();
        introMusic.play();

        coverArt = loadImage("/Screenshot 2026-12-10 134848.png");
        playButton.onClick(() -> introMusic.pause());
        quitButton.onClick(() -> System.exit(1));

        HBox bottom = new HBox(column.fxNode());
        bottom.setAlignment(Pos.CENTER);
        layout().setBottom(bottom);
    }

    @Override
    public void draw() {
        background(Color.BLACK);
        image(coverArt, 0, 0, width(), height());
    }


    public static void main(String[] args) { launch(args); }
}


}
