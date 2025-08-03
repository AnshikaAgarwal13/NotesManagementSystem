
/*package Notes.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NoteCard extends JFrame {
    public NoteCard(String name, String title, String description, String filePath) {
        setLayout(new BorderLayout());
        setSize(400, 300);
        
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        
        JLabel nameLabel = new JLabel("Name: " + name);
        JLabel titleLabel = new JLabel("Title: " + title);
        JLabel descriptionLabel = new JLabel("Description: " + description);
        JLabel fileLabel = new JLabel("File: " + filePath);
        
        cardPanel.add(nameLabel);
        cardPanel.add(titleLabel);
        cardPanel.add(descriptionLabel);
        cardPanel.add(fileLabel);
        
        add(cardPanel, BorderLayout.CENTER);
        
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        add(closeBtn, BorderLayout.SOUTH);
        
        setVisible(true);
    }

    public static void main(String[] args) {
        new NoteCard("Simran", "Sample", "This is a sample note description.", "/path/to/file.txt");
    }
}*/

package Notes.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

public class NoteCard extends JFrame {
    public NoteCard(String name, String title, String description, String filePath) {
        setLayout(new BorderLayout());
        setSize(400, 300);

        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Name: " + name);
        JLabel titleLabel = new JLabel("Title: " + title);
        JLabel descriptionLabel = new JLabel("Description: " + description);
        JLabel fileLabel = new JLabel("File: " + filePath);

        cardPanel.add(nameLabel);
        cardPanel.add(titleLabel);
        cardPanel.add(descriptionLabel);
        cardPanel.add(fileLabel);

        add(cardPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton openFileBtn = new JButton("Open File");
        openFileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openFile(filePath);
            }
        });
        buttonPanel.add(openFileBtn);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        buttonPanel.add(closeBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void openFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No file selected or file path is invalid.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        File file = new File(filePath);
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "File not found: " + filePath, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Desktop desktop = Desktop.getDesktop();
            if (file.exists()) {
                desktop.open(file);
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to open file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new NoteCard("", "", "", "");
    }
}

