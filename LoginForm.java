
package Quanlysinhvien;
import javax.swing.*;
public class LoginForm extends JFrame {
    JTextField txtUser = new JTextField();
    JPasswordField txtPass = new JPasswordField();

    public LoginForm() {
        setTitle("Đăng nhập");
        setSize(300,200);
        setLayout(null);

        JLabel l1 = new JLabel("User:");
        l1.setBounds(20,20,80,30);
        add(l1);
        txtUser.setBounds(100,20,150,30);
        add(txtUser);

        JLabel l2 = new JLabel("Pass:");
        l2.setBounds(20,60,80,30);
        add(l2);
        txtPass.setBounds(100,60,150,30);
        add(txtPass);

        JButton btnLogin = new JButton("Đăng nhập");
        btnLogin.setBounds(100,100,150,30);
        add(btnLogin);

        btnLogin.addActionListener(e -> {
            new StudentForm().setVisible(true);
            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
