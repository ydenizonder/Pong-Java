import java.awt.Graphics;
import java.awt.event.KeyEvent;

public class Player{
    int X = 80;
    int Y = 80;
    int width = 10;
    int height = 100;
    int keyUp;
    int keyDown;
    int screenX;
    int screenY;


    public Player(int X, int keyUp, int keyDown, int screenX, int screenY){
        this.X = X;
        this.keyUp = keyUp;
        this.keyDown = keyDown;
        this.screenX = screenX;
        this.screenY = screenY;
    }

    public void start(){

    }

    public void update(int dt, InputManager input){
        if(input.isKeyDown(keyUp) && Y >= 0){
            Y -= 1 * dt;
        } 
        if(input.isKeyDown(keyDown) && Y <= screenY - height){
            Y += 1 * dt;
        }
    }

    public void render(Graphics g){
        g.fillRect(X, Y, width, height);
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
}