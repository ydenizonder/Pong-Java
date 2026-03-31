import java.awt.event.*;
import java.util.HashSet;
import java.util.Set;

public class InputManager implements KeyListener, MouseListener, MouseMotionListener {
    
    private Set<Integer> keysDown = new HashSet<>();
    
    private Set<Integer> MouseButtonsDown = new HashSet<>();
    private int mouseX;
    private int mouseY;

    // --------------------- Keyboard ---------------------
    @Override
    public void keyPressed(KeyEvent e){
        keysDown.add(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e){
        keysDown.remove(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e){

    }

    public boolean isKeyDown(int keyCode){
        return keysDown.contains(keyCode);
    }

    // --------------------- Mouse -----------------------
    @Override 
    public void mousePressed(MouseEvent e){
        MouseButtonsDown.add(e.getButton());
    }

    @Override 
    public void mouseReleased(MouseEvent e){
        MouseButtonsDown.remove(e.getButton());
    }

    @Override
    public void mouseMoved(MouseEvent e){
        mouseX = e.getX();
        mouseY = e.getY();
    }

    @Override
    public void mouseDragged(MouseEvent e){
        mouseMoved(e);
    }

    public boolean isMouseDown(int button){
        return MouseButtonsDown.contains(button);
    }

    public int getMouseX(){
        return mouseX;
    }
    
    public int getMouseY(){
        return mouseY;
    }

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}