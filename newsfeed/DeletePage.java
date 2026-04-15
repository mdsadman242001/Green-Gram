package newsfeed;

import filemanager.*;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DeletePage extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield, phfield, emailf, dafield, mofield, yefield;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot, next, delete;
	JCheckBox c1, c2, c3, c4, c5, c6, c7, c8, c9, c10, c11;

	JLabel mesLabel = new JLabel("Why do you want to delete? ");
	JLabel mes2Label = new JLabel("Name");
	JLabel mes3Label = new JLabel("Password");

	String pp;

	public DeletePage(String p) {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mesLabel.setBounds(370, 80, 500, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 30));
		panel.add(mesLabel);

		mes2Label.setBounds(900, 315, 250, 50);
		mes2Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes2Label);

		mes3Label.setBounds(900, 415, 250, 50);
		mes3Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes3Label);

		nfield = new JTextField();
		nfield.setBounds(900, 350, 250, 50);
		panel.add(nfield);

		pfield = new JPasswordField();
		pfield.setBounds(900, 450, 250, 50);
		panel.add(pfield);

		c1 = new JCheckBox("I spend too much time here. ");
		c1.setBounds(400, 150, 300, 40);
		c1.setBackground(Color.white);
		panel.add(c1);

		c2 = new JCheckBox("I have a privacy concern. ");
		c2.setBounds(400, 200, 300, 40);
		c2.setBackground(Color.white);
		panel.add(c2);

		c3 = new JCheckBox("I don't feel safe here. ");
		c3.setBounds(400, 250, 300, 40);
		c3.setBackground(Color.white);
		panel.add(c3);

		c4 = new JCheckBox("My account was hacked. ");
		c4.setBounds(400, 300, 300, 40);
		c4.setBackground(Color.white);
		panel.add(c4);

		c5 = new JCheckBox("I no longer find this usefull. ");
		c5.setBounds(400, 350, 300, 40);
		c5.setBackground(Color.white);
		panel.add(c5);

		c6 = new JCheckBox("Escaping Virtual World. ");
		c6.setBounds(400, 400, 300, 40);
		c6.setBackground(Color.white);
		;
		panel.add(c6);

		c7 = new JCheckBox("Misinformation Spread rapidly ");
		c7.setBounds(400, 450, 300, 40);
		c7.setBackground(Color.white);
		panel.add(c7);

		c8 = new JCheckBox("Distraction from Real-life Connections. ");
		c8.setBounds(400, 500, 300, 40);
		c8.setBackground(Color.white);
		panel.add(c8);

		c9 = new JCheckBox("Manipulative Algorithms. ");
		c9.setBounds(400, 550, 300, 40);
		c9.setBackground(Color.white);
		panel.add(c9);

		c10 = new JCheckBox("Political Disagreements. ");
		c10.setBounds(400, 600, 300, 40);
		c10.setBackground(Color.white);
		panel.add(c10);

		c11 = new JCheckBox("Others");
		c11.setBounds(400, 650, 300, 40);
		c11.setBackground(Color.white);
		panel.add(c11);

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

		delete = new JButton("Delete Account");
		delete.setBounds(1300, 700, 190, 60);
		delete.setBackground(Color.WHITE);
		delete.setForeground(Color.BLACK);
		delete.addMouseListener(this);
		delete.addActionListener(this);
		panel.add(delete);
		delete.setFocusable(false);
		delete.setBorder(null);
		delete.setBackground(new Color(230, 230, 250));
		delete.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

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
		if (me.getSource() == delete) {
			delete.setForeground(Color.red);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == delete) {
			delete.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {

		String name = nfield.getText();
		String password = pfield.getText();
		FileUtils u_file = new FileUtils();

		if (ae.getSource() == delete) {
			if (name.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up Name & Password ");
			} else if (password.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up Name & Password ");
			} else {
				JOptionPane.showMessageDialog(null, " Are you sure you want to delete your account? ");

				u_file.deleteId(password);
				DLSuccess dls = new DLSuccess();
				dls.setVisible(true);
				this.setVisible(false);
			}

		} else if (ae.getSource() == exitbtn) {
			NewsF nf = new NewsF(pp);
			nf.setVisible(true);
			this.setVisible(false);
		}

	}

}
