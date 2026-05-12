package com.workforce.services;

import java.io.*;

public class CredentialService {

    // GET USERNAME
    public static String getUsername() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "credentials.txt"
                            )
                    );

            String username =
                    br.readLine();

            br.close();

            return username;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return "";
    }

    // GET PASSWORD
    public static String getPassword() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "credentials.txt"
                            )
                    );

            br.readLine();

            String password =
                    br.readLine();

            br.close();

            return password;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return "";
    }

    // SAVE NEW CREDENTIALS
    public static void saveCredentials(

            String username,

            String password

    ) {

        try {

            FileWriter fw =
                    new FileWriter(
                            "credentials.txt"
                    );

            fw.write(username + "\n");

            fw.write(password);

            fw.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
