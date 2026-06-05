package view;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import database.DBConnection;

public class LoginForm extends JFrame {

    JLabel lblUser, lblPass;

    JTextField txtUser;

    JPasswordField txtPass;

    JButton btnLogin;

    public LoginForm() {

        setTitle("Đăng nhập");

        setSize(400,250);

        setLayout(null);

        lblUser = new JLabel("Username");
        lblUser.setBounds(50,50,100,30);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(150,50,150,30);
        add(txtUser);

        lblPass = new JLabel("Password");
        lblPass.setBounds(50,100,100,30);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(150,100,150,30);
        add(txtPass);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(150,150,100,30);
        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                login();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    private void login() {

        String username =
                txtUser.getText();

        String password =
                txtPass.getText();

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
            "SELECT * FROM Users "
            + "WHERE Username=? "
            + "AND Password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                this,
                "Đăng nhập thành công");

                new ProductForm();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                this,
                "Sai tài khoản hoặc mật khẩu");
            }

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    }
}