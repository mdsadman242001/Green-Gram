package newsfeed;

import filemanager.*;

import auth.sign_up;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UpdatePage extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield, emailf, currentpfield, phfield, pfield;
	JPasswordField npfield, cpfield;
	JButton signin, exitbtn, signup, forgot, next;

	JLabel mes5Label = new JLabel("Update Your Information: ");
	JLabel mes6Label = new JLabel("Enter Current Password: ");
	JLabel mesLabel = new JLabel("Update Your Name: ");
	JLabel mes2Label = new JLabel("Update Your Password: ");
	JLabel mes3Label = new JLabel("Confirm New Password: ");
	JLabel mes4Label = new JLabel("Update Your Email: ");
	JLabel mes7Label = new JLabel("Update Your phone Number: ");

	String pp;

	public UpdatePage(String p) {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mes5Label.setBounds(600, 50, 400, 50);
		mes5Label.setFont(new Font(null, Font.BOLD, 25));
		panel.add(mes5Label);

		mes6Label.setBounds(400, 165, 200, 50);
		mes6Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes6Label);

		mesLabel.setBounds(400, 265, 200, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mesLabel);

		mes2Label.setBounds(400, 365, 200, 50);
		mes2Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes2Label);

		mes3Label.setBounds(400, 465, 200, 50);
		mes3Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes3Label);

		mes4Label.setBounds(400, 565, 200, 50);
		mes4Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes4Label);

		mes7Label.setBounds(400, 665, 200, 50);
		mes7Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes7Label);

		currentpfield = new JTextField();
		currentpfield.setBounds(650, 165, 350, 50);
		panel.add(currentpfield);

		nfield = new JTextField();
		nfield.setBounds(650, 265, 350, 50);
		panel.add(nfield);

		npfield = new JPasswordField();
		npfield.setBounds(650, 365, 350, 50);
		panel.add(npfield);

		cpfield = new JPasswordField();
		cpfield.setBounds(650, 465, 350, 50);
		panel.add(cpfield);

		emailf = new JTextField();
		emailf.setBounds(650, 565, 350, 50);
		panel.add(emailf);

		phfield = new JTextField();
		phfield.setBounds(650, 665, 350, 50);
		panel.add(phfield);

		next = new JButton("Update");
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

		this.pp = p;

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

		String currentpassword = currentpfield.getText();
		String name = nfield.getText();
		String password = npfield.getText();
		String confirmpassword = cpfield.getText();
		String email = emailf.getText();
		String ph = phfield.getText();

		if (ae.getSource() == next) {

			if (currentpassword.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up All Details ");
			} else if (name.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up All Details ");
			} else if (password.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up All Details ");
			} else if (confirmpassword.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Fill Up All Details ");
			} else if (email.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up All Details ");
			} else if (ph.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up All Details ");
			}

			else {
				JOptionPane.showMessageDialog(null, " Are you sure you want to update your profile? ");
				FileUtils f = new FileUtils();
				f.deleteId(currentpassword);
				sign_up s = new sign_up(name, password, email, ph);
				UPSuccess ups = new UPSuccess();
				ups.setVisible(true);
				this.setVisible(false);
			}

		}

		else if (ae.getSource() == exitbtn) {
			ProfileDetails pd = new ProfileDetails(pp);
			pd.setVisible(true);
			this.setVisible(false);
		}

	}

}
