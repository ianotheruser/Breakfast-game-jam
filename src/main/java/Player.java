import zero.GameApp;
import zero.Color;

public class Player {
    private double x;
    private double y;
    private final double size = 24;
    private final double speed = 180;
    private double health;

    public Player(double startX, double startY, double starthealth){
        x = startX;
        y = startY;
        health = starthealth;
    }

    public void update(int horizontal, int vertical, double seconds, double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        y += vertical * speed * seconds;
        x = Math.max(0, Math.min(x, canvasWidth - size));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }

    public void draw(GameApp app) {
        app.fill(Color.rgb(100, 149, 237));
        app.rect(x, y, size, size);
    }

    public boolean touches(double otherX, double otherY, double otherSize) {
        return x + size >= otherX && x <= otherX + otherSize && y + size >= otherY && y <= otherY + otherSize;
    }
}
