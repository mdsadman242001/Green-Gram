package auth;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Page6 extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill, otp;
	Font myfont;
	Color mycolor;
	JTextField nfield, usernfield, vcode;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot, getst, next;

	int o;
	String x, mail;

	public Page6(int code, String email) {

		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		vcode = new JTextField();
		vcode.setBounds(550, 350, 400, 50);
		panel.add(vcode);

		otp = new JLabel("Enter OTP");
		otp.setBounds(550, 310, 250, 50);
		otp.setOpaque(true);
		panel.add(otp);
		otp.setFocusable(false);
		otp.setBorder(null);
		otp.setBackground(new Color(230, 230, 250));
		otp.setFont(new Font("Arial", Font.PLAIN, 15));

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

		this.o = code;
		this.mail = email;

		this.x = Integer.toString(o);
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
		String OTP = vcode.getText();
		System.out.println("OTP: " + OTP);
		System.out.println("PAra: " + x);
		System.out.println(x.equals(OTP));

		if (ae.getSource() == exitbtn) {
			Page5 p5 = new Page5();
			p5.setVisible(true);
			this.setVisible(false);

		} else if (ae.getSource() == next) {
			if (x.equals(OTP)) {
				Page7 p7 = new Page7(mail);
				p7.setVisible(true);
				this.setVisible(false);
			} else {

				JOptionPane.showMessageDialog(null, "Verification Failer! Wrong OTP");
				Page5 p5 = new Page5();
				p5.setVisible(true);
				this.setVisible(false);

			}
		}
	}
}