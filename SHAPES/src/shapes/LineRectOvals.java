/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shapes;
import java.awt.*;
import javax.swing.*;




/**
 *
 * @author Samson
 */
public class LineRectOvals extends JFrame {
    public LineRectOvals() 
    {
       super("Drawing lines, rectangles and ovals");
       setSize(400,165);
       setVisible(true);
    
    }
    
    public void paint(Graphics g)
    {
      super.paint(g);
      g.setColor(Color.red);
      g.drawLine(5, 30, 350, 30);
      
      g.setColor(Color.BLUE);
      g.drawRect(5, 40, 90, 55);
      g.fillRect(100, 40, 90, 55);
      
      g.setColor(Color.CYAN);
      g.fillRoundRect(195, 40, 90,55,50,50);
      g.drawRoundRect(290,40,90,55,20,20);
      
      g.setColor(Color.YELLOW);
      g.draw3DRect(5, 100, 90, 55 ,true);
      g.fill3DRect(100, 100, 90, 55, false);
      
      g.setColor(Color.MAGENTA);
      g.drawOval(195,100,90,55);
      g.fillOval(290, 100, 90, 50);
    
}


public static void main(String args[]){
LineRectOvals application=new LineRectOvals(); 
application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
}

