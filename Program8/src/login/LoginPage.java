/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class handles the login page of the     */
/* application. It prompts the user for email, */
/* password, and the last 4 digits of their ID */
/* card, verifies the credentials using         */
/* ManageLogin, and returns the corresponding  */
/* User object upon successful authentication.  */
/************************************************/

package login;

import java.util.Scanner;

import user.User;
import user.ManageUser;

public class LoginPage {

    /**
     * ฟังก์ชัน render() จะแสดงหน้า Login
     * - ให้ผู้ใช้กรอก email, password, และเลขบัตรประชาชน 4 ตัวท้าย
     * - ตรวจสอบความถูกต้องผ่าน ManageLogin
     * - ถ้าถูกต้อง return User object
     * - ถ้าผิดครบ 3 ครั้งจะปิดโปรแกรม
     */
    public static User displayPage() throws Exception {
        Scanner input = new Scanner(System.in); // ใช้ Scanner รับค่าจากผู้ใช้
        int count = 0; // ตัวนับจำนวนครั้งที่ login ผิด

        // วนลูปจนกว่าจะ login สำเร็จหรือผิดครบ 3 ครั้ง
        while (true) {
            if (count == 3) {
                // ถ้าผิดครบ 3 ครั้ง
                System.out.println("Attempt exceed, Please try again later.");
                System.exit(0); // ปิดโปรแกรม
            }

            // แสดงหัวข้อ login
            System.out.println("===== THEAW THAI STORE =====");
            String inputEmail, inputPassword, inputIdLast4;

            /**
             * ส่วนนี้คือ input ปกติ (ปิดไว้เพื่อ bypass)
             * 
             * 
             */
            System.out.print("Email : ");
            inputEmail = input.nextLine();
            System.out.print("Password : ");
            inputPassword = input.nextLine();
            System.out.print("Enter last 4 digits of your ID card : ");
            inputIdLast4 = input.nextLine();

            // bypass สำหรับการทดสอบ (ไม่ต้องพิมพ์เอง)
            // inputEmail = "chokchak11@gmail.com";
            // inputPassword = "092311";
            // inputIdLast4 = "4312";
            // System.out.println("bypass for test");
            System.out.println("============================");

            // เรียกตรวจสอบข้อมูล login ผ่าน ManageLogin
            boolean isPass = ManageLogin.checkLogin(inputEmail, inputPassword, inputIdLast4);

            if (isPass) {
                // ถ้า login สำเร็จ
                System.out.println("Login Successful");
                return ManageUser.getUserByEmail(inputEmail);
                // คืนค่า User object ที่ตรงกับ email ที่ใช้ login
            } else {
                // ถ้า login ไม่สำเร็จ
                count++; // เพิ่มจำนวนครั้งที่ผิด
                System.out.println("Error : Invalid Email, Password, or Last 4 Digit. (" + count + ")");
            }
        }
    }
}