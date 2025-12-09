package minimarket.ui;

import java.awt.*;
import javax.swing.*;
import minimarket.dao.UserDao;
import minimarket.model.User;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private UserDao userDao = new UserDao();

    public LoginFrame() {
        setTitle("Login Minimarket");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Username:"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        JButton btnLogin = new JButton("LOGIN");
        add(new JLabel("")); // Spacer
        add(btnLogin);

        btnLogin.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        User loggedInUser = userDao.login(user, pass);

        if (loggedInUser != null) {
            JOptionPane.showMessageDialog(this, "Login Berhasil! Role: " + loggedInUser.getRole());
            new MainFrame().setVisible(true); // Buka MainFrame
            this.dispose(); // Tutup LoginFrame
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password Salah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}