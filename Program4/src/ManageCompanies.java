import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManageCompanies {
    static Scanner input = new Scanner(System.in);
    private ArrayList<Companies> comList;

    public ManageCompanies() {
        comList = new ArrayList<>();
    }

    // public void addCompany(Companies company) {
    // comList.add(company);
    // }

    // public void removeCompany(Companies company) {
    // comList.remove(company);
    // }

    // public ArrayList<Companies> getCompanies() {
    // return comList;
    // }

    public void readHotelsFormText(String filePath) throws Exception {
        // Path p1 = Paths.get("src/Data/HOTEL.txt");
        Path p1 = Paths.get(filePath);
        if (!Files.exists(p1)) {
            System.out.println("File not found: " + filePath);
            return;
        }

        List<String> lines = Files.readAllLines(p1);
        for (int i = 0; i < lines.size(); i++) {
            String[] cut = lines.get(i).split("\t");
            int id = Integer.parseInt(cut[0]);
            String name = cut[1];
            String address = cut[2];
            String email = cut[3];
            String phone = cut[4];
            String website = cut[5];

            Companies company = new Companies(id, name, address, email, phone, website);
            comList.add(company);
        }
    }

    public void showCompanies() {
        Boolean tocom = false;
        String control = "-99";
        while (!control.equals("Q")) {
            System.out.println("========== Companies ========== ");
            // แสดงหัวตาราง
            System.out.printf("%-5s %-25s %-40s %-30s %-25s %-30s%n", "#", "Company Name", "Address", "Email", "Phone",
                    "Website");
            for (int i = 0; i < comList.size(); i++) {
                System.out.printf(
                        "%-5d %-25s %-40s %-30s %-25s %-30s%n",
                        i + 1,
                        comList.get(i).getName(),
                        comList.get(i).getAddress(),
                        comList.get(i).getEmail(),
                        comList.get(i).getPhone(),
                        comList.get(i).getWebsite());
            }

            System.out.print("Select (1-10) or Q to Exit : ");
            control = input.next();

            // ตรวจสอบค่าที่ผู้ใช้ป้อนก่อนทำการแปลง
            if (control.equals("Q")) {
                // ถ้าเป็น "Q" ให้ break ออกจาก loop
                break;
            }
            try {
                int companyID = Integer.parseInt(control) - 1;
                String name = comList.get(companyID).getName();
                ManageHotel manageHotel = new ManageHotel();
                manageHotel.readHotelsFormText("src/Data/HOTEL.txt");
                manageHotel.showHotelByComID(companyID, name);
            } catch (Exception e) {
                System.out.println("Error");
            }
        }
    }
}