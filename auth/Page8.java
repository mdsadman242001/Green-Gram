package auth;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import auth.*;

public class Page8 extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield, usernfield, vcode;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot, getst, next;
	JLabel mesLabel = new JLabel("Your password has been changed succesfully!");

	public Page8() {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mesLabel.setBounds(400, 300, 900, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 35));
		panel.add(mesLabel);

		next = new JButton("NEXT");
		next.setBounds(675, 600, 190, 60);
		next.setBackground(Color.WHITE);
		next.setForeground(Color.BLACK);
		next.addMouseListener(this);
		next.addActionListener(this);
		panel.add(next);
		next.setFocusable(false);
		next.setBorder(null);
		next.setBackground(new Color(230, 230, 250));
		next.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

		this.add(panel);
	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == next) {
			next.setForeground(Color.green);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == next) {
			next.setBackground(new Color(230, 230, 250));
			next.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == next) {
			Page1 p1 = new Page1();
			p1.setVisible(true);
			this.setVisible(false);

		}

	}
}