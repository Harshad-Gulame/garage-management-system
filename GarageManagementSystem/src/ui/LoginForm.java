package ui;

import javax.swing.*;

public class LoginForm {
	

    public LoginForm() {

        JFrame frame = new JFrame("Login");
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 100, 30);
        frame.add(userLabel);

        // Username Field
        JTextField usernameField = new JTextField();
        usernameField.setBounds(150, 50, 150, 30);
        frame.add(usernameField);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);
        frame.add(passLabel);

        // Password Field
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 100, 150, 30);
        frame.add(passwordField);

        // Login Button
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 160, 100, 30);
        frame.add(loginBtn);

        // Button Action
        loginBtn.addActionListener(e -> {

            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(frame, "Login Successful!");
                frame.dispose(); // close login
                new Dashboard(); // open dashboard
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Credentials!");
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
    	
    	 try {
    	        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }

    	    // Then start UI
    	    new LoginForm();
    }
}