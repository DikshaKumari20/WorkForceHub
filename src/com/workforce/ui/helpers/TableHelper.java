package com.workforce.ui.helpers;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TableHelper {

    public static JTable createTable(

            DefaultTableModel model,

            JFrame frame

    ) {

        JTable table =
                new JTable(model);

        JScrollPane sp =
                new JScrollPane(table);

        sp.setBounds(20, 20, 590, 230);

        frame.add(sp);

        return table;
    }
}
