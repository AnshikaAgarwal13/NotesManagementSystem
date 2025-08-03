
package Notes.management.system;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class Notes extends JFrame implements Runnable
{
    ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("graphic.jpg"));
    Image i1 = i.getImage().getScaledInstance(1000,700,Image.SCALE_DEFAULT);
    ImageIcon i2 = new ImageIcon(i1);
    JLabel image = new JLabel(i2);
    Thread t = new Thread(this);
    
    public Notes()
    {
        
        add(image);
        
        t.start();
        
        setVisible(true);
        
        
        int x = 1;
        for(int i=2; i<=600; i+=4,x++)
        {
            setLocation(600-((i+x)/2),350-(i/2));
            setSize(i+3*x,i+x/2);
            
            try
            {
                Thread.sleep(10);
            }
            catch(InterruptedException e){}
        }   
    }
    
    @Override
    public void run()
    {
        try
        {
            Thread.sleep(7000);
            setVisible(false);
            
            new Login();
        }
        catch(InterruptedException e)
        {
        }
    }
    public static void main(String[] args)
    {
        Notes n = new Notes();
    }
}
