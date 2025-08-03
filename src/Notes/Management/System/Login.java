
package Notes.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener
{
    JButton b,b1;
    JTextField tf;
    JPasswordField tf1;
    public Login()
    {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel l = new JLabel("Username");
        l.setBounds(40, 20, 100, 20);
        add(l);
        
        tf = new JTextField();
        tf.setBounds(150,20,150,20);
        add(tf);
        
        JLabel l1 = new JLabel("Password");
        l1.setBounds(40, 70, 100, 20);
        add(l1);
        
        tf1 = new JPasswordField();
        tf1.setBounds(150,70,150,20);
        add(tf1);
        
        b = new JButton("Login");
        b.setBounds(40, 140, 120, 30);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);
        b.setFont(new Font("serif", Font.BOLD, 15));
        add(b);
        
        b1 = new JButton("Cancel");
        b1.setBounds(180, 140, 120, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        b1.setFont(new Font("serif", Font.BOLD, 15));
        add(b1);
        
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icons/icons/second.jpg"));
        Image i1 = i.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel i3 = new JLabel(i2);
        i3.setBounds(350,0,200,200);
        add(i3);
        
        
        setSize(600,300);
        setLocation(500,250);
        setVisible(true);
    }
    
    @Override
     public void actionPerformed(ActionEvent ae)
     {
         if(ae.getSource()== b)
         {
             String user = tf.getText();
             String pass = tf1.getText();
             
             String query  = "select * from login where username='"+user+"' and password='"+pass+ "'";
             
             try
             {
                 Connect c  = new Connect();
                 
                 ResultSet rs = c.st.executeQuery(query);
                 
                 if(rs.next())
                 {
                     setVisible(false);
                     new Project();
                 }
                 else
                 {
                     JOptionPane.showMessageDialog(null, "Invalid username or password");
                     setVisible(false);
                 }
                 c.st.close();
             }
             catch(Exception e)
             {
                 e.printStackTrace();
             }
             
         }
         else if(ae.getSource()== b1)
         {
             setVisible(false);
         }

     }
     
    public static void main(String[] args)
    {
        Login obj = new Login();
    }
}
