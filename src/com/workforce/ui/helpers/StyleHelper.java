package com.workforce.ui.helpers;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;

public class StyleHelper {

    public static Color backgroundColor() {
        return new Color(18, 24, 38);
    }

    public static Color panelColor() {
        return Color.WHITE;
    }

    public static Font titleFont() {
        return new Font("Arial", Font.BOLD, 28);
    }

    public static Font normalFont() {
        return new Font("Arial", Font.PLAIN, 16);
    }

    public static Font buttonFont() {
        return new Font("Arial", Font.BOLD, 15);
    }

    // INPUT FIELD STYLE
    public static void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(Color.DARK_GRAY);
        field.setCaretColor(Color.BLACK);

        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        field.setUI(new javax.swing.plaf.basic.BasicTextFieldUI() {

            @Override
            protected void paintSafely(Graphics g) {

                JTextComponent comp = getComponent();

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int w = comp.getWidth();
                int h = comp.getHeight();

                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, w, h, 20, 20);

                g2.setColor(new Color(200, 200, 200));
                g2.drawRoundRect(0, 0, w - 1, h - 1, 20, 20);

                g2.dispose();

                super.paintSafely(g);
            }
        });
    }

    // ROUND BUTTON + HOVER
    public static void applyHover(JButton button) {

        Color normalColor = new Color(52, 152, 219);
        Color hoverColor = new Color(41, 128, 185);

        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 15));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {

            @Override
            public void paint(Graphics g, JComponent c) {

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                ButtonModel model = button.getModel();

                if (model.isRollover()) {
                    g2.setColor(hoverColor);
                } else {
                    g2.setColor(normalColor);
                }

                int w = c.getWidth();
                int h = c.getHeight();

                g2.fillRoundRect(0, 0, w, h, 30, 30);

                g2.dispose();

                super.paint(g, c);
            }
        });
    }
}
