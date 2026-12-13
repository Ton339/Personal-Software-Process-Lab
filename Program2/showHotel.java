import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class showHotel {
    public static void showHotel() throws Exception {
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Double> price = new ArrayList<>();
        ArrayList<String> facilitie = new ArrayList<>();
        ArrayList<Double> rating = new ArrayList<>();

        Path p1 = Paths.get("HOTEL.txt");
        List<String> lines = Files.readAllLines(p1);
        for (int i = 0; i < lines.size(); i++) {
            String[] cut = lines.get(i).split("\t");
            name.add(cut[1]);
            String priceStr = cut[3];
            String ClenStr = priceStr.replace("฿", "");
            price.add(Double.parseDouble(ClenStr));
            facilitie.add(cut[4]);
            rating.add(Double.parseDouble(cut[5]));
        }

        System.out.println("========== Hotels ========== ");
        // แสดงหัวตาราง
        System.out.printf("%-5s %-25s %-12s %-35s %-6s%n", "#", "Name", "Price/Day", "Facilities", "Rating");

        for (int j = 0; j < lines.size(); j++) {
            System.out.printf(
                    "%-5d %-25s %-12.2f %-35s %-6.2f%n",
                    j + 1,
                    name.get(j),
                    price.get(j),
                    facilitie.get(j),
                    rating.get(j));
        }
    }

    public static void showHotelByCom(int index, String cname) throws Exception {
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Double> price = new ArrayList<>();
        ArrayList<String> facilitie = new ArrayList<>();
        ArrayList<Double> rating = new ArrayList<>();

        Path p1 = Paths.get("HOTEL.txt");
        List<String> lines = Files.readAllLines(p1);
        for (int i = 0; i < lines.size(); i++) {
            String[] cut = lines.get(i).split("\t");
            if (!cut[2].equals(String.valueOf(index))) {
                continue; // ถ้าไม่ใช่ index ที่ต้องการ ให้ข้ามไป
            }
            name.add(cut[1]);
            String priceStr = cut[3];
            String ClenStr = priceStr.replace("฿", "");
            price.add(Double.parseDouble(ClenStr));
            facilitie.add(cut[4]);
            rating.add(Double.parseDouble(cut[5]));
        }
        Scanner input = new Scanner(System.in);
        String control = "-99";
        System.out.println("========== " + cname + " ========== ");
        // แสดงหัวตาราง
        System.out.printf("%-5s %-25s %-12s %-35s %-6s%n", "#", "Name", "Price/Day", "Facilities", "Rating");
        for (int j = 0; j < name.size(); j++) {
            System.out.printf(
                    "%-5d %-25s %-12.2f %-35s %-6.2f%n",
                    j + 1,
                    name.get(j),
                    price.get(j),
                    facilitie.get(j),
                    rating.get(j));
        }
        System.out.println("====================================");
        while (true) {
            System.out.print("Enter Q to Return : ");
            control = input.nextLine();
            if (control.equals("Q")) {
                break;
            } else {
                System.out.println("Error");
            }
        }
    }

}
