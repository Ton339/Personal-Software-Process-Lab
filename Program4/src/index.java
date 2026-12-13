
import java.util.Scanner;

public class index {

    public boolean page(String[] user) {
        Scanner input = new Scanner(System.in);
        String control;
        while (true) {
            System.out.println("===== THEAW THAI STORE =====");
            // Hello, C. Suthamvijit //ตัวเเรกของชื่อ . นามสกุล
            System.out.println("Hello, " + user[1].charAt(0) + user[2]);

            // Email : ch****@gm**** //อีเมล2ตัวเเรก เเละ**** จน@gm เเละ****
            String[] email = user[3].split("@");
            String emailHead = email[0].substring(0, 2);
            String emailSen = "";
            for (int i = 0; i < email[0].length() - 2; i++) {
                emailSen += "*";
            }

            String emailLastHead = email[1].substring(0, 3);
            String emailLastSen = "";
            for (int i = 0; i < email[1].length() - 2; i++) {
                emailLastSen += "*";
            }
            System.out.println("Email : " + emailHead + emailSen + "@" + emailLastHead + emailLastSen);

            // Phone : 092-154-3254 ใส่ป็น -
            System.out.println(
                    "Phone : " + user[6].substring(0, 3) + "-" + user[6].substring(3, 6) + "-" + user[6].substring(6));

            // You have 5 Vouncher remaining //ดึงจาก เเถวสุดท้าย
            System.out.println("You have " + user[7] + " Vouncher remaining ");

            System.out.print("============================\r\n"
                    + //
                    "1. Show Company\r\n"
                    + //
                    "2. Logout\r\n"
                    + //
                    "============================\nSelect (1-2) : ");
            control = input.next();
            try {
                int controlNum = Integer.parseInt(control);
                if (controlNum == 1) {
                    ManageCompanies manageCompanies = new ManageCompanies();
                    manageCompanies.readHotelsFormText("src/Data/COMPANY.txt");
                    ManageHotel manageHotels = new ManageHotel();
                    manageHotels.readHotelsFormText("src/Data/HOTEL.txt");
                    manageCompanies.showCompanies();
                } else if (controlNum == 2) {
                    return true; // บอกว่า user กด logout
                } else {
                    System.out.println("Error: " + controlNum + " is not a valid input.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + control + " is not a valid input.");
            }
        }
    }
}
