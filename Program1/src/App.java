import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int control;
        while (true) {
            System.out.print("Display#1 | Menu\r\n" + //
                    "===== THEAW THAI STORE =====\r\n" + //
                    "1. Show Hotels\r\n" + //
                    "2. Exit\r\n" + //
                    "============================\r\n" + //
                    "Select (1-2) :");
            control = input.nextInt();
            if (control == 1) {
                showHotel.showHotel();
            } else if (control == 2) {
                exitProgaram.exitProgaram();
            } else {
                System.out.println("Error");
            }
        }
    }

}
