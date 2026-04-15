package newsfeed;

import filemanager.*;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Creatpost extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield, usernfield;
	JPasswordField pfield;
	JButton signin, exitbtn, signup, post, getst, next;
	JLabel mesLabel = new JLabel("Enter youe email");

	String n, p;

	public Creatpost(String name, String pass) {
		super("Green Gram");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

		JLabel mesLabel = new JLabel("Write your post here:");
		mesLabel.setBounds(550, 210, 250, 50);
		mesLabel.setFont(new Font(null, Font.PLAIN, 20));
		panel.add(mesLabel);

		nfield = new JTextField();
		nfield.setBounds(550, 250, 450, 200);
		panel.add(nfield);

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

		post = new JButton("Post");
		post.setBounds(675, 500, 190, 60);
		post.setBackground(Color.BLUE);
		post.addMouseListener(this);
		post.addActionListener(this);
		panel.add(post);
		post.setFocusable(false);
		post.setBorder(null);
		post.setBackground(new Color(230, 230, 250));
		post.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 25));

		FileUtils f = new FileUtils();

		this.p = pass;
		this.n = f.getName(p);

		this.add(panel);
	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == post) {
			post.setForeground(Color.green);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		} else {

		}
	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == post) {
			post.setBackground(new Color(230, 230, 250));
			post.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		} else {

		}
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == post) {
			FileUtils f = new FileUtils();

			String post = nfield.getText();
			f.writePost(n, post);

			Posting p1 = new Posting(p);
			p1.setVisible(true);
			this.setVisible(false);
		} else if (ae.getSource() == exitbtn) {
			Posting p1 = new Posting(p);
			p1.setVisible(true);
			this.setVisible(false);

		}
	}
}
