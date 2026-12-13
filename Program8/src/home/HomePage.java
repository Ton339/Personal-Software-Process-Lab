/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class represents the Home Page shown    */
/* after a successful login. It displays user   */
/* information (name, masked email, phone, and  */
/* remaining vouchers) and provides menu        */
/* options to view companies or logout.         */
/************************************************/

package home;

import java.util.Scanner;
import page.Page;
import user.User;

public class HomePage {
    public static Page displayPage(User userInfo) throws Exception {
        Scanner input = new Scanner(System.in);
        String control;
        while (true) {
            System.out.println("===== THEAW THAI STORE =====");
            /*
             * --------------------------
             * แสดงชื่อผู้ใช้
             * - ใช้ตัวอักษรแรกของชื่อจริง
             * - แล้วต่อด้วยนามสกุลเต็ม
             * เช่น Sithachad Krachaisri → "S. Krachaisri"
             * --------------------------
             */
            System.out.print("Hello, " + userInfo.getFirstName().charAt(0) + ". " + userInfo.getLastName());
            System.out.println(" ( " + showRegion(userInfo.getPassword().substring(9)) + " ) ");
            /*
             * --------------------------
             * แสดงอีเมลแบบซ่อนบางส่วน
             * - Split อีเมลออกเป็น 2 ส่วน: username และ domain
             * - username: เก็บ 2 ตัวแรกไว้ ที่เหลือแทนด้วย '*'
             * - domain: เก็บ 3 ตัวแรกไว้ ที่เหลือแทนด้วย '*'
             * เช่น: "chatchai@gmail.com"
             * → "ch****@gma***"
             * --------------------------
             */
            String[] email = userInfo.getEmail().split("@");

            String emailHead = email[0].substring(0, 2); // เก็บ 2 ตัวแรก
            String emailSen = "";
            for (int i = 0; i < email[0].length() - 2; i++) {
                emailSen += "*"; // แทนที่ตัวที่เหลือด้วย *
            }

            String emailLastHead = email[1].substring(0, 3); // เก็บ 3 ตัวแรกของ domain
            String emailLastSen = "";
            for (int i = 0; i < email[1].length() - 2; i++) {
                emailLastSen += "*"; // ที่เหลือแทนด้วย *
            }

            System.out.println("Email : " + emailHead + emailSen + "@" + emailLastHead + emailLastSen);

            /*
             * --------------------------
             * แสดงเบอร์โทรศัพท์
             * - แบ่งเป็นรูปแบบ XXX-XXX-XXXX
             * เช่น 0921543254 → 092-154-3254
             * --------------------------
             */
            String userPhone = userInfo.getPhone();
            System.out.println(
                    "Phone : " + userPhone.substring(0, 3) + "-" + userPhone.substring(3, 6) + "-"
                            + userPhone.substring(6));

            // แสดงจำนวน voucher ที่เหลือ
            System.out.println("You have " + userInfo.getVouncher() + " Vouncher remaining ");

            System.out.print("============================\r\n"
                    + "1. Show Company\r\n"
                    + "2. Book Hotel\r\n"
                    + "3. Logout\r\n"
                    + "============================\nSelect (1-3) : ");
            control = input.next();
            try {
                int controlNum = Integer.parseInt(control);
                if (controlNum == 1) {
                    return Page.COMPANIES; // นำทางไปยังหน้าแสดงบริษัท
                } else if (controlNum == 2) {
                    return Page.BOOKING;
                } else if (controlNum == 3) {
                    return Page.INDEX;
                } else {
                    System.out.println("Error: " + controlNum + " is not a valid input.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + control + " is not a valid input.");
            }
        }
    }

    public static String showRegion(String num) {
        switch (num) {
            case "0":
                return "Northern";
            case "1":
                return "Northeastern";
            case "2":
                return "Central";
            case "3":
                return "Eastern";
            case "4":
                return "Western";
            case "5":
                return "Southern";
            default:
                return "Unknown Region";
        }
    }

}
