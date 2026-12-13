
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("===== THEAW THAI STORE =====\r\n"
                    + //
                    "1.Login\r\n"
                    + //
                    "2.Exit\r\n"
                    + //
                    "============================\nSelect (1-2) : ");
            String control = input.next();
            try {
                int controlNum = Integer.parseInt(control);
                if (controlNum == 1) {
                    MangeLogin L1 = new MangeLogin();
                    L1.loginPage();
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
