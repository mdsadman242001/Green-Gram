package newsfeed;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DLSuccess extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield, emailf;
	JPasswordField npfield, cpfield;
	JButton signin, exitbtn, signup, forgot, next, goback;

	JLabel mesLabel = new JLabel("Your account has been deleted! ");

	public DLSuccess() {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mesLabel.setBounds(550, 300, 900, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 30));
		panel.add(mesLabel);

		goback = new JButton("Exit");
		goback.setBounds(700, 500, 90, 40);
		goback.setBackground(Color.WHITE);
		goback.setForeground(Color.BLACK);
		goback.addMouseListener(this);
		goback.addActionListener(this);
		panel.add(goback);
		goback.setFocusable(false);
		goback.setBorder(null);
		goback.setBackground(new Color(230, 230, 250));
		goback.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 27));

		this.add(panel);
	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == goback) {
			goback.setForeground(Color.green);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == goback) {
			goback.setBackground(new Color(230, 230, 250));
			goback.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {

		if (ae.getSource() == goback) {
			System.exit(0);

		}

	}

}
