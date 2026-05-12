package com.workforce.ui.helpers;

import javax.swing.*;

public class ButtonHelper {

    public static JButton createButton(

            String text,

            int x,

            int y,

            int w,

            int h,

            JFrame frame

    ) {

        JButton btn =
                new JButton(text);

        btn.setBounds(x, y, w, h);

        frame.add(btn);

        return btn;
    }
}
