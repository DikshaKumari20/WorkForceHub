package com.workforce.services;

import javax.swing.table.DefaultTableModel;
import java.io.FileWriter;

public class ExportService {

    public static void exportData(
            DefaultTableModel model
    ) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "C:\\Users\\Hp\\Desktop\\employees.txt"
                    );

            for (int i = 0;
                 i < model.getRowCount();
                 i++) {

                fw.write(

                        model.getValueAt(i, 0) + " | " +

                                model.getValueAt(i, 1) + " | " +

                                model.getValueAt(i, 2) + " | " +

                                model.getValueAt(i, 3) + "\n"
                );
            }

            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
