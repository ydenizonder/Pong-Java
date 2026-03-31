import javax.swing.*;
import java.awt.*;

public class GameFrame{
    int screenX = 500;
    int screenY = 500;

    public static void main(String[] args){
        JFrame frame = new JFrame("My Engine");

        GamePanel panel = new GamePanel();
        panel.setPreferredSize(new Dimension(500,500));
        frame.add(panel);
        frame.pack();
        panel.gameStart(); //paint calls as soon as window is visible

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        panel.Run();
    }
}


/*

main -> runs program
jframe -> set window, run panel
panel -> runs game logic, drawing, objects, etc. (loop through objects update render etc.)
InputManager -> get input
Player.java
Ball.java

objelerin içinde render, start, update fonku olmalı.

x, y, hızlar vs. float ama int ile çiziyosun en son.
position vektör tut




*/