package auth;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import auth.*;

public class Page4 extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot, getst;
	JLabel mesLabel = new JLabel("Your account has been created successfully!");

	public Page4() {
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

		getst = new JButton("Get Started");
		getst.setBounds(675, 600, 190, 60);
		getst.setBackground(Color.WHITE);
		getst.setForeground(Color.BLACK);
		getst.addMouseListener(this);
		getst.addActionListener(this);
		panel.add(getst);
		getst.setFocusable(false);
		getst.setBorder(null);
		getst.setBackground(new Color(230, 230, 250));
		getst.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

		this.add(panel);

	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == getst) {
			// next.setBackground(Color.GREEN);
			getst.setForeground(Color.green);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == getst) {
			getst.setBackground(new Color(230, 230, 250));
			getst.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == getst) {

			Page1 p1 = new Page1();
			p1.setVisible(true);
			this.setVisible(false);
		}
	}
}