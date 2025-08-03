
/*package Notes.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ReadNotes extends JFrame implements ActionListener
{
    JTable table;
    Choice cname;
    JButton searc, print, update, back;
    public ReadNotes()
    {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel search = new JLabel("Search by name");
        search.setBounds(20,20,150,20);
        add(search);
        
        cname = new Choice();
        cname.setBounds(180, 20, 150, 20);
        add(cname);
        
        try
        {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("Select * from notes");
            while(rs.next())
            {
                cname.add(rs.getString("name"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
        table = new JTable();
        
        try
        {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("Select * from notes");
            table.setModel(DbUtils.resultSetToTableModel(rs));
       
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 100, 900, 600);
        add(sp);
        
        searc = new JButton("Search");
        searc.setBounds(20, 70, 80, 20);
        searc.addActionListener(this);
        add(searc);
        
        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);
        
        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.addActionListener(this);
        add(update);
        
        back = new JButton("Back");
        back.setBounds(320, 70, 80, 20);
        back.addActionListener(this);
        add(back);
        
        
       setSize(900,600);
       setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()== searc)
        {
            String query = "select * from notes where name ='"+cname.getSelectedItem()+"'";
            try
            {
                Connect c = new Connect();
                ResultSet rs = c.st.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        else if(ae.getSource()==print)
        {
            try
            {
               table.print(); 
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
        }
        else if(ae.getSource()==update)
        {
            setVisible(false);
            new UpdateNotes(cname.getSelectedItem());
        }
        else 
        {
            setVisible(false);
            new Project();  
        }
        
    }
    public static void main(String[] args)
    {
        ReadNotes ob = new ReadNotes();
    }
}*/


/*package Notes.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.sql.*;

public class ReadNotes extends JFrame implements ActionListener {
    JTable table;
    JButton back, search, update, download;
    JTextField searchField;

    public ReadNotes() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Read Notes");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);

        searchField = new JTextField();
        searchField.setBounds(50, 100, 200, 30);
        add(searchField);

        search = new JButton("Search");
        search.setBounds(260, 100, 150, 30);
        search.addActionListener(this);
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        add(search);

        table = new JTable();
        table.setBounds(20, 150, 850, 300);
        add(table);

        fetchNotes();

        update = new JButton("Update");
        update.setBounds(50, 470, 150, 40);
        update.addActionListener(this);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        add(update);

        download = new JButton("Download Notes");
        download.setBounds(250, 470, 150, 40);
        download.addActionListener(this);
        download.setBackground(Color.BLACK);
        download.setForeground(Color.WHITE);
        add(download);

        back = new JButton("Back");
        back.setBounds(450, 470, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);

        setSize(900, 600);
        setLocation(200, 30);
        setVisible(true);
    }

    private void fetchNotes() {
        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("SELECT * FROM notes");
            DefaultTableModel model = new DefaultTableModel(new String[]{"Name", "E-Mail", "Course", "Role", "Uploaded By", "Uploaded On", "Note Title", "Description", "File Path"}, 0);
            while (rs.next()) {
                String name = rs.getString("name");
                String mail = rs.getString("mail");
                String course = rs.getString("course");
                String role = rs.getString("role");
                String uploadedBy = rs.getString("uploadedby");
                String uploadedOn = rs.getString("uploadedon");
                String noteTitle = rs.getString("notetitle");
                String description = rs.getString("description");
                String filePath = rs.getString("file_path");
                model.addRow(new Object[]{name, mail, course, role, uploadedBy, uploadedOn, noteTitle, description, filePath});
            }
            table.setModel(model);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String keyword = searchField.getText();
            searchNotes(keyword);
        } else if (ae.getSource() == update) {
            fetchNotes();
            new UpdateNotes("");
        } else if (ae.getSource() == download) {
            downloadNotes();
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Project();
        }
    }

    private void searchNotes(String keyword) {
        try {
            Connect c = new Connect();
            String query = "SELECT * FROM notes WHERE name LIKE '%" + keyword + "%' OR mail LIKE '%" + keyword + "%' OR course LIKE '%" + keyword + "%' OR notetitle LIKE '%" + keyword + "%'";
            ResultSet rs = c.st.executeQuery(query);
            DefaultTableModel model = new DefaultTableModel(new String[]{"Name", "E-Mail", "Course", "Role", "Uploaded By", "Uploaded On", "Note Title", "Description", "File Path"}, 0);
            while (rs.next()) {
                String name = rs.getString("name");
                String mail = rs.getString("mail");
                String course = rs.getString("course");
                String role = rs.getString("role");
                String uploadedBy = rs.getString("uploadedby");
                String uploadedOn = rs.getString("uploadedon");
                String noteTitle = rs.getString("notetitle");
                String description = rs.getString("description");
                String filePath = rs.getString("file_path");
                model.addRow(new Object[]{name, mail, course, role, uploadedBy, uploadedOn, noteTitle, description, filePath});
            }
            table.setModel(model);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void downloadNotes() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            String filePath = (String) table.getValueAt(selectedRow, 8); // Get file path from the 8th column
            if (filePath != null) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int response = fileChooser.showSaveDialog(null);
                if (response == JFileChooser.APPROVE_OPTION) {
                    File directory = fileChooser.getSelectedFile();
                    File file = new File(filePath);
                    if (file.exists()) {
                        File dest = new File(directory, file.getName());
                        try {
                            copyFile(file, dest);
                            JOptionPane.showMessageDialog(null, "Note downloaded successfully");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "File does not exist");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "No file associated with this note");
            }
        } else {
            JOptionPane.showMessageDialog(null, "No note selected");
        }
    }

    private void copyFile(File source, File dest) throws IOException {
        try (InputStream is = new FileInputStream(source);
             OutputStream os = new FileOutputStream(dest)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        }
    }

    public static void main(String[] args) {
        new ReadNotes();
    }
}*/

/*package Notes.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ReadNotes extends JFrame implements ActionListener {
    JTable table;
    Choice cname;
    JButton searc, print, update, back;
    
    public ReadNotes() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel search = new JLabel("Search by name");
        search.setBounds(20, 20, 150, 20);
        add(search);
        
        cname = new Choice();
        cname.setBounds(180, 20, 150, 20);
        add(cname);
        
        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("SELECT * FROM notes");
            while (rs.next()) {
                cname.add(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        table = new JTable();
        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("SELECT * FROM notes");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 100, 900, 600);
        add(sp);
        
        searc = new JButton("Search");
        searc.setBounds(20, 70, 80, 20);
        searc.addActionListener(this);
        add(searc);
        
        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);
        
        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.addActionListener(this);
        add(update);
        
        back = new JButton("Back");
        back.setBounds(320, 70, 80, 20);
        back.addActionListener(this);
        add(back);
        
        setSize(900, 600);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == searc) {
            String query = "SELECT * FROM notes WHERE name ='" + cname.getSelectedItem() + "'";
            try {
                Connect c = new Connect();
                ResultSet rs = c.st.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
                
                if (rs.next()) {
                String name = rs.getString("name");
                String title = rs.getString("notetitle");
                String description = rs.getString("description");
                String filePath = rs.getString("file_path");
                new NoteCard(name, title, description, filePath);
            }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateNotes(cname.getSelectedItem());
        } else {
            setVisible(false);
            new Project();
        }
    }
    
    public static void main(String[] args) {
        new ReadNotes();
    }
}*/

package Notes.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ReadNotes extends JFrame implements ActionListener {
    JTable table;
    Choice cname;
    JButton searc, print, update, back;

    public ReadNotes() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel search = new JLabel("Search by name");
        search.setBounds(20, 20, 150, 20);
        add(search);

        cname = new Choice();
        cname.setBounds(180, 20, 150, 20);
        add(cname);

        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("SELECT * FROM notes");
            while (rs.next()) {
                cname.add(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();
        table.setBounds(0, 100, 900, 600);
        add(table);

        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("SELECT * FROM notes");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 100, 900, 600);
        add(sp);

        searc = new JButton("Search");
        searc.setBounds(20, 70, 80, 20);
        searc.addActionListener(this);
        add(searc);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(320, 70, 80, 20);
        back.addActionListener(this);
        add(back);

        setSize(900, 600);
        setVisible(true);

        
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {
                    int row = table.getSelectedRow();
                    String name = table.getValueAt(row, 0).toString();
                    String mail = table.getValueAt(row, 1).toString();
                    String course = table.getValueAt(row, 2).toString();
                    String role = table.getValueAt(row, 3).toString();
                    String uploadedby = table.getValueAt(row, 4).toString();
                    String uploadedon = table.getValueAt(row, 5).toString();
                    String notetitle = table.getValueAt(row, 6).toString();
                    String description = table.getValueAt(row, 7).toString();
                    String filePath = table.getValueAt(row, 8).toString();
                    
                       //System.out.println("File path: " + filePath);
                    
                    new NoteCard(name, notetitle, description,filePath);
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == searc) {
            String query = "SELECT * FROM notes WHERE name ='" + cname.getSelectedItem() + "'";
            try {
                Connect c = new Connect();
                ResultSet rs = c.st.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateNotes(cname.getSelectedItem());
        } else {
            setVisible(false);
            new Project();
        }
    }

    public static void main(String[] args) {
        new ReadNotes();
    }
}

