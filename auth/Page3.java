package auth;

import filemanager.*;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Page3 extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill, phl;
	Font myfont;
	Color mycolor;
	JTextField nfield;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot;
	JLabel mesLabel = new JLabel("Check Your Details");

	public Page3(String name, String pass, String email, String ph) {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mesLabel.setBounds(700, 10, 250, 50);
		mesLabel.setFont(new Font(null, Font.BOLD, 25));
		panel.add(mesLabel);

		namel = new JLabel("Name:                   " + name);
		namel.setBounds(500, 100, 1000, 50);
		namel.setOpaque(true);
		namel.setBackground(mycolor);
		namel.setFont(myfont);
		panel.add(namel);

		passl = new JLabel("Password:            " + pass);
		passl.setBounds(500, 180, 1000, 50);
		passl.setOpaque(true);
		passl.setBackground(mycolor);
		passl.setFont(myfont);
		panel.add(passl);

		emaill = new JLabel("Email:                    " + email);
		emaill.setBounds(500, 260, 1000, 50);
		emaill.setOpaque(true);
		emaill.setBackground(mycolor);
		emaill.setFont(myfont);
		panel.add(emaill);

		phl = new JLabel("Phone Number:   " + ph);
		phl.setBounds(500, 340, 1000, 50);
		phl.setOpaque(true);
		phl.setBackground(mycolor);
		phl.setFont(myfont);
		panel.add(phl);

		signup = new JButton("SIGN UP");
		signup.setBounds(700, 500, 100, 60);
		signup.setBackground(Color.WHITE);
		signup.setForeground(Color.BLACK);
		signup.addMouseListener(this);
		signup.addActionListener(this);
		panel.add(signup);
		signup.setFocusable(false);
		signup.setBorder(null);
		signup.setBackground(new Color(230, 230, 250));
		signup.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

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

		this.add(panel);

	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == signup) {
			signup.setForeground(Color.green);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == signup) {
			signup.setBackground(new Color(230, 230, 250));
			signup.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == exitbtn) {
			Page2 p2 = new Page2();
			p2.setVisible(true);
			this.setVisible(false);
		} else if (ae.getSource() == signup) {
			Page4 p4 = new Page4();
			p4.setVisible(true);
			this.setVisible(false);
		}
	}

}