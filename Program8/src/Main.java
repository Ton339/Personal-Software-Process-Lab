
/************************************************/
/* Program Assignment: THEAW THAI STORE #8      */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/*   This is the main entry point of the        */
/*   THEAW THAI STORE system. It manages        */
/*   program flow and navigation between        */
/*   different pages such as login, home,       */
/*   company management, hotel display, and     */
/*   booking. The system runs continuously in   */
/*   a loop until the user chooses to exit.     */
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
        String substring = "hello";
        String out = substring.substring(0, 2);
        System.out.println(out); // he
        while (true) { // ลูปหลักของโปรแกรม ทำงานต่อเนื่องจนกว่าจะออกจากระบบ
            switch (currentPage) { // ตรวจสอบหน้าปัจจุบันและเรียกหน้าที่ตรงกัน

                case INDEX: // หน้าหลัก (หน้าเริ่มต้น)
                    currentPage = index.IndexPage.displayPage(); // แสดงหน้า INDEX แล้วคืนค่าหน้าถัดไป
                    break;

                case LOGIN: // หน้าล็อกอิน
                    currentUser = login.LoginPage.displayPage(); // เรียกหน้า LOGIN เพื่อให้ผู้ใช้เข้าสู่ระบบ
                    currentPage = Page.HOME; // เมื่อล็อกอินสำเร็จ ให้เปลี่ยนไปหน้า HOME
                    break;

                case HOME: // หน้าแรกหลังล็อกอิน
                    currentPage = home.HomePage.displayPage(currentUser); // แสดงหน้า HOME
                                                                          // โดยส่งข้อมูลผู้ใช้ปัจจุบันไปด้วย
                    break;

                case COMPANIES: // หน้าแสดงรายชื่อบริษัท
                    currentCompany = company.CompanyPage.displayPage(); // ให้ผู้ใช้เลือกบริษัทจากหน้า CompanyPage
                    if (currentCompany == null) { // ถ้าไม่มีการเลือกบริษัท
                        currentPage = Page.INDEX; // กลับไปหน้า HOME
                    } else {
                        currentPage = Page.HOTELS; // ถ้ามีการเลือกบริษัท → ไปหน้า HOTELS
                    }
                    break;
                case BOOKING: // หน้าสำหรับจองโรงแรม
                    currentPage = booking.BookingPage.displayPage(currentUser); // แสดงหน้า BookingPage
                    // โดยส่งข้อมูลผู้ใช้ปัจจุบันไปด้วย
                    break;
                case COMPANY_REGISTRATION: // หน้าสำหรับลงทะเบียนบริษัทใหม่
                    currentPage = company.CompanyRegistrationPage.displayPage(); // แสดงหน้า Company Registration
                    break;
                case COMPANY_EDIT: // หน้าสำหรับแก้ไขข้อมูลบริษัท
                    currentCompany = company.CompanyPage.displayPage(); // ให้ผู้ใช้เลือกบริษัทจากหน้า CompanyPage
                    if (currentCompany == null) { // ถ้าไม่มีการเลือกบริษัท
                        currentPage = Page.INDEX; // กลับไปหน้า HOME
                    } else {
                        currentPage = company.CompanyEditPage.displayPage(currentCompany.getId(), currentCompany); // แสดงหน้าแก้ไขข้อมูลบริษัท
                    }
                    break;
                case HOTELS: // หน้ารายละเอียดโรงแรมของบริษัทที่เลือก
                    currentPage = hotel.HotelPage.displayPage(currentCompany); // แสดงหน้าโรงแรม โดยส่งบริษัทปัจจุบันไป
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
