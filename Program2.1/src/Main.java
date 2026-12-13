import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        String control;
        while (true) {
            System.out.println("===== THEAW THAI STORE =====");
            System.out.print("1. Show Company\n" + "2. Exit\n" + "============================\n" + "Select (1-2) : ");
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
                    exitProgram.exitProgram();
                } else {
                    System.out.println("Error: " + controlNum + " is not a valid input.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + control + " is not a valid input.");
            }
        }
    }
}
