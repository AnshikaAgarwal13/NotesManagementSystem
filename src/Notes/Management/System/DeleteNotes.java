
package Notes.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class DeleteNotes extends JFrame implements ActionListener
{
    Choice cname;
    JButton back, delete;
    
    public DeleteNotes()
    {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 50, 100, 30);
        add(lblname);
        
        cname = new Choice();
        cname.setBounds(200, 50, 150, 30);
        add(cname);
        
        try
        {
            Connect c = new Connect();
            String query = "select * from notes";
            ResultSet rs = c.st.executeQuery(query);
            while(rs.next())
            {
                cname.add(rs.getString("name"));
            }  
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
        JLabel lbmail = new JLabel("Mail");
        lbmail.setBounds(50, 100, 100, 30);
        add(lbmail);
        
        JLabel lblmail = new JLabel();
        lblmail.setBounds(200, 100, 100, 30);
        add(lblmail);
        
        JLabel lbcourse = new JLabel("Course");
        lbcourse.setBounds(50, 150, 100, 30);
        add(lbcourse);
        
        JLabel lblcourse = new JLabel();
        lblcourse.setBounds(200, 150, 100, 30);
        add(lblcourse);
        
        JLabel lbupby = new JLabel("Course");
        lbupby.setBounds(50, 200, 100, 30);
        add(lbupby);
        
        JLabel lblupby = new JLabel();
        lblupby.setBounds(200, 200, 100, 30);
        add(lblupby);
        
        try
        {
            Connect c = new Connect();
            String query = "select * from notes where name = '"+cname.getSelectedItem()+"'";
            ResultSet rs = c.st.executeQuery(query);
            while(rs.next())
            {
                lblmail.setText(rs.getString("mail"));
                lblcourse.setText(rs.getString("course"));
                lblupby.setText(rs.getString("uploadedby"));
            }  
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
        cname.addItemListener(new ItemListener()
        {
            @Override
            public void itemStateChanged(ItemEvent ie)
            {
                try
        {
            Connect c = new Connect();
            String query = "select * from notes where name = '"+cname.getSelectedItem()+"'";
            ResultSet rs = c.st.executeQuery(query);
            while(rs.next())
            {
                lblmail.setText(rs.getString("mail"));
                lblcourse.setText(rs.getString("course"));
                lblupby.setText(rs.getString("uploadedby"));
            }  
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
            }
        }
        );
             
        delete = new JButton("Delete");
        delete.setBounds(80, 300, 100, 30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);
        
        back = new JButton("Back");
        back.setBounds(220, 300, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("delete.png"));
        Image i1 = i.getImage().getScaledInstance(600, 400, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel i3 = new JLabel(i2);
        i3.setBounds(350, 0,600, 400);
        add(i3);
        
        setSize(1000, 400);
        setLocation(200, 150);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()== delete)
        {
            try
            {
                Connect c = new Connect();
                String query = "delete from notes where name = '"+cname.getSelectedItem()+"'";
                c.st.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Notes Deleted Successfully");
                setVisible(false);
                new Project();
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }              
             
        }
        else
        {
            setVisible(false);
            new Project();
        }
    }
    public static void main(String[] args)
    {
        DeleteNotes ob = new DeleteNotes();
    }
}
