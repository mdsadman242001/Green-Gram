package newsfeed;

import filemanager.*;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ProfileDetails extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill, phl;
	Font myfont;
	Color mycolor;
	JTextField nfield, phfield, emailf, dafield, mofield, yefield;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot, next, update, delete;
	JLabel mes7Label = new JLabel("Your Personal Details");

	String password;

	public ProfileDetails(String ppass) {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		FileUtils u_file = new FileUtils();

		System.out.println("Pass check: " + ppass);

		String name = u_file.getName(ppass);
		String email = u_file.getEmail(ppass);
		String ph = u_file.getPh(ppass);

		System.out.println("check "+email);

		myfont = new Font("Cambria", Font.PLAIN, 35);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mes7Label.setBounds(550, 25, 450, 50);
		mes7Label.setFont(new Font(null, Font.BOLD, 40));
		panel.add(mes7Label);

		namel = new JLabel("Name                   :" + name);
		namel.setBounds(520, 100, 1000, 50);
		namel.setOpaque(true);
		namel.setBackground(mycolor);
		namel.setFont(myfont);
		panel.add(namel);

		passl = new JLabel("Password            :" + ppass);
		passl.setBounds(520, 180, 1000, 50);
		passl.setOpaque(true);
		passl.setBackground(mycolor);
		passl.setFont(myfont);
		panel.add(passl);

		emaill = new JLabel("Email                    :" + email);
		emaill.setBounds(520, 260, 1000, 50);
		emaill.setOpaque(true);
		emaill.setBackground(mycolor);
		emaill.setFont(myfont);
		panel.add(emaill);

		phl = new JLabel("Phone Number   :" + ph);
		phl.setBounds(520, 340, 1000, 50);
		phl.setOpaque(true);
		phl.setBackground(mycolor);
		phl.setFont(myfont);
		panel.add(phl);

		update = new JButton("Update");
		update.setBounds(500, 500, 120, 50);
		update.setFocusable(false);
		update.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 25));
		update.addMouseListener(this);
		update.addActionListener(this);
		panel.add(update);

		delete = new JButton("Delete");
		delete.setBounds(790, 500, 120, 50);
		delete.setFocusable(false);
		delete.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 25));
		delete.addMouseListener(this);
		delete.addActionListener(this);
		panel.add(delete);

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

		this.password = ppass;

		this.add(panel);
	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == update) {
			update.setForeground(Color.green);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		} else if (me.getSource() == delete) {
			delete.setForeground(Color.RED);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == update) {
			update.setBackground(new Color(230, 230, 250));
			update.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		} else if (me.getSource() == delete) {
			delete.setBackground(new Color(230, 230, 250));
			delete.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == update) {
			UpdatePage up = new UpdatePage(password);
			up.setVisible(true);
			this.setVisible(false);
		} else if (ae.getSource() == delete) {
			DeletePage dp = new DeletePage(password);
			dp.setVisible(true);
			this.setVisible(false);
		} else if (ae.getSource() == exitbtn) {
			NewsF nf = new NewsF(password);
			nf.setVisible(true);
			this.setVisible(false);
		}
	}

}
