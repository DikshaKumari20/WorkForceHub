package com.workforce;

import javax.swing.SwingUtilities;

import com.workforce.ui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new LoginFrame();

        });
    }
}