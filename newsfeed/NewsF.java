package newsfeed;

import java.lang.*;
import javax.swing.*;

import auth.ExtraInfo;

import java.awt.*;
import java.awt.event.*;

public class NewsF extends JFrame implements MouseListener, ActionListener {
	JPanel panel;
	JLabel namel, passl, emaill, serach;
	Font myfont;
	Color mycolor;
	JTextField nfield, usernfield, vcode, searchf, emailf;
	JPasswordField pfield;
	JButton search, exitbtn, signup, forgot, getst, next, home, profile, post;
    JLabel background;

	String password;

	public NewsF(String pass) {
		super("Go GREEN");
		this.setSize(1600, 800);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		try {
            ImageIcon backgroundImage = new ImageIcon("pro7.jpg");
            Image scaledImage = backgroundImage.getImage().getScaledInstance(1600, 800, Image.SCALE_SMOOTH);
            ImageIcon scaledBackground = new ImageIcon(scaledImage);

            background = new JLabel(scaledBackground);
            background.setLayout(new BorderLayout());
            this.setContentPane(background);
        } catch (Exception e) {
            e.printStackTrace();
        }

		myfont = new Font("Cambria", Font.PLAIN, 28);
		mycolor = new Color(230, 230, 250);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(mycolor);

	    panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);
        background.add(panel);

		
		serach = new JLabel("Enter Name You Want To Search");
		serach.setBounds(10, 10, 400, 80);
		serach.setLayout(null);
		serach.setFont(new Font("Arial", Font.PLAIN, 15));
		panel.add(serach);

		searchf = new JTextField();
		searchf.setBounds(10, 60, 400, 35);
		panel.add(searchf);

		search = new JButton("Search");
		search.setBounds(325, 100, 100, 35);
		search.setBackground(Color.WHITE);
		search.setForeground(Color.BLACK);
		search.setFont(new Font("Arial", Font.BOLD | Font.PLAIN, 20));
		search.addMouseListener(this);
		search.addActionListener(this);
		search.setFocusable(false);
		search.setBorder(null);
		search.setBackground(new Color(230, 230, 250));
		panel.add(search);

		home = new JButton("News Feed");
		home.setBounds(500, 60, 120, 40);
		panel.add(home);
		home.setFocusable(false);
		home.setFont(new Font("Arial", Font.BOLD | Font.PLAIN, 15));
		home.addActionListener(this);

		profile = new JButton("Profile");
		profile.setBounds(100, 200, 100, 40);
		panel.add(profile);
		profile.setFocusable(false);
		profile.setFont(new Font("Arial", Font.BOLD | Font.PLAIN, 15));
		profile.addActionListener(this);

		post = new JButton("Post");
		post.setBounds(205, 200, 100, 40);
		panel.add(post);
		post.setFocusable(false);
		post.setFont(new Font("Arial", Font.BOLD | Font.PLAIN, 15));
		post.addActionListener(this);

		exitbtn = new JButton("X");
		exitbtn.setBounds(1450, 10, 60, 60);
		exitbtn.setBackground(Color.WHITE);
		exitbtn.setForeground(Color.BLACK);
		exitbtn.addMouseListener(this);
		exitbtn.addActionListener(this);
		panel.add(exitbtn);
		exitbtn.setFocusable(false);
		exitbtn.setBorder(null);
		exitbtn.setBackground(new Color(230, 230, 250));
		exitbtn.setFont(new Font("Arial", Font.BOLD | Font.PLAIN, 20));

		next = new JButton("NEXT");
		next.setBounds(1300, 700, 100, 60);
		next.setBackground(Color.WHITE);
		next.setForeground(Color.BLACK);
		next.addActionListener(this);
		next.setFocusable(false);
		next.setBorder(null);
		next.setBackground(new Color(230, 230, 250));
		next.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 20));

		

		this.password = pass;
		this.add(panel);

	}

	public void mouseClicked(MouseEvent me) {
	}

	public void mousePressed(MouseEvent me) {
	}

	public void mouseReleased(MouseEvent me) {
	}

	public void mouseEntered(MouseEvent me) {
		if (me.getSource() == search) {
			search.setForeground(Color.blue);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setForeground(Color.RED);
		}

	}

	public void mouseExited(MouseEvent me) {
		if (me.getSource() == search) {
			search.setBackground(new Color(230, 230, 250));
			search.setForeground(Color.BLACK);
		} else if (me.getSource() == exitbtn) {
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		}

		else {
			// goooooood prrraaaaaacccctttttiiiiicccce
		}
	}

	public void actionPerformed(ActionEvent ae) {
		String name = searchf.getText();

		if (ae.getSource() == exitbtn) {
			System.exit(0);

		} else if (ae.getSource() == home) {

			this.setVisible(true);
			SwingUtilities.invokeLater(() -> new Scrollbar().setVisible(true));

		}

		else if (ae.getSource() == profile) {
			ProfileDetails p1 = new ProfileDetails(password);
			p1.setVisible(true);
			this.setVisible(false);
			SwingUtilities.invokeLater(() -> new Scrollbar().setVisible(false));

		} else if (ae.getSource() == post) {
			Posting posting = new Posting(password);
			posting.setVisible(true);
			this.setVisible(false);
			SwingUtilities.invokeLater(() -> new Scrollbar().setVisible(false));

		} else if (ae.getSource() == search) {
			Searching s = new Searching(name, password);
			s.setVisible(true);
			this.setVisible(false);
			SwingUtilities.invokeLater(() -> new Scrollbar().setVisible(false));

		} 

	}
}