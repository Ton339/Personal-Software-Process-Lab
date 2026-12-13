/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class represents the Index Page (main  */
/* menu) of the application. It provides       */
/* options for users to login or exit the      */
/* program and returns the corresponding Page  */
/* enum based on user input.                    */
/************************************************/

package index;

import java.util.Scanner;

import page.Page;

public class IndexPage {
    public static Page displayPage() {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("===== THEAW THAI STORE =====\r\n"
                    + //
                    "1.Login\r\n"
                    + //
                    "2.Company Registration\r\n"
                    + //
                    "3.Edit Company Registration\r\n"
                    + //
                    "4.Exit\r\n"
                    + //
                    "============================\nSelect (1-4) : ");

            String control = input.next();
            try {
                int controlNum = Integer.parseInt(control);
                if (controlNum == 1) {
                    // Call the login page method
                    return Page.LOGIN;
                } else if (controlNum == 2) {
                    // Call the company registration page method
                    return Page.COMPANY_REGISTRATION;
                } else if (controlNum == 3) {
                    // Call the exit program method
                    return Page.COMPANY_EDIT;
                } else if (controlNum == 4) {
                    // Call the exit program method
                    return Page.EXIT;
                } else {
                    System.out.println("Error: " + controlNum + " is not a valid input.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + control + " is not a valid input.");
            }
        }
    }
}
