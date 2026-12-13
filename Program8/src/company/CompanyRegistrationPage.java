/************************************************/
/* Program Assignment: THEAW THAI STORE #5      */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 24/9/2025                              */
/* Description:                                 */
/* This class manages company data. It reads    */
/* company information from COMPANY.txt and     */
/* converts it into an array of Companies.      */
/* Provides methods to retrieve the full        */
/* list of companies for other classes to use.  */
/************************************************/

package company;

import java.util.Scanner; // ใช้สำหรับรับข้อมูลจากคีย์บอร์ด
import page.Page; // Enum หรือ class ที่เก็บค่าหน้าเพจต่าง ๆ (INDEX, HOME, ...)

public class CompanyRegistrationPage {

    // เมธอด render() คือ entry point ของหน้า "Company Registration"
    public static Page displayPage() {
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
        isPass = ManageCompanies.checkComInfo(name, address, email, phone, website);

        // ถ้าผ่านการตรวจสอบ
        if (isPass == true) {
            try {
                // สร้าง object ใหม่ของ Companies
                // id ใส่ 0 ไว้ก่อน เพราะอาจมีการ generate id อัตโนมัติใน ManageCompanies
                Companies newCompany = new Companies(0, name, address, phone, email, website);

                // ส่งข้อมูลบริษัทใหม่ไปบันทึกที่ ManageCompanies
                ManageCompanies.addCompanies(newCompany);

                // แจ้งผลลัพธ์ว่าเพิ่มบริษัทสำเร็จ
                System.out.println("Success! " + name + " added.");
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
