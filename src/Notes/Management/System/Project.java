
package Notes.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Project extends JFrame implements ActionListener
{
    JButton add , read, update, delete;
    
    public Project()
    {
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("geu.jpg"));
        Image i1 = i.getImage().getScaledInstance(1120, 630, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel i3 = new JLabel(i2);
        add(i3);
        
        JLabel heading = new JLabel("Notes Management System");
        heading.setBounds(650, 20, 400, 40);
        heading.setFont(new Font("Raleway", Font.BOLD, 25));
        i3.add(heading);
        
        add = new JButton("Create");
        add.setBounds(650, 80, 150, 40);
        add.addActionListener(this);
        i3.add(add);
        
        read = new JButton("Read");
        read.setBounds(820, 80, 150, 40);
        read.addActionListener(this);
        i3.add(read);
        
        update = new JButton("Update");
        update.setBounds(650, 140, 150, 40);
        update.addActionListener(this);
        i3.add(update);
        
        delete = new JButton("Delete");
        delete.setBounds(820, 140, 150, 40);
        delete.addActionListener(this);
        i3.add(delete);
        
        setSize(1120,630);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==add)
        {
            setVisible(false);
            new AddNotes();
        }
        else if(ae.getSource()== read)
        {
            setVisible(false);
            new ReadNotes();
            
        }
        else if(ae.getSource()==update)
        {
            setVisible(false);
            new ReadNotes();
        }
        else
        {
            setVisible(false);
            new DeleteNotes();
        }
    }
    public static void main(String[] args)
    {
        Project ob = new Project();
    }
}
