import java.lang.*;
import auth.*;
import newsfeed.Scrollbar;

import javax.swing.SwingUtilities;

public class Main
{
	public static void main(String [] args)
	{
		Page1 f1= new Page1();
		f1.setVisible(true);
		SwingUtilities.invokeLater(() -> new Scrollbar().setVisible(false));
       // SwingUtilities.invokeLater(() -> new CaptchaFrame().setVisible(false));

	}
}


