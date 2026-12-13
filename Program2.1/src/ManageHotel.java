import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManageHotel {
    // ประกาศ Scanner แบบ static
    static Scanner input = new Scanner(System.in);
    private ArrayList<Hotel> hotelList;

    public ManageHotel() {
        hotelList = new ArrayList<>();
    }

    // public void addHotel(Hotel hotel) {
    // hotels.add(hotel);
    // }

    // public void removeHotel(Hotel hotel) {
    // hotels.remove(hotel);
    // }

    // public ArrayList<Hotel> getHotels() {
    // return hotels;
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
            int companyID = Integer.parseInt(cut[2]);
            double price = Double.parseDouble(cut[3].replace("฿", ""));
            String facilities = cut[4];
            double rating = Double.parseDouble(cut[5]);

            Hotel hotel = new Hotel(id, name, companyID, price, facilities, rating);
            hotelList.add(hotel);
        }
    }

    public void showHotel() {
        System.out.println("========== Hotels ========== ");
        // แสดงหัวตาราง
        System.out.printf("%-5s %-25s %-15s %-35s %-6s%n", "#", "Name", "Price/Day", "Facilities", "Rating");
        for (int i = 0; i < hotelList.size(); i++) {
            System.out.printf(
                    "%-5d %-25s %-15.2f %-35s %-6.2f%n",
                    i + 1,
                    hotelList.get(i).getName(),
                    hotelList.get(i).getPrice(),
                    hotelList.get(i).getFacilities(),
                    hotelList.get(i).getRating());
        }
        System.out.println("===============================");
    }

    public void showHotelByComID(int companyID, String cname) {
        while (true) {
            System.out.println("========== " + cname + " ========== ");
            // แสดงหัวตาราง
            System.out.printf("%-5s %-25s %-15s %-35s %-6s%n", "#", "Name", "Price/Day(฿)", "Facilities", "Rating");
            int count = 1;
            for (int i = 0; i < hotelList.size(); i++) {
                if (hotelList.get(i).getCompanyID() == companyID) {
                    System.out.printf(
                            "%-5d %-25s %-15.2f %-35s %-6.2f%n",
                            count,
                            hotelList.get(i).getName(),
                            hotelList.get(i).getPrice(),
                            hotelList.get(i).getFacilities(),
                            hotelList.get(i).getRating());
                    count++;
                }
            }
            System.out.println("===============================");
            System.out.print("Enter T to Change Currency or  Q to Return : ");
            String control = "-99";
            control = input.nextLine();
            if (control.equals("Q")) {
                return;
            } else if (control.equals("T")) {
                while (true) {
                    System.out.println("========== " + cname + " ========== ");
                    // แสดงหัวตาราง
                    System.out.printf("%-5s %-25s %-15s %-35s %-6s%n", "#", "Name", "Price/Day($)", "Facilities",
                            "Rating");
                    int count2 = 1;
                    for (int i = 0; i < hotelList.size(); i++) {
                        if (hotelList.get(i).getCompanyID() == companyID) {
                            System.out.printf(
                                    "%-5d %-25s %-15.2f %-35s %-6.2f%n",
                                    count2,
                                    hotelList.get(i).getName(),
                                    hotelList.get(i).getPrice() / 33,
                                    hotelList.get(i).getFacilities(),
                                    hotelList.get(i).getRating());
                            count2++;
                        }
                    }
                    System.out.println("===============================");
                    System.out.print("Enter T to Change Currency or  Q to Return : ");
                    control = "-99";
                    control = input.nextLine();
                    if (control.equals("Q")) {
                        return;
                    } else if (control.equals("T")) {
                        break;
                    } else {
                        System.out.println("Error");
                    }
                }
            } else {
                System.out.println("Error");
            }
        }
    }
}