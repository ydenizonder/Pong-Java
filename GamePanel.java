import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel{
    Player p1;
    Player p2;
    Ball ball;

    InputManager input;

    int screenX;
    int screenY;

    int p1Score;
    int p2Score;

    public void Run(){
        Timer timer = new Timer(16, e -> {
            gameUpdate();
            repaint();
        });
        timer.start();
    }

    public void gameStart(){
        
        this.screenX = getWidth();
        this.screenY = getHeight();

        setFocusable(true);

        input = new InputManager();

        addKeyListener(input);
        addMouseListener(input);
        addMouseMotionListener(input);

        p1 = new Player(20, KeyEvent.VK_W, KeyEvent.VK_S, screenX, screenY);
        p2 = new Player(screenX - 40, KeyEvent.VK_UP, KeyEvent.VK_DOWN, screenX, screenY);
        ball = new Ball(screenX, screenY, this);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        p1.render(g);
        p2.render(g);
        ball.render(g);

        g.drawString(p1Score + " - " + p2Score, screenX/2 - 5, 20);
    }

    private void gameUpdate(){
        
        ball.update(16, input);
        p1.update(16, input);
        p2.update(16, input);

        if(isColliding(p1,ball)) {
            int newVelY = ((p1.getY() + p1.getHeight()/2) - (ball.getY() + ball.getHeight()/2)) / -10;
            ball.changeDirX(newVelY);
        } else if (isColliding(p2,ball)){
            int newVelY = ((p2.getY() + p2.getHeight()/2) - (ball.getY() + ball.getHeight()/2)) / -10;
            ball.changeDirX(newVelY);
        }
    }

    private boolean isColliding(Player p, Ball b){
        return b.getX() < p.getX() + p.getWidth() && b.getX() + b.getWidth() > p.getX() && b.getY() < p.getY() + p.getHeight() && b.getY() + b.getHeight() > p.getY();
    }

    public void scored(int player){
        if(player == 1){
            p1Score += 1;
        } else {
            p2Score += 1;
        }
        resetGame();
    }

    public void resetGame(){
        ball.reset();
    }
}