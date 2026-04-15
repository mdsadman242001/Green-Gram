package auth;

import newsfeed.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Page1 extends JFrame implements MouseListener, ActionListener {
    JPanel panel;
    Font myfont;
    Color mycolor;
    JTextField nfield;
    JPasswordField pfield;
    JButton signin, signup, exitbtn, forgot ,EI;
    JLabel mesLabel = new JLabel("Name");
    JLabel mes2Label = new JLabel("Password");
    JLabel mes3Label = new JLabel("GREEN GRAM");
    JLabel mes4Label = new JLabel("Don't you have an account?");
    JLabel background;

    public Page1() {
        super("Green Gram");
        this.setSize(1600, 800);

        myfont = new Font("Cambria", Font.PLAIN, 28);
        mycolor = new Color(230, 230, 250); 

        ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
        this.setIconImage(image.getImage());

        try {
            ImageIcon backgroundImage = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro5.png");
            Image scaledImage = backgroundImage.getImage().getScaledInstance(1600, 800, Image.SCALE_SMOOTH);
            ImageIcon scaledBackground = new ImageIcon(scaledImage);

            background = new JLabel(scaledBackground);
            background.setLayout(new BorderLayout());
            this.setContentPane(background);
        } catch (Exception e) {
            e.printStackTrace();
        }

        panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);
        background.add(panel);

        mesLabel.setBounds(800, 165, 250, 50);
        mesLabel.setFont(new Font(null, Font.PLAIN, 15));
        panel.add(mesLabel);

        mes2Label.setBounds(800, 265, 250, 50);
        mes2Label.setFont(new Font(null, Font.PLAIN, 15));
        panel.add(mes2Label);

        mes3Label.setBounds(600, 10, 450, 50);
        mes3Label.setFont(new Font(null, Font.BOLD, 40));
        panel.add(mes3Label);

        mes4Label.setBounds(800, 580, 450, 50);
        mes4Label.setFont(new Font(null, Font.PLAIN, 25));
        panel.add(mes4Label);

        nfield = new JTextField();
        nfield.setBounds(800, 200, 250, 50);
        panel.add(nfield);

        pfield = new JPasswordField();
        pfield.setBounds(800, 300, 250, 50);
        panel.add(pfield);

        signin = new JButton("SIGN IN");
        signin.setBounds(880, 400, 100, 50);
        signin.setBackground(Color.green);
        signin.addMouseListener(this);
        signin.addActionListener(this);
        panel.add(signin);
        signin.setFocusable(false);
        signin.setBorder(null);
        signin.setBackground(new Color(230, 230, 250));
        signin.setFont(new Font("Arial", Font.BOLD, 20));

        signup = new JButton("SIGN UP");
        signup.setBounds(1100, 582, 100, 50);
        signup.addMouseListener(this);
        signup.addActionListener(this);
        panel.add(signup);
        signup.setFocusable(false);
        signup.setBorder(null);
        signup.setBackground(new Color(230, 230, 250));
        signup.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

        forgot = new JButton("Forgot Password!");
        forgot.setBounds(780, 490, 150, 50);
        forgot.addMouseListener(this);
        forgot.addActionListener(this);
        panel.add(forgot);
        forgot.setFocusable(false);
        forgot.setBorder(null);
        forgot.setBackground(new Color(230, 230, 250));
        forgot.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 15));

        exitbtn = new JButton("X");
        exitbtn.setBounds(1450, 10, 60, 60);
        exitbtn.setBackground(Color.WHITE);
        exitbtn.setForeground(Color.BLACK);
        exitbtn.addMouseListener(this);
        exitbtn.addActionListener(this);
        panel.add(exitbtn);
        exitbtn.setFocusable(false);
        exitbtn.setBorder(null);
        exitbtn.setBackground(new Color(230, 230, 250));
        exitbtn.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

        EI = new JButton(":)");
        EI.setBounds(333, 261, 25, 15);
        EI.setBackground(Color.BLACK);
        EI.setForeground(Color.BLACK);
        EI.addMouseListener(this);
        EI.addActionListener(this);
        panel.add(EI);
        EI.setFocusable(false);
        EI.setBorder(null);
        EI.setBackground(new Color(0, 0, 0));
        EI.setFont(new Font("Arial", Font.BOLD, 10));

        this.add(panel);
    }

    public void mouseClicked(MouseEvent me) {
    }

    public void mousePressed(MouseEvent me) {
    }

    public void mouseReleased(MouseEvent me) {
    }

    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == signin) {
            signin.setBackground(Color.GREEN);
            signin.setForeground(Color.white);
        } else if (me.getSource() == forgot) {
            forgot.setForeground(Color.RED);
        } else if (me.getSource() == signup) {
            signup.setForeground(Color.blue);
        } else if (me.getSource() == exitbtn) {
            exitbtn.setForeground(Color.red);
        } else {

        }
    }

    public void mouseExited(MouseEvent me) {
        if (me.getSource() == signin) {
            signin.setBackground(new Color(230, 230, 250));
            signin.setForeground(Color.BLACK);
        } else if (me.getSource() == forgot) {
            forgot.setBackground(new Color(230, 230, 250));
            forgot.setForeground(Color.BLACK);
        } else if (me.getSource() == signup) {
            signup.setBackground(new Color(230, 230, 250));
            signup.setForeground(Color.BLACK);
        } else if (me.getSource() == exitbtn) {
            exitbtn.setBackground(new Color(230, 230, 250));
            exitbtn.setForeground(Color.BLACK);
        } else {

        }
    }

    public void actionPerformed(ActionEvent ae) {
        String name, pass;
        name = nfield.getText();
        pass = pfield.getText();

        sign_in s = new sign_in(name, pass);
        boolean flag = s.authenticateId();

        if (ae.getSource() == signup) {
            CaptchaFrame c = new CaptchaFrame();
            SwingUtilities.invokeLater(() -> new CaptchaFrame().setVisible(true));

            this.setVisible(false);
        } else if (ae.getSource() == signin && flag == false) {
            JOptionPane.showMessageDialog(null, "Enter your name and password correctly");
        }

        else if (ae.getSource() == signin && flag) {
            NewsF nf = new NewsF(pass);
            nf.setVisible(true);
            this.setVisible(false);
        }

        else if (ae.getSource() == forgot) {
            Page5 p5 = new Page5();
            p5.setVisible(true);
            this.setVisible(false);
        }

        else if (ae.getSource() == EI) {
            ExtraInfo ei = new ExtraInfo();
            ei.setVisible(true);
            this.setVisible(false);
        }

        else if (ae.getSource() == exitbtn) {
            System.exit(0);

        }

    }

}
