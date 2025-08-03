
/*package Notes.management.system;

import javax.swing.*;
import java.awt.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class AddNotes extends JFrame implements ActionListener
{
    JButton ad, back ;
    JDateChooser upon;
    JComboBox tfrole;
    JTextField tfname, tfmail, tfcourse, tfupby, tftitle,tfdes;
    public AddNotes()
    {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Create Notes");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF",Font.BOLD, 25));
        add(heading);
        
        JLabel l = new JLabel("Name");
        l.setBounds(50, 150, 150, 30);
        l.setFont(new Font("serif",Font.PLAIN, 15));
        add(l);
        
        tfname = new JTextField();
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
        
        String r[] = {"Student", "Faculty"};
        tfrole = new JComboBox(r);
        tfrole.setBackground(Color.WHITE);
        tfrole.setBounds(600,200,150,30);
        add(tfrole);
        
        JLabel lupby = new JLabel("Uploaded by");
        lupby.setBounds(50, 250, 150, 30);
        lupby.setFont(new Font("serif",Font.PLAIN, 15));
        add(lupby);
        
        tfupby = new JTextField();
        tfupby.setBounds(200,250,150,30);
        add(tfupby);
        
        JLabel lupon = new JLabel("Uploaded on");
        lupon.setBounds(450, 250, 150, 30);
        lupon.setFont(new Font("serif",Font.PLAIN, 15));
        add(lupon);
        
        upon = new JDateChooser();
        upon.setBounds(600,250,150,30);
        add(upon);
        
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
        
        ad = new JButton("Add");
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
            String name = tfname.getText();
            String mail = tfmail.getText();
            String course = tfcourse.getText();
            String role = (String)tfrole.getSelectedItem();
            String upby = tfupby.getText();
            String upo = ((JTextField) upon.getDateEditor().getUiComponent()).getText();
            String title = tftitle.getText();
            String desc = tfdes.getText();
            
            try
            {
                Connect c = new Connect();
                String query = "Insert into notes values('"+name+"', '"+mail+"', '"+course+"', '"+role+"', '"+upby+"', '"+upo+"', '"+title+"', '"+desc+"')";
                c.st.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Notes added successfully");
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
        AddNotes ob = new AddNotes();
    }
}*/


package Notes.management.system;

import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.sql.SQLException;

public class AddNotes extends JFrame implements ActionListener {
    JButton ad, back, upload;
    JDateChooser upon;
    JComboBox<String> tfrole;
    JTextField tfname, tfmail, tfcourse, tfupby, tftitle, tfdes;
    JLabel selectedFileLabel;
    File selectedFile;

    public AddNotes() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Create Notes");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);

        JLabel l = new JLabel("Name");
        l.setBounds(50, 150, 150, 30);
        l.setFont(new Font("serif", Font.PLAIN, 15));
        add(l);

        tfname = new JTextField();
        tfname.setBounds(200, 150, 150, 30);
        add(tfname);

        JLabel lmail = new JLabel("E-Mail");
        lmail.setBounds(450, 150, 150, 30);
        lmail.setFont(new Font("serif", Font.PLAIN, 15));
        add(lmail);

        tfmail = new JTextField();
        tfmail.setBounds(600, 150, 150, 30);
        add(tfmail);

        JLabel lcourse = new JLabel("Course");
        lcourse.setBounds(50, 200, 150, 30);
        lcourse.setFont(new Font("serif", Font.PLAIN, 15));
        add(lcourse);

        tfcourse = new JTextField();
        tfcourse.setBounds(200, 200, 150, 30);
        add(tfcourse);

        JLabel lrole = new JLabel("Role");
        lrole.setBounds(450, 200, 150, 30);
        lrole.setFont(new Font("serif", Font.PLAIN, 15));
        add(lrole);

        String[] r = {"Student", "Faculty"};
        tfrole = new JComboBox<>(r);
        tfrole.setBackground(Color.WHITE);
        tfrole.setBounds(600, 200, 150, 30);
        add(tfrole);

        JLabel lupby = new JLabel("Uploaded by");
        lupby.setBounds(50, 250, 150, 30);
        lupby.setFont(new Font("serif", Font.PLAIN, 15));
        add(lupby);

        tfupby = new JTextField();
        tfupby.setBounds(200, 250, 150, 30);
        add(tfupby);

        JLabel lupon = new JLabel("Uploaded on");
        lupon.setBounds(450, 250, 150, 30);
        lupon.setFont(new Font("serif", Font.PLAIN, 15));
        add(lupon);

        upon = new JDateChooser();
        upon.setBounds(600, 250, 150, 30);
        add(upon);

        JLabel ltitle = new JLabel("Note Title");
        ltitle.setBounds(50, 300, 150, 30);
        ltitle.setFont(new Font("serif", Font.PLAIN, 15));
        add(ltitle);

        tftitle = new JTextField();
        tftitle.setBounds(200, 300, 150, 30);
        add(tftitle);

        JLabel ldes = new JLabel("Description");
        ldes.setBounds(50, 350, 150, 30);
        ldes.setFont(new Font("serif", Font.PLAIN, 15));
        add(ldes);

        tfdes = new JTextField();
        tfdes.setBounds(200, 350, 150, 30);
        add(tfdes);

        ad = new JButton("Add");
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

        upload = new JButton("Upload File");
        upload.setBounds(50, 450, 150, 40);
        upload.addActionListener(this);
        upload.setBackground(Color.BLACK);
        upload.setForeground(Color.WHITE);
        add(upload);

        selectedFileLabel = new JLabel("No file selected");
        selectedFileLabel.setBounds(52, 500, 400, 30);
        add(selectedFileLabel);

        setSize(900, 600);
        setLocation(200, 30);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == ad) {
            String name = tfname.getText();
            String mail = tfmail.getText();
            String course = tfcourse.getText();
            String role = (String) tfrole.getSelectedItem();
            String upby = tfupby.getText();
            String upo = ((JTextField) upon.getDateEditor().getUiComponent()).getText();
            String title = tftitle.getText();
            String desc = tfdes.getText();
            String filePath = selectedFile != null ? selectedFile.getAbsolutePath() : null;

            
            try {
                Connect c = new Connect();
                
                String query = "INSERT INTO notes (name, mail, course, role, uploadedby, uploadedon, notetitle, description, file_path) " +
                               "VALUES ('" + name + "', '" + mail + "', '" + course + "', '" + role + "', '" + upby + "', '" + upo + "', '" + title + "', '" + desc + "', '" + filePath + "')";
                c.st.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Notes added successfully");
                setVisible(false);
                new Project();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Project();
        } else if (ae.getSource() == upload) {
            JFileChooser fileChooser = new JFileChooser();
            int response = fileChooser.showOpenDialog(null);
            if (response == JFileChooser.APPROVE_OPTION) {
                selectedFile = fileChooser.getSelectedFile();
                selectedFileLabel.setText("Selected file: " + selectedFile.getName());
            }
        }
    }

    public static void main(String[] args) {
        new AddNotes();
    }
}

