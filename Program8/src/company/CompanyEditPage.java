/************************************************/
/* Program Assignment: THEAW THAI STORE #8      */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 8/10/2025                              */
/* Description:                                 */
/*    This class provides a page for editing    */
/*    existing company information. It allows   */
/*    the user to input new details, validates  */
/*    them using ManageCompanies, and updates   */
/*    the record if valid.                      */
/*    The system then returns to the INDEX page */
/*    after the editing process is completed.   */
/************************************************/

package company;

import java.util.Scanner;

import page.Page;

public class CompanyEditPage {
    public static Page displayPage(int index, Companies existingCompany) throws Exception {
        System.out.println("======== COMPANY REGISTRATION =========");

        // เตรียม Scanner สำหรับรับ input จากผู้ใช้
        Scanner input = new Scanner(System.in);

        // รับค่าข้อมูลของบริษัทจากผู้ใช้ทีละช่อง
        System.out.print("Name : ");
        String name = input.nextLine(); // ชื่อบริษัท

        System.out.print("Address : ");
        String address = input.nextLine(); // ที่อยู่บริษัท

        System.out.print("Phone : ");
        String phone = input.nextLine(); // เบอร์โทร

        System.out.print("Website : ");
        String website = input.nextLine(); // เว็บไซต์

        System.out.print("Email : ");
        String email = input.nextLine(); // อีเมล

        // ตัวแปรเก็บผลการตรวจสอบข้อมูล
        boolean isPass = false;

        // เรียกใช้ ManageCompanies เพื่อตรวจสอบความถูกต้องของข้อมูล
        isPass = ManageCompanies.checkComInfoForEdit(name, address, email, phone, website);
        Companies editCompanies = new Companies(0, name, address, email, phone, website); // สร้าง object Companies

        // ถ้าผ่านการตรวจสอบ
        if (isPass == true) {
            try {
                // เปลี่ยนค่าข้อมูลใน object Companies ที่มีอยู่แล้ว
                ManageCompanies.editCompanies(index, editCompanies);
                // แจ้งผลลัพธ์ว่าเพิ่มบริษัทสำเร็จ
                System.out.println("Edit Success!");
            } catch (Exception e) {
                // ถ้ามี error เกิดขึ้นตอนเพิ่มบริษัท จะมาที่นี่
                e.printStackTrace();
            }
        } else {
            // ถ้าข้อมูลไม่ผ่านการตรวจสอบ
            System.out.println("Error! Invalid Information.");
        }

        // เมื่อเสร็จแล้ว ให้กลับไปยังหน้า INDEX (เมนูหลัก)
        return Page.INDEX;
    }
}
