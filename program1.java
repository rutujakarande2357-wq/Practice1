
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginPage extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel;
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn, resetBtn;

    public LoginPage() {

        setTitle("pranm Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        title = new JLabel("pranm Login");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(110, 20, 200, 30);
        add(title);

        userLabel = new JLabel("Username");
        userLabel.setBounds(50, 80, 100, 25);
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 80, 180, 25);
        add(usernameField);

        passLabel = new JLabel("Password");
        passLabel.setBounds(50, 120, 100, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 120, 180, 25);
        add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(70, 180, 100, 30);
        loginBtn.addActionListener(this);
        add(loginBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(220, 180, 100, 30);
        resetBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });
        add(resetBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Demo Login
        if (username.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password");
        }
    }

    public static void main(String[] args) {
        new LoginPage();

class Demo{
    public static void main(String args[]){
        for(int i=0;i<5;i++){
            System.out.println("Welcome to java programming");
        }
        for(int i=0;i<5;i++){
            System.out.println("hello rutuja here");
        }
    }
}
