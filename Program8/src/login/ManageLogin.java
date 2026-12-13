/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/* This class handles login verification. It    */
/* checks a user's email, password, and the     */
/* last 4 digits of their ID card against the   */
/* stored data in ManageUser and returns true   */
/* if the credentials are valid, false otherwise.*/
/************************************************/

package login; // ระบุว่าไฟล์นี้อยู่ในแพ็กเกจ login

// import คลาส User และ ManageUser จากแพ็กเกจ user
import user.User;
import user.ManageUser;

public class ManageLogin { // คลาส ManageLogin สำหรับจัดการตรวจสอบการเข้าสู่ระบบ

    // เมธอด checkLogin ใช้ตรวจสอบว่าข้อมูลล็อกอินที่ผู้ใช้กรอกถูกต้องหรือไม่
    public static boolean checkLogin(String inputEmail, String inputPassword, String inputIdLast4) throws Exception {

        // เรียกใช้ ManageUser เพื่อค้นหาผู้ใช้ตามอีเมลที่ป้อนเข้ามา
        User user = ManageUser.getUserByEmail(inputEmail);

        // ถ้าไม่พบผู้ใช้ในระบบ (คืนค่า null) ให้ส่งกลับ false
        if (user == null) {
            return false;
        }

        // ดึงเลข 4 หลักท้ายของบัตรประชาชนจากข้อมูลในระบบ
        // โดย substring(9, 13) หมายถึงตัดจากตัวที่ 9 ถึงตัวที่ 12 (รวมทั้งหมด 4 ตัว)
        String dbLastFourDigits = user.getCard().substring(9, 13);

        // ดึงรหัสผ่านจากข้อมูลผู้ใช้ โดยเลือกเฉพาะ 6 ตัวแรก
        String dbPassword = user.getPassword().substring(0, 6);

        // ดึงอีเมลของผู้ใช้จากฐานข้อมูล
        String dbEmail = user.getEmail();

        // ตรวจสอบว่าอีเมลที่กรอกตรงกับในระบบหรือไม่
        if (!(dbEmail.equals(inputEmail))) {
            return false; // ถ้าไม่ตรงให้คืนค่า false
        }

        // ตรวจสอบว่ารหัสผ่านที่กรอกตรงกับในระบบหรือไม่
        if (!(dbPassword.equals(inputPassword))) {
            return false; // ถ้าไม่ตรงให้คืนค่า false
        }

        // ตรวจสอบว่าเลข 4 ตัวท้ายของบัตรประชาชนตรงกับที่กรอกหรือไม่
        if (!(dbLastFourDigits.equals(inputIdLast4))) {
            return false; // ถ้าไม่ตรงให้คืนค่า false
        }

        // ถ้าผ่านการตรวจสอบทั้งหมด แสดงว่าข้อมูลถูกต้อง
        return true;
    }
}
