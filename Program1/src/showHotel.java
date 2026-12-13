import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class showHotel {
    public static void showHotel() throws Exception {
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Double> price = new ArrayList<>();
        ArrayList<String> Facilities = new ArrayList<>();
        ArrayList<Double> rating = new ArrayList<>();

        Path p1 = Paths.get("src\\HOTEL.txt");
        // Read the file and populate the ArrayLists
        List<String> lines = Files.readAllLines(p1);
        for (int i = 0; i < lines.size(); i++) {
            String[] cut = lines.get(i).split(",");
            name.add(cut[1]);
            String priceStr = cut[3];
            String clenStr = priceStr.replace("฿", "");
            price.add(Double.parseDouble(clenStr));
            Facilities.add(cut[4]);
            String ratingStr = cut[5];
            String cleanRatingStr = ratingStr.replace("⭐", "");
            rating.add(Double.parseDouble(cleanRatingStr));
        }
        System.out.print("#\tName\t\tPrice/Day\tFacilities\t\t\tRating");
        for (int j = 0; j < lines.size(); j++) {
            System.out.print(j + 1 + "\t");
            System.out.print(name.get(j) + "\t");
            System.out.print(price.get(j) + "\t");
            System.out.print(Facilities.get(j) + "\t");
            System.out.print(rating.get(j) + "\n");
        }
    }
}
