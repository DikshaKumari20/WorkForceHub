package com.workforce.ui;

import javax.swing.*;

import com.workforce.services.CredentialService;

public class ChangePasswordFrame extends JFrame {

    JPasswordField oldPass,
            newPass,
            confirmPass;

    JButton changeBtn;

    public ChangePasswordFrame() {

        setTitle("Change Password");

        setSize(350, 300);

        setLayout(null);

        // OLD PASSWORD
        JLabel l1 =
                new JLabel("Old Password");

        l1.setBounds(30, 40, 120, 25);

        add(l1);

        oldPass =
                new JPasswordField();

        oldPass.setBounds(
                160, 40, 140, 25
        );

        add(oldPass);

        // NEW PASSWORD
        JLabel l2 =
                new JLabel("New Password");

        l2.setBounds(30, 90, 120, 25);

        add(l2);

        newPass =
                new JPasswordField();

        newPass.setBounds(
                160, 90, 140, 25
        );

        add(newPass);

        // CONFIRM PASSWORD
        JLabel l3 =
                new JLabel("Confirm Password");

        l3.setBounds(30, 140, 120, 25);

        add(l3);

        confirmPass =
                new JPasswordField();

        confirmPass.setBounds(
                160, 140, 140, 25
        );

        add(confirmPass);

        // BUTTON
        changeBtn =
                new JButton("Change");

        changeBtn.setBounds(
                110, 200, 100, 30
        );

        add(changeBtn);

        // ACTION
        changeBtn.addActionListener(e -> {

            String oldPassword =
                    new String(
                            oldPass.getPassword()
                    );

            String newPassword =
                    new String(
                            newPass.getPassword()
                    );

            String confirmPassword =
                    new String(
                            confirmPass.getPassword()
                    );

            // OLD PASSWORD CHECK
            if (!oldPassword.equals(

                    CredentialService.getPassword()

            )) {

                JOptionPane.showMessageDialog(

                        this,

                        "Old Password Incorrect!"
                );

                return;
            }

            // MATCH CHECK
            if (!newPassword.equals(
                    confirmPassword
            )) {

                JOptionPane.showMessageDialog(

                        this,

                        "Passwords do not match!"
                );

                return;
            }

            // SAVE NEW PASSWORD
            CredentialService.saveCredentials(

                    CredentialService.getUsername(),

                    newPassword
            );

            JOptionPane.showMessageDialog(

                    this,

                    "Password Changed Successfully!"
            );

            dispose();
        });

        setLocationRelativeTo(null);

        setVisible(true);
    }
}
