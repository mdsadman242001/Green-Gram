package auth;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import auth.*;

public class Page2 extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl;
	Font myfont;
	Color mycolor;
	JTextField nfield, phfield, emailf, dafield, mofield, yefield;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, forgot, next;
	JLabel mesLabel = new JLabel("Name");
	JLabel mes2Label = new JLabel("Password");
	JLabel mes3Label = new JLabel("Email");
	JLabel mes4Label = new JLabel("Phone Number");
	JLabel mes5Label = new JLabel("Enter Your Date of Birth");
	JLabel mes6Label = new JLabel("Gender");
	JLabel mes7Label = new JLabel("Enter Your Information");

	JRadioButton r1, r2, r3;
	ButtonGroup bg1;
	JComboBox combo1, combo2, combo3;

	public Page2() {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		mesLabel.setBounds(400, 165, 250, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mesLabel);

		mes2Label.setBounds(400, 265, 250, 50);
		mes2Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes2Label);

		mes3Label.setBounds(400, 365, 250, 50);
		mes3Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes3Label);

		mes4Label.setBounds(400, 465, 250, 50);
		mes4Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes4Label);

		mes5Label.setBounds(400, 565, 250, 50);
		mes5Label.setFont(new Font(null, Font.PLAIN, 15));
		panel.add(mes5Label);

		mes6Label.setBounds(1050, 180, 250, 50);
		mes6Label.setFont(new Font(null, Font.BOLD, 20));
		panel.add(mes6Label);

		mes7Label.setBounds(550, 40, 450, 50);
		mes7Label.setFont(new Font(null, Font.BOLD, 40));
		panel.add(mes7Label);

		nfield = new JTextField();
		nfield.setBounds(400, 200, 400, 50);
		panel.add(nfield);

		pfield = new JPasswordField();
		pfield.setBounds(400, 300, 400, 50);
		panel.add(pfield);

		emailf = new JTextField();
		emailf.setBounds(400, 400, 400, 50);
		panel.add(emailf);

		phfield = new JTextField();
		phfield.setBounds(400, 500, 400, 50);
		panel.add(phfield);

		r1 = new JRadioButton("Male");
		r1.setBounds(1050, 235, 75, 35);
		panel.add(r1);
		r1.setBackground(new Color(230, 230, 250));
		r1.setFocusable(false);

		r2 = new JRadioButton("Female");
		r2.setBounds(1050, 270, 75, 35);
		panel.add(r2);
		r2.setBackground(new Color(230, 230, 250));
		r2.setFocusable(false);

		r3 = new JRadioButton("Other");
		r3.setBounds(1050, 305, 75, 35);
		panel.add(r3);
		r3.setBackground(new Color(230, 230, 250));
		r3.setFocusable(false);

		bg1 = new ButtonGroup();
		bg1.add(r1);
		bg1.add(r2);
		bg1.add(r3);

		String item1[] = { "Day", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16",
				"17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" };
		combo1 = new JComboBox(item1);
		combo1.setBounds(400, 610, 110, 35);
		panel.add(combo1);

		String item2[] = { "Month", "January", "February", "March", "April", "May", "June", "July", "August",
				"September", "October", "November", "December" };
		combo2 = new JComboBox(item2);
		combo2.setBounds(520, 610, 110, 35);
		panel.add(combo2);

		String item3[] = { "Year", "1970", "1971", "1972", "1973", "1974", "1975", "1976", "1977", "1978", "1979",
				"1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990", "1991", "1992",
				"1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005",
				"2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018",
				"2019", "2020", "2021", "2022", "2023" };
		combo3 = new JComboBox(item3);
		combo3.setBounds(640, 610, 110, 35);
		panel.add(combo3);

		next = new JButton("NEXT");
		next.setBounds(1300, 700, 100, 60);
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
		String name = nfield.getText();
		String password = pfield.getText();
		String email = emailf.getText();
		String ph = phfield.getText();

		sign_up s = new sign_up(name, password, email, ph);

		if (ae.getSource() == next) {
			if (name.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up Name ");
			} else if (password.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up Password ");
			} else if (email.isEmpty()) {
				JOptionPane.showMessageDialog(null, " Fill Up Email ");
			} else {
				Page3 p3 = new Page3(name, password, email, ph);
				p3.setVisible(true);
				this.setVisible(false);
			}
		}

		else if (ae.getSource() == exitbtn) {
			Page1 p1 = new Page1();
			p1.setVisible(true);
			this.setVisible(false);
		}

	}
}