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
import zero.Key

public class player {
    public int health;
    double x;
    double y;
    double speed = 200

    public player(int health, double startX, double startY){
        x = startX
        y = startY
        this.health = health;
    }

    public void move(double seconds){
        if(game.keyDown(Key.D)) y+= speed;
        if(game.keyDown(Key.A)) y-= speed;
        if(game.keyDown(Key.W)) x+= speed;
        if(game.keyDown(Key.S)) x-= speed;
    }

    @Override public void update(double seconds) {
        // Update your objects here.
    }

    @Override public void draw() {
        // Draw your game here.
    }

    public static void main(String[] args) { launch(args); }
}



}
