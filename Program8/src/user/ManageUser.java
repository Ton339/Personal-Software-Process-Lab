/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* Description:                                 */
/*   This class is responsible for managing     */
/*   user data in the system. It reads user      */
/*   information from the USER.txt file and     */
/*   converts each line into a User object.     */
/*   It also provides a method to retrieve all  */
/*   users or find a specific user by email.    */
/*                                              */
/*   The class ensures proper file handling,    */
/*   data validation, and structured conversion */
/*   of raw text data into usable User objects. */
/************************************************/

package user; // ระบุว่าไฟล์นี้อยู่ในแพ็กเกจ user

import java.nio.file.Files; // ใช้สำหรับตรวจสอบและอ่านไฟล์
import java.nio.file.Path; // ใช้แทนที่อยู่ของไฟล์
import java.nio.file.Paths; // ใช้สร้างวัตถุ Path จากสตริง
import java.util.List; // ใช้เก็บข้อมูลแบบลิสต์ (รายการบรรทัดในไฟล์)

public class ManageUser { // คลาสสำหรับจัดการข้อมูลผู้ใช้ทั้งหมด

    // เมธอดอ่านข้อมูลผู้ใช้จากไฟล์ USER.txt แล้วคืนค่าเป็นอาร์เรย์ของ User
    public static User[] readUserFormText() throws Exception {
        Path p1 = Paths.get(util.FilePath.USER_FILE); // กำหนด path ของไฟล์ผู้ใช้
        if (!Files.exists(p1)) { // ตรวจสอบว่าไฟล์มีอยู่จริงหรือไม่
            System.out.println("File " + util.FilePath.USER_FILE + " not found"); // ถ้าไม่มีไฟล์ให้แสดงข้อความแจ้งเตือน
            return null; // คืนค่า null เพื่อบอกว่าไม่มีข้อมูล
        }

        List<String> lines = Files.readAllLines(p1); // อ่านข้อมูลทุกบรรทัดจากไฟล์ USER.txt
        User[] users = new User[lines.size()]; // สร้างอาร์เรย์สำหรับเก็บออบเจกต์ User ตามจำนวนบรรทัดที่อ่านได้

        for (int i = 0; i < lines.size(); i++) { // วนลูปตามจำนวนบรรทัดในไฟล์
            String[] cut = lines.get(i).split("\t"); // แยกข้อมูลในแต่ละบรรทัดด้วยเครื่องหมายแท็บ (\t)
            String id = (cut[0]); // แปลงค่าช่องแรกเป็นเลขประจำตัวผู้ใช้ (int)
            String firstname = cut[1]; // ช่องที่ 2 คือชื่อจริง
            String lastname = cut[2]; // ช่องที่ 3 คือ นามสกุล
            String email = cut[3]; // ช่องที่ 4 คือ อีเมล
            String password = cut[4]; // ช่องที่ 5 คือ รหัสผ่าน
            String card = cut[5]; // ช่องที่ 6 คือ หมายเลขบัตรประชาชน
            String phone = cut[6]; // ช่องที่ 7 คือ หมายเลขโทรศัพท์
            String vouncher = cut[7]; // ช่องที่ 8 คือ รหัสส่วนลดหรือคูปอง

            // สร้างออบเจกต์ User จากข้อมูลแต่ละบรรทัด
            User user = new User(id, firstname, lastname, email, password, card, phone, vouncher);

            users[i] = user; // เก็บออบเจกต์ User ลงในอาร์เรย์ตามลำดับ
        }
        return users; // คืนค่าอาร์เรย์ของผู้ใช้ทั้งหมดกลับไป
    }

    // เมธอดค้นหาผู้ใช้จากอีเมล
    public static User getUserByEmail(String email) throws Exception {
        User[] userList = readUserFormText(); // อ่านข้อมูลผู้ใช้ทั้งหมดจากไฟล์
        for (int i = 0; i < userList.length; i++) { // วนลูปตรวจสอบผู้ใช้ทีละคน
            String cEmail = userList[i].getEmail(); // ดึงค่าอีเมลของผู้ใช้ในลูป
            if (cEmail.equals(email)) { // ถ้าอีเมลตรงกับที่ค้นหา
                return userList[i]; // คืนค่าออบเจกต์ User นั้นกลับไป
            }
        }
        return null; // ถ้าไม่พบอีเมลที่ตรงกัน คืนค่า null
    }
}
