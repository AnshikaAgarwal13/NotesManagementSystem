
package Notes.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateNotes extends JFrame implements ActionListener
{
    JButton ad, back ;
    JTextField  tfname, tfmail, tfcourse, tfupby, tftitle,tfdes, tfrl;
    String cname;
    
    public UpdateNotes(String cname)
    {
        this.cname = cname;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Notes");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF",Font.BOLD, 25));
        add(heading);
        
        JLabel l = new JLabel("Name");
        l.setBounds(50, 150, 150, 30);
        l.setFont(new Font("serif",Font.PLAIN, 15));
        add(l);
        
        JLabel tfname = new JLabel();
        tfname.setBounds(200,150,150,30);
        add(tfname);
        
        JLabel lmail = new JLabel("E-Mail");
        lmail.setBounds(450, 150, 150, 30);
        lmail.setFont(new Font("serif",Font.PLAIN, 15));
        add(lmail);
        
        tfmail = new JTextField();
        tfmail.setBounds(600,150,150,30);
        add(tfmail);
        
        JLabel lcourse = new JLabel("Course");
        lcourse.setBounds(50, 200, 150, 30);
        lcourse.setFont(new Font("serif",Font.PLAIN, 15));
        add(lcourse);
        
        tfcourse = new JTextField();
        tfcourse.setBounds(200,200,150,30);
        add(tfcourse);
        
        JLabel lrole = new JLabel("Role");
        lrole.setBounds(450, 200, 150, 30);
        lrole.setFont(new Font("serif",Font.PLAIN, 15));
        add(lrole);
        
        
        tfrl = new JTextField();
        tfrl.setBounds(600,200,150,30);
        add(tfrl);
        
        JLabel lupby = new JLabel("Uploaded by");
        lupby.setBounds(50, 250, 150, 30);
        lupby.setFont(new Font("serif",Font.PLAIN, 15));
        add(lupby);
        
        JLabel tfupby = new JLabel();
        tfupby.setBounds(200,250,150,30);
        add(tfupby);
        
        JLabel lupon = new JLabel("Uploaded on");
        lupon.setBounds(450, 250, 150, 30);
        lupon.setFont(new Font("serif",Font.PLAIN, 15));
        add(lupon);
        
        JLabel upl = new JLabel();
        upl.setBounds(600,250,150,30);
        add(upl);
        
        JLabel ltitle = new JLabel("Note Title");
        ltitle.setBounds(50, 300, 150, 30);
        ltitle.setFont(new Font("serif",Font.PLAIN, 15));
        add(ltitle);
        
        tftitle = new JTextField();
        tftitle.setBounds(200,300,150,30);
        add(tftitle);
        
        JLabel ldes = new JLabel("Description");
        ldes.setBounds(50, 350, 150, 30);
        ldes.setFont(new Font("serif",Font.PLAIN, 15));
        add(ldes);
        
        tfdes = new JTextField();
        tfdes.setBounds(200,350,150,30);
        add(tfdes);
        
        try
        {
            Connect c = new Connect();
            String query = "select * from notes where name = '"+cname+"'";
            ResultSet rs = c.st.executeQuery(query);
            
            while(rs.next())
            {
                tfname.setText(rs.getString("name"));
                tfmail.setText(rs.getString("mail"));
                tfcourse.setText(rs.getString("course"));
                tfrl.setText(rs.getString("role"));
                tfupby.setText(rs.getString("uploadedby"));
                upl.setText(rs.getString("uploadedon"));
                tftitle.setText(rs.getString("notetitle"));
                tfdes.setText(rs.getString("description"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
               
        
        ad = new JButton("Update");
        ad.setBounds(250, 450, 150, 40);
        ad.addActionListener(this);
        ad.setBackground(Color.BLACK);
        ad.setForeground(Color.WHITE);
        add(ad);
        
        back = new JButton("Back");
        back.setBounds(450, 450, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);
        
        setSize(900,600);
        setLocation(200,30);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==ad)
        {
            
            String mail = tfmail.getText();
            String course = tfcourse.getText();
            String role = tfrl.getText();
            //String upby = tfupby.getText();
            //String upo = ((JTextField) upon.getDateEditor().getUiComponent()).getText();
            String title = tftitle.getText();
            String desc = tfdes.getText();
            
            try
            {
                Connect c = new Connect();
                String query = "Update notes set mail= '"+mail+"',course = '"+course+"', role = '"+role+"',  notetitle = '"+title+"', description= '"+desc+"' where name = '"+cname+"' ";
                c.st.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Notes updated successfully");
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
        UpdateNotes ob = new UpdateNotes("");
    }
}

