/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shapes;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Samson
 */
public class SHAPES extends JFrame{
    public void paint(Graphics g){
         super.paint(g);
         g.drawString("HELLO JAVA", 100, 100);
         g.drawRect(80,150,100,60);
         g.setColor(Color.BLUE);
         g.fillRect(80,250,100,60);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       SHAPES f=new SHAPES();
       f.setSize(300,300);
       f.setVisible(true);
    }
    
}
