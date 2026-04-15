package auth;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ExtraInfo extends JFrame implements MouseListener, ActionListener
{
    JPanel panel;
	JLabel namel,passl,emaill;
	Font myfont;
	Color mycolor;
	JTextField nfield,phfield,emailf,dafield,mofield,yefield;
	JPasswordField pfield;
	JButton signin,exitbtn,signup,forgot,next,delete;
	
	JLabel mesLabel = new JLabel("Monjurul Islam Nimon (ID:23-50004-1)");
    JLabel mes2Label = new JLabel("Prithiraj Modak (ID:23-50007-1)");
	JLabel mes3Label = new JLabel("Nishan Ahamed (ID:23-50040-1)");
	JLabel mes4Label = new JLabel("MD. Sadman Sakib (ID:23-50039-1)");
	// JLabel mes5Label = new JLabel("Enter Your Date of Birth");
	// JLabel mes6Label = new JLabel("Gender");
	JLabel mes7Label = new JLabel("PRO IDIOT'S");
	

    public  ExtraInfo()
    {
        super("This page & details has been created by Nishan Ahamed :)");
        this.setSize(1600,800);

        ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
        this.setIconImage(image.getImage());

        myfont= new Font("Cambria",Font.PLAIN,28);
		mycolor= new Color(230, 230, 250);


        panel= new JPanel();
        panel.setLayout(null);
        panel.setBackground(mycolor);


		mesLabel.setBounds(475, 165, 1150, 50);  
		mesLabel.setFont(new Font(null,Font.PLAIN,40));
		panel.add(mesLabel);
      
  
		mes2Label.setBounds(475, 265, 1150, 50);  
		mes2Label.setFont(new Font(null,Font.PLAIN,40));
        panel.add(mes2Label);


		mes3Label.setBounds(475, 365, 1150, 50);  
		mes3Label.setFont(new Font(null,Font.PLAIN,40));
        panel.add(mes3Label);


		mes4Label.setBounds(475, 465, 1150, 50);  
		mes4Label.setFont(new Font(null,Font.PLAIN,40));
        panel.add(mes4Label);


		// mes5Label.setBounds(400, 565, 250, 50);  
		// mes5Label.setFont(new Font(null,Font.PLAIN,15));
        // panel.add(mes5Label);


		// mes6Label.setBounds(1050, 180, 250, 50);  
		// mes6Label.setFont(new Font(null,Font.BOLD,20));
        // panel.add(mes6Label);
		
		mes7Label.setBounds(650,40, 450, 50);  
		mes7Label.setFont(new Font(null, Font.BOLD, 40));
		panel.add(mes7Label);



        exitbtn= new JButton("<<");
		exitbtn.setBounds(10,10,60,60);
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

	public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		// if(me.getSource() == delete)
		// {
		// 	//next.setBackground(Color.GREEN);
		// 	delete.setForeground(Color.red);
		// }
		 if(me.getSource() == exitbtn)
		{
			exitbtn.setBackground(Color.BLUE);
			exitbtn.setForeground(Color.RED);
		}
		else
		{
			
		}
	}
    
	public void mouseExited(MouseEvent me)
	{
		// if(me.getSource() == delete)
		// {
		// 	delete.setForeground(Color.BLACK);
		// }
		 if(me.getSource() == exitbtn)
		{
			exitbtn.setBackground(new Color(230, 230, 250));
			exitbtn.setForeground(Color.BLACK);
		}
		else
		{
			
		}
	}


         public void actionPerformed(ActionEvent ae)
         {
	

        if(ae.getSource() == exitbtn)
		{
			Page1 p1= new Page1();
			p1.setVisible(true);
			this.setVisible(false);
			
		}
    }
  
}

