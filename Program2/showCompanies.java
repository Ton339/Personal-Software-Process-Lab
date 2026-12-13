import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class showCompanies {
    public static void showCompanies() throws Exception {
        Scanner input = new Scanner(System.in);
        String control = "-99";
        while (!control.equals("Q")) {
            ArrayList<String> cname = new ArrayList<>();
            ArrayList<String> address = new ArrayList<>();
            ArrayList<String> phone = new ArrayList<>();
            ArrayList<String> email = new ArrayList<>();
            ArrayList<String> web = new ArrayList<>();

            Path p1 = Paths.get("COMPANY.txt");
            List<String> lines = Files.readAllLines(p1);
            for (int i = 0; i < lines.size(); i++) {
                String[] cut = lines.get(i).split("\t");
                cname.add(cut[1]);
                address.add(cut[2]);
                phone.add(cut[3]);
                web.add(cut[4]);
                email.add(cut[5]);
            }

            // Display table headers
            System.out.printf("%-5s %-25s %-40s %-20s %-25s %-30s%n", "#", "Company Name", "Email", "", "Website",
                    "Email");
            for (int i = 0; i < lines.size(); i++) {
                System.out.printf("%-5d %-25s %-40s %-20s %-25s %-30s%n",
                        i + 1,
                        cname.get(i),
                        address.get(i),
                        email.get(i),
                        phone.get(i),
                        web.get(i));
            }

            System.out.print("Select (1-10) or Q to Exit : ");
            control = input.next();

            // ตรวจสอบค่าที่ผู้ใช้ป้อนก่อนทำการแปลง
            if (control.equals("Q")) {
                // ถ้าเป็น "Q" ให้ break ออกจาก loop
                break;
            }
            try {
                int index = Integer.parseInt(control) - 1;
                String name = cname.get(index);
                showHotel.showHotelByCom(index, name);
            } catch (Exception e) {
                System.out.println("Error");
            }

        }
    }
}
