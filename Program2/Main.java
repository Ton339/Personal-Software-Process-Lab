import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int control;
        while (true) {
            System.out.println("===== THEAW THAI STORE =====");
            System.out.print("1. Show Company\n" + "2. Exit\n" + "============================\n" + "Select (1-2) : ");
            control = input.nextInt();
            if (control == 1) {
                showCompanies.showCompanies();
            }else if (control == 2) {
                exitProgram.exitProgram();
            }else {
                System.out.println("Error");
                
            }
        }
    }
}
