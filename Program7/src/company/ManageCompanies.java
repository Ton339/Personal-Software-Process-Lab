/************************************************/
/* Program Assignment: THEAW THAI STORE #4.1    */
/* Student ID: 67160454                         */
/* Student Name: SITHACHAD KRACHAISRI           */
/* Date: 21/9/2025                              */
/* This class manages company data. It reads    */
/* company information from COMPANY.txt and     */
/* converts it into an array of Companies.      */
/* Provides methods to retrieve the full        */
/* list of companies for other classes to use.  */
/************************************************/

package company; // อยู่ในแพ็กเกจ company

// import คลาสที่จำเป็นสำหรับการอ่านไฟล์และจัดการข้อมูล
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ManageCompanies {

    // อ่านข้อมูลบริษัทจากไฟล์ข้อความ และคืนค่าเป็น array ของ Companies
    public static Companies[] readCompaniesFormText() throws Exception {
        Path p1 = Paths.get(util.FilePath.COMPANY_FILE); // กำหนด path ของไฟล์ company
        if (!Files.exists(p1)) { // ตรวจสอบว่าไฟล์มีอยู่หรือไม่
            System.out.println("File " + util.FilePath.COMPANY_FILE + " not found");
            return null; // ถ้าไม่มีไฟล์ ให้คืนค่า null
        }

        List<String> lines = Files.readAllLines(p1); // อ่านทุกบรรทัดในไฟล์
        Companies[] companies = new Companies[lines.size()]; // สร้าง array เพื่อเก็บ object บริษัท
        for (int i = 0; i < lines.size(); i++) { // วนลูปอ่านแต่ละบรรทัด
            String[] cut = lines.get(i).split("\t"); // แยกข้อมูลด้วย tab
            int id = Integer.parseInt(cut[0]); // แปลง id เป็นตัวเลข
            String name = cut[1];
            String address = cut[2];
            String email = cut[3];
            String phone = cut[4];
            String website = cut[5];

            // สร้าง object Companies จากข้อมูลที่อ่านได้
            Companies company = new Companies(id, name, address, email, phone, website);
            companies[i] = company; // บันทึกไว้ใน array
        }
        return companies; // คืนค่ารายชื่อบริษัททั้งหมด
    }

    // คืนค่า list ของบริษัททั้งหมด (เรียกใช้ method readCompaniesFormText)
    public static Companies[] getCompaniesList() throws Exception {
        Companies[] comList = readCompaniesFormText();
        return comList;
    }

    // ตรวจสอบความถูกต้องของข้อมูลบริษัทก่อนบันทึก
    public static boolean checkComInfo(String name, String address, String email, String phone, String website) {
        // Name : อย่างน้อย 2 ตัวอักษร
        if (name == null || name.length() < 2) {
            return false;
        }

        // Address : อย่างน้อย 4 ตัวอักษร
        if (address == null || address.length() < 4) {
            return false;
        }

        // Phone : ต้องมี 10 ตัวอักษร และเป็นตัวเลขเท่านั้น
        if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
            return false;
        }

        // Website : อย่างน้อย 2 ตัวอักษร และต้องมีจุด (.)
        if (website == null || website.length() < 2 || !website.contains(".")) {
            return false;
        }

        // Email : อย่างน้อย 2 ตัวอักษร และต้องมี @
        if (email == null || email.length() < 2 || !email.contains("@")) {
            return false;
        }
        return true; // ถ้าผ่านทุกเงื่อนไขให้คืนค่า true
    }

    public static boolean checkComInfoForEdit(String name, String address, String email, String phone, String website) {
        boolean isPass = true;
        // Name : อย่างน้อย 2 ตัวอักษร
        if (name == null || name.length() < 2) {
            if (name.equals("-")) {
                isPass = true;
            } else
                return false;
        }

        // Address : อย่างน้อย 4 ตัวอักษร
        if (address == null || address.length() < 4) {
            if (address.equals("-")) {
                isPass = true;
            } else
                return false;
        }

        // Phone : ต้องมี 10 ตัวอักษร และเป็นตัวเลขเท่านั้น
        if (phone == null || !phone.matches("[0-9\\-]+") || phone.replaceAll("-", "").length() != 10) {
            if (phone.equals("-")) {
                isPass = true;
            } else
                return false;
        }

        // Website : อย่างน้อย 2 ตัวอักษร และต้องมีจุด (.)
        if (website == null || website.length() < 2 || !website.contains(".")) {
            if (website.equals("-")) {
                isPass = true;
            } else
                return false;
        }

        // Email : อย่างน้อย 2 ตัวอักษร และต้องมี @
        if (email == null || email.length() < 2 || !email.contains("@")) {
            if (email.equals("-")) {
                isPass = true;
            } else
                return false;
        }
        return isPass; // ถ้าผ่านทุกเงื่อนไขให้คืนค่า true
    }

    // เพิ่มบริษัทใหม่เข้าไฟล์ COMPANY.txt
    public static void addCompanies(Companies newCompany) throws Exception {
        // อ่านข้อมูลบริษัทเก่าทั้งหมดก่อน
        Companies[] comList = readCompaniesFormText();
        ArrayList<Companies> comLists = new ArrayList<>();
        if (comList != null) {
            for (Companies c : comList) { // แปลง array → ArrayList เพื่อแก้ไขง่าย
                comLists.add(c);
            }
        }

        // กำหนด ID ใหม่ (ถ้าไฟล์ว่างเริ่มที่ 1000, ถ้าไม่ว่างให้ต่อจาก id สุดท้าย)
        int newId = comLists.isEmpty() ? 1000 : comLists.get(comLists.size() - 1).getId() + 1;
        newCompany.setId(newId); // ตั้งค่า id ให้บริษัทใหม่

        // เพิ่มบริษัทใหม่ในรายการ
        comLists.add(newCompany);

        // เขียนข้อมูลกลับลงไฟล์
        writeCompaniesToFile(comLists);
    }

    public static void editCompanies(int index, Companies editCompany) throws Exception {
        Companies[] comList = readCompaniesFormText();
        ArrayList<Companies> comLists = new ArrayList<>();
        if (comList != null) {
            for (Companies c : comList) {
                comLists.add(c);
            }
        }

        if (index >= 0 && index < comLists.size()) {
            Companies target = comLists.get(index);

            if (!editCompany.getName().equals("-"))
                target.setName(editCompany.getName());

            if (!editCompany.getAddress().equals("-"))
                target.setAddress(editCompany.getAddress());

            if (!editCompany.getPhone().equals("-"))
                target.setPhone(editCompany.getPhone());

            if (!editCompany.getWebsite().equals("-"))
                target.setWebsite(editCompany.getWebsite());

            if (!editCompany.getEmail().equals("-"))
                target.setEmail(editCompany.getEmail());
        } else {
            System.out.println("Error: Invalid index " + index);
            return;
        }

        writeCompaniesToFile(comLists);
    }

    // เขียนข้อมูลทั้งหมดกลับเข้า COMPANY.txt
    private static void writeCompaniesToFile(ArrayList<Companies> companies) throws Exception {
        Path p1 = Paths.get(util.FilePath.COMPANY_FILE); // ระบุ path ไฟล์
        if (!Files.exists(p1)) { // ถ้าไม่มีไฟล์ให้แจ้งเตือน
            System.out.println("File " + util.FilePath.COMPANY_FILE + " not found");
            return;
        }

        ArrayList<String> lines = new ArrayList<>(); // สร้าง list สำหรับเก็บข้อมูลเป็นบรรทัด
        for (Companies c : companies) { // วนลูปแต่ละบริษัท
            // รวมข้อมูลแต่ละ field คั่นด้วย tab
            String line = c.getId() + "\t" +
                    c.getName() + "\t" +
                    c.getAddress() + "\t" +
                    c.getEmail() + "\t" +
                    c.getPhone() + "\t" +
                    c.getWebsite();
            lines.add(line); // เพิ่มเข้า list
        }

        Files.write(p1, lines); // เขียนข้อมูลทั้งหมดกลับลงไฟล์
    }
}