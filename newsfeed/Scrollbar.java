package newsfeed;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class Scrollbar extends JFrame implements ActionListener {
	JButton exitbtn;
	Font myfont;

	public Scrollbar() {
		setTitle("Green Gram");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(650, 800);
		setLocationRelativeTo(null);

		ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
		this.setIconImage(image.getImage());

		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        myfont = new Font("Serif", Font.PLAIN, 30);


		exitbtn = new JButton("Back");
		exitbtn.setBounds(10, 10, 60, 60);
		exitbtn.setBackground(Color.WHITE);
		exitbtn.setForeground(Color.BLACK);
		exitbtn.addActionListener(this);
		panel.add(exitbtn);
		exitbtn.setFocusable(false);
		exitbtn.setBorder(null);
		exitbtn.setBackground(new Color(230, 230, 250));
		exitbtn.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 15));

		for (int i = 1; i <= 20; i++) {

			try (BufferedReader reader = new BufferedReader(new FileReader("filemanager/post.txt"))) {
				String line;
				while ((line = reader.readLine()) != null) {
					String[] parts = line.split(":");
					if (parts.length == 2) {
						JLabel label = new JLabel(parts[0] + ": " + parts[1]);
						label.setFont(myfont);

						System.out.println("Post no." + i);
						System.out.println("Name: " + parts[0]);
						System.out.println(parts[1] + "\n");
						panel.add(label);

					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		JScrollPane scrollPane = new JScrollPane(panel);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		this.add(scrollPane);
	}

	public void actionPerformed(ActionEvent ae) {

		if (ae.getSource() == exitbtn) {
			NewsF n = new NewsF("");
			this.setVisible(false);
		}

	}
}
