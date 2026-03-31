import java.awt.Graphics;
import java.awt.Color;

public class Ball{
    int screenX;
    int screenY;
    int X;
    int Y;
    int width = 20;
    int height = 20;

    int velX = 1;
    int velY = 1;

    GamePanel game;
    
    public Ball(int X, int Y, GamePanel game){
        screenX = X;
        screenY = Y;
        this.game = game;
        this.X = screenX / 2;
        this.Y = screenY / 2;
    }

    public void start(){
        X = screenX / 2;
        Y = screenY / 2;
    }

    public void update(int dt, InputManager input){

        X += velX;
        Y += velY;

        if(X < 0){
            game.scored(2);
        } else if(X > screenX - width){
            game.scored(1);
            velX *= -1;
        }

        if(Y < 0){
            velY *= -1;
        } else if(Y > screenY - height){
            velY *= -1;
        }

    }

    public void render(Graphics g){
        g.setColor(Color.RED);
        g.fillRect(X, Y, width, height);
    }

    public void changeDirX(int newVelY){
        velX *= -1;
        velX += velX / Math.abs(velX);
        velY = newVelY;
    }

    public int getX(){
        return X;
    }

    public int getY(){
        return Y;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public void reset() {
        X = screenX / 2;
        Y = screenY / 2;
        velX = 1;
        velY = 1;
    }
}