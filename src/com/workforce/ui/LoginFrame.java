package com.workforce.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

import com.workforce.ui.helpers.StyleHelper;
import com.workforce.services.CredentialService;
import com.workforce.services.LogService;

public class LoginFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn;

    public LoginFrame() {

        setTitle("WorkForce Hub Login");

        setSize(1000, 650);

        setLayout(null);

        setResizable(false);

        // BACKGROUND
        getContentPane().setBackground(
                StyleHelper.backgroundColor()
        );

        // LEFT PANEL
        JPanel leftPanel = new JPanel();

        leftPanel.setLayout(null);

        leftPanel.setBounds(
                0, 0, 500, 650
        );

        leftPanel.setBackground(
                new Color(32, 42, 68)
        );

        add(leftPanel);

        // APP TITLE
        JLabel appTitle =
                new JLabel("WorkForce Hub");

        appTitle.setForeground(Color.WHITE);

        appTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        36
                )
        );

        appTitle.setBounds(
                90, 180, 350, 50
        );

        leftPanel.add(appTitle);

        // SUBTITLE
        JLabel subtitle =
                new JLabel(
                        "Employee Management System"
                );

        subtitle.setForeground(
                new Color(210,210,210)
        );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        20
                )
        );

        subtitle.setBounds(
                90, 240, 320, 30
        );

        leftPanel.add(subtitle);

        // LOGIN PANEL
        JPanel loginPanel = new JPanel();

        loginPanel.setLayout(null);

        loginPanel.setBounds(
                610, 140, 300, 350
        );

        loginPanel.setBackground(
                StyleHelper.panelColor()
        );

        loginPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        new LineBorder(
                                new Color(200,200,200),
                                1,
                                true
                        ),

                        BorderFactory.createEmptyBorder(
                                10,10,10,10
                        )
                )
        );

        add(loginPanel);

        // LOGIN TITLE
        JLabel loginTitle =
                new JLabel("LOGIN");

        loginTitle.setFont(
                StyleHelper.titleFont()
        );

        loginTitle.setBounds(
                95, 25, 150, 35
        );

        loginPanel.add(loginTitle);

        // USERNAME LABEL
        JLabel userLabel =
                new JLabel("Username");

        userLabel.setFont(
                StyleHelper.normalFont()
        );

        userLabel.setBounds(
                35, 90, 100, 25
        );

        loginPanel.add(userLabel);

        // USERNAME FIELD
        usernameField =
                new JTextField();

        usernameField.setBounds(
                35, 120, 230, 38
        );

        StyleHelper.styleField(
                usernameField
        );

        loginPanel.add(usernameField);

        // PASSWORD LABEL
        JLabel passLabel =
                new JLabel("Password");

        passLabel.setFont(
                StyleHelper.normalFont()
        );

        passLabel.setBounds(
                35, 180, 100, 25
        );

        loginPanel.add(passLabel);

        // PASSWORD FIELD
        passwordField =
                new JPasswordField();

        passwordField.setBounds(
                35, 210, 230, 38
        );

        StyleHelper.styleField(
                passwordField
        );

        loginPanel.add(passwordField);

        // LOGIN BUTTON
        loginBtn =
                new JButton("Login");

        loginBtn.setBounds(
                75, 280, 150, 42
        );

        loginBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(
                loginBtn
        );

        loginPanel.add(loginBtn);

        // LOGIN ACTION
        loginBtn.addActionListener(e -> {

            String username =
                    usernameField.getText();

            String password =
                    new String(
                            passwordField.getPassword()
                    );

            if (

                    username.equals(
                            CredentialService.getUsername()
                    )

                            &&

                            password.equals(
                                    CredentialService.getPassword()
                            )

            ) {

                LogService.addLog(
                        username + " logged in"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!"
                );

                new Dashboard();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password!"
                );
            }
        });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setVisible(true);
    }
}