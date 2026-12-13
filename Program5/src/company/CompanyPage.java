/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class provides the company selection    */
/* page. It displays a list of companies        */
/* retrieved from ManageCompanies and allows    */
/* the user to select one by entering its       */
/* index number or press Q to exit.             */
/************************************************/

package company;

import java.util.Scanner;

public class CompanyPage {

    /**
     * ฟังก์ชัน render() ใช้สำหรับแสดงหน้าเลือกบริษัท
     * - ดึงข้อมูลบริษัททั้งหมดจาก ManageCompanies
     * - แสดงในรูปแบบตาราง
     * - ให้ผู้ใช้เลือกบริษัทตามลำดับที่ หรือกด Q เพื่อออก
     * @return Companies ที่ผู้ใช้เลือก หรือ null ถ้าเลือก Q
     */
    public static Companies render() throws Exception {
        Scanner input = new Scanner(System.in); // Scanner สำหรับรับค่าจากผู้ใช้
        String control = ""; // ตัวแปรเก็บค่าที่ผู้ใช้พิมพ์เข้ามา

        while (true) { // loop จนกว่าจะเลือกถูกต้องหรือกด Q
            System.out.println("===== COMPANIES =====");

            // ดึงรายชื่อบริษัททั้งหมด
            Companies[] comList = ManageCompanies.getCompaniesList();

            // พิมพ์หัวตาราง
            System.out.printf("%-5s %-25s %-40s %-30s %-25s %-30s%n",
                    "#", "Company Name", "Address", "Email", "Phone", "Website");

            // วนลูปแสดงข้อมูลบริษัทแต่ละตัว
            for (int i = 0; i < comList.length; i++) {
                System.out.printf("%-5d %-25s %-40s %-30s %-25s %-30s%n",
                        i + 1,                     // ลำดับ (เริ่มที่ 1)
                        comList[i].getName(),      // ชื่อบริษัท
                        comList[i].getAddress(),   // ที่อยู่
                        comList[i].getEmail(),     // อีเมล
                        comList[i].getPhone(),     // เบอร์โทรศัพท์
                        comList[i].getWebsite());  // เว็บไซต์
            }

            System.out.println("=====================");

            // ให้ผู้ใช้เลือกบริษัทตามลำดับ หรือกด Q เพื่อออก
            System.out.print("Select (1-" + comList.length + ") or Q to Exit : ");
            control = input.next();

            // ถ้าเลือก Q หรือ q → ออกจากหน้าเลือกบริษัท
            if (control.equalsIgnoreCase("Q")) {
                return null; // กลับไปยัง caller โดยไม่เลือกบริษัท
            }

            try {
                // แปลงค่าที่พิมพ์มาเป็นตัวเลข index
                // หมายเหตุ: ลำดับแสดงเป็น 1-based แต่ array เป็น 0-based
                return comList[Integer.parseInt(control) - 1];
            } catch (Exception e) {
                // ถ้าผู้ใช้ใส่ค่าที่ไม่ถูกต้อง (เช่น เลือกเกิน, ไม่ใช่ตัวเลข)
                System.out.println("Error: " + control + " is not a valid input.");
            }
        }
    }
}
