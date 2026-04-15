package newsfeed;

import filemanager.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Posting extends JFrame implements MouseListener, ActionListener {
    JPanel panel;
    Font myfont;
    Color mycolor;
    JTextField nfield;
    JPasswordField pfield;
    JButton signin, signup, creatpost, exitbtn;
    String n, p;

    public Posting(String pass) {

        super("Green Gram");
        this.setSize(1600, 800);

        ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
        this.setIconImage(image.getImage());

        FileUtils f = new FileUtils();

        panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);

        JLabel mesLabel = new JLabel("Name:" + f.getName(pass));
        JLabel mes2Label = new JLabel("Your Post:");

        mesLabel.setBounds(200, 50, 250, 50);
        mesLabel.setFont(new Font(null, Font.PLAIN, 25));
        panel.add(mesLabel);

        mes2Label.setBounds(440, 120, 250, 50);
        mes2Label.setFont(new Font(null, Font.PLAIN, 25));
        panel.add(mes2Label);
        try (BufferedReader reader = new BufferedReader(new FileReader("filemanager/post.txt"))) {
            String line;
            int i = 1;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2 && parts[0].equals(f.getName(pass))) {
                    if (i == 1) {
                        String temp = parts[1];
                        int l = temp.length();

                        JLabel mes3Label = new JLabel("1: " + parts[1]);
                        mes3Label.setBounds(440, 230, 850, 50);
                        mes3Label.setFont(new Font(null, Font.PLAIN, 25));
                        panel.add(mes3Label);

                    } else if (i == 2) {
                        JLabel mes4Label = new JLabel("2: " + parts[1]);
                        mes4Label.setBounds(440, 320, 850, 50);
                        mes4Label.setFont(new Font(null, Font.PLAIN, 25));
                        panel.add(mes4Label);

                    } else if (i == 3) {
                        JLabel mes5Label = new JLabel("3: " + parts[1]);
                        mes5Label.setBounds(440, 410, 850, 50);
                        mes5Label.setFont(new Font(null, Font.PLAIN, 25));
                        panel.add(mes5Label);

                    } else if (i == 4) {
                        JLabel mes6Label = new JLabel("4: " + parts[1]);
                        mes6Label.setBounds(440, 500, 850, 50);
                        mes6Label.setFont(new Font(null, Font.PLAIN, 25));
                        panel.add(mes6Label);

                    } else if (i == 5) {
                        JLabel mes7Label = new JLabel("5: " + parts[1]);
                        mes7Label.setBounds(440, 590, 850, 50);
                        mes7Label.setFont(new Font(null, Font.PLAIN, 25));
                        panel.add(mes7Label);
                    } else if (i == 6) {
                        JLabel mes8Label = new JLabel("6: " + parts[1]);
                        mes8Label.setBounds(440, 680, 850, 50);
                        mes8Label.setFont(new Font(null, Font.PLAIN, 25));
                        panel.add(mes8Label);
                    }
                    i++;

                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        exitbtn = new JButton("<<");
        exitbtn.setBounds(10, 10, 60, 60);
        exitbtn.setBackground(Color.WHITE);
        exitbtn.setForeground(Color.BLACK);
        exitbtn.addMouseListener(this);
        exitbtn.addActionListener(this);
        panel.add(exitbtn);
        exitbtn.setFocusable(false);
        exitbtn.setBorder(null);
        exitbtn.setBackground(new Color(230, 230, 250));
        exitbtn.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

        creatpost = new JButton("Creatpost ");
        creatpost.setBounds(1100, 700, 220, 50);
        creatpost.setBackground(Color.BLUE);
        creatpost.addMouseListener(this);
        creatpost.addActionListener(this);
        panel.add(creatpost);
        creatpost.setFocusable(false);
        creatpost.setBorder(null);
        creatpost.setBackground(new Color(230, 230, 250));
        creatpost.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 25));

        this.p = pass;
        this.n = f.getName(pass);

        this.add(panel);

    }

    public void mouseClicked(MouseEvent me) {
    }

    public void mousePressed(MouseEvent me) {
    }

    public void mouseReleased(MouseEvent me) {
    }

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == creatpost) {
            creatpost.setForeground(Color.green);
        } else if (me.getSource() == exitbtn) {
            exitbtn.setForeground(Color.RED);
        } else {

        }
    }

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == creatpost) {
            creatpost.setBackground(new Color(230, 230, 250));
            creatpost.setForeground(Color.BLACK);
        } else if (me.getSource() == exitbtn) {
            exitbtn.setBackground(new Color(230, 230, 250));
            exitbtn.setForeground(Color.BLACK);
        } else {

        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == creatpost) {
            Creatpost p1 = new Creatpost(n, p);
            p1.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == exitbtn) {
            NewsF nf = new NewsF(p);
            nf.setVisible(true);
            this.setVisible(false);
        }

    }
}
