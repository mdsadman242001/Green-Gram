package auth;

import filemanager.*;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Page7 extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield, usernfield, vcode;
	JPasswordField npfield, cpfield;
	JButton signin, exitbtn, signup, forgot, getst, next;
	JLabel mesLabel = new JLabel("Enter New Password");
	JLabel mes2Label = new JLabel("Confirm New Password");
	String e;

	public Page7(String mail) {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mesLabel.setBounds(550, 280, 250, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mesLabel);

		mes2Label.setBounds(550, 400, 250, 50);
		mes2Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes2Label);

		npfield = new JPasswordField();
		npfield.setBounds(550, 320, 400, 50);
		panel.add(npfield);

		cpfield = new JPasswordField();
		cpfield.setBounds(550, 440, 400, 50);
		panel.add(cpfield);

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

		next = new JButton("NEXT");
		next.setBounds(1300, 700, 100, 60);
		next.setBackground(Color.WHITE);
		next.setForeground(Color.BLACK);
		next.addMouseListener(this);
		next.addActionListener(this);
		panel.add(next);
		next.setFocusable(false);
		next.setBorder(null);
		next.setBackground(new Color(230, 230, 250));
		next.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));
		this.e = mail;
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
		FileUtils f = new FileUtils();
		String p = npfield.getText();
		String cp = cpfield.getText();

		String old_pass = f.getPass(e);
		String name = f.getName(old_pass);
		String ph = f.getPh(old_pass);
		f.deleteId(old_pass);

		if (ae.getSource() == next) {
			if (p.equals(cp)) {
				f.sign_up(name, p, e, ph);
				Page8 p8 = new Page8();
				p8.setVisible(true);
				this.setVisible(false);
			} else {
				JOptionPane.showMessageDialog(null, " Enter both Password Similarly");
			}

		} else if (ae.getSource() == exitbtn) {
			Page5 p6 = new Page5();
			p6.setVisible(true);
			this.setVisible(false);
		}

	}
}