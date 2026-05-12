package com.workforce.services;

import java.io.FileWriter;

public class LogService {

    public static void addLog(String text) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "activity_log.txt",
                            true
                    );

            fw.write(text + "\n");

            fw.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
