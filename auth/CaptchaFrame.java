package auth;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class CaptchaFrame extends JFrame implements ActionListener {
    private JLabel captchaLabel;
    private JTextField userInputField;
    private JButton refreshButton, next;
    private String captchaText;

    public CaptchaFrame() {

        ImageIcon image = new ImageIcon("D:\\Desktop\\Tree\\Project 25\\pro3.jpg");
        this.setIconImage(image.getImage());

        setTitle("Green Gram");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        captchaLabel = new JLabel();
        generateCaptcha();

        userInputField = new JTextField(10);
        refreshButton = new JButton("Refresh");
        refreshButton.setFocusable(false);

        next = new JButton("NEXT");
        next.setBounds(200, 100, 100, 60);

        next.addActionListener(this);
        next.setFocusable(false);

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateCaptcha();
            }
        });

        JPanel panel = new JPanel();
        panel.add(captchaLabel);
        panel.add(userInputField);
        panel.add(refreshButton);
        panel.add(next);

        add(panel);

        setVisible(true);
    }

    private void generateCaptcha() {
        captchaText = generateRandomString(6);
        captchaLabel.setText(captchaText);
    }

    private String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder builder = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            builder.append(chars.charAt(index));
        }

        return builder.toString();
    }

    public void actionPerformed(ActionEvent ae) {
        String name, pass;
        name = userInputField.getText();

        if (ae.getSource() == next) {
            if (captchaText.equals(name)) {
                SwingUtilities.invokeLater(() -> new CaptchaFrame().setVisible(false));
                Page2 p2 = new Page2();
                p2.setVisible(true);
                this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Type the correct massege");

            }

        }
    }
}
