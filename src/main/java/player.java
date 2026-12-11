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


    private PlayerInput input;
    public int health;
    double x;
    double y;
    double speed = 200

    public player(GameApp game, double startX, double startY){
        x = startX;
        y = startY;
        input = new PlayerInput(game)
        this.health = health;
    }

    public void move(double seconds){
        x+=input.horizontal() * speed * seconds;
        y+=input.horizontal() * speed * seconds;
    }

    @Override public void update(double seconds) {
        
    }

    @Override public void draw() {
        // Draw your game here.
    }

    public static void main(String[] args) { launch(args); }
}



}
