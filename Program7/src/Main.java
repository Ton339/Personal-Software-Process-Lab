
/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* คลาสนี้เป็นคลาสหลักของโปรแกรม (Main Class) */
/* ใช้สำหรับควบคุมการทำงานของระบบทั้งหมด     */
/* โดยใช้ตัวแปร Page เพื่อสลับหน้าจอ (Page Navigation) */
/* และเก็บข้อมูลผู้ใช้และบริษัทที่ล็อกอินอยู่ */
/* ระบบจะทำงานในลูปหลักจนกว่าผู้ใช้จะเลือกออกจากโปรแกรม */
/************************************************/

import page.Page; // import enum Page สำหรับควบคุมหน้าปัจจุบันของระบบ
import util.ExitProgram; // import คลาส ExitProgram สำหรับออกจากระบบ
import company.Companies; // import คลาส Companies เพื่อเก็บข้อมูลบริษัท
import user.User; // import คลาส User เพื่อเก็บข้อมูลผู้ใช้ปัจจุบัน

public class Main { // คลาสหลักของโปรแกรม
    private static User currentUser = null; // เก็บข้อมูลของผู้ใช้ที่ล็อกอินอยู่
    private static Companies currentCompany = null; // เก็บข้อมูลของบริษัทที่เลือกอยู่

    public static void main(String[] args) throws Exception { // เมธอดหลักของโปรแกรม
        Page currentPage = Page.INDEX; // เริ่มต้นโปรแกรมที่หน้า INDEX (หน้าแรกของระบบ)

        while (true) { // ลูปหลักของโปรแกรม ทำงานต่อเนื่องจนกว่าจะออกจากระบบ
            switch (currentPage) { // ตรวจสอบหน้าปัจจุบันและเรียกหน้าที่ตรงกัน

                case INDEX: // หน้าหลัก (หน้าเริ่มต้น)
                    currentPage = index.IndexPage.render(); // แสดงหน้า INDEX แล้วคืนค่าหน้าถัดไป
                    break;

                case LOGIN: // หน้าล็อกอิน
                    currentUser = login.LoginPage.render(); // เรียกหน้า LOGIN เพื่อให้ผู้ใช้เข้าสู่ระบบ
                    currentPage = Page.HOME; // เมื่อล็อกอินสำเร็จ ให้เปลี่ยนไปหน้า HOME
                    break;

                case HOME: // หน้าแรกหลังล็อกอิน
                    currentPage = home.HomePage.render(currentUser); // แสดงหน้า HOME โดยส่งข้อมูลผู้ใช้ปัจจุบันไปด้วย
                    break;

                case COMPANIES: // หน้าแสดงรายชื่อบริษัท
                    currentCompany = company.CompanyPage.render(); // ให้ผู้ใช้เลือกบริษัทจากหน้า CompanyPage
                    if (currentCompany == null) { // ถ้าไม่มีการเลือกบริษัท
                        currentPage = Page.INDEX; // กลับไปหน้า HOME
                    } else {
                        currentPage = Page.HOTELS; // ถ้ามีการเลือกบริษัท → ไปหน้า HOTELS
                    }
                    break;

                case COMPANY_REGISTRATION: // หน้าสำหรับลงทะเบียนบริษัทใหม่
                    currentPage = company.CompanyRegistrationPage.render(); // แสดงหน้า Company Registration
                    break;
                case COMPANY_EDIT: // หน้าสำหรับแก้ไขข้อมูลบริษัท
                    currentCompany = company.CompanyPage.render(); // ให้ผู้ใช้เลือกบริษัทจากหน้า CompanyPage
                    if (currentCompany == null) { // ถ้าไม่มีการเลือกบริษัท
                        currentPage = Page.INDEX; // กลับไปหน้า HOME
                    } else {
                        currentPage = company.CompanyEditPage.render(currentCompany.getId(), currentCompany); // แสดงหน้าแก้ไขข้อมูลบริษัท
                    }
                    break;
                case HOTELS: // หน้ารายละเอียดโรงแรมของบริษัทที่เลือกไไห
                    currentPage = hotel.HotelPage.render(currentCompany); // แสดงหน้าโรงแรม โดยส่งบริษัทปัจจุบันไป
                    break;

                case EXIT: // เมื่อผู้ใช้เลือกออกจากระบบ
                    ExitProgram.exitProgram(); // เรียกเมธอดออกจากโปรแกรม
                    break;

                default: // กรณีไม่ตรงกับหน้าใด ๆ (เพื่อความปลอดภัย)
                    currentPage = Page.INDEX; // กลับไปหน้า INDEX
                    break;
            }
        }
    }
}
