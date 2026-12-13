
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MangeLogin {

    static Scanner input = new Scanner(System.in);
    private ArrayList<Uesr> userList;

    public MangeLogin() {
        userList = new ArrayList<>();
    }

    public void readHotelsFormText(String filePath) throws Exception {
        // Path p1 = Paths.get("src/Data/USER.txt");
        Path p1 = Paths.get(filePath);
        if (!Files.exists(p1)) {
            System.out.println("File not found: " + filePath);
            return;
        }
        List<String> lines = Files.readAllLines(p1);
        for (int i = 0; i < lines.size(); i++) {
            String[] cut = lines.get(i).split("\t");
            String id = cut[0];
            String firstname = cut[1];
            String lastname = cut[2];
            String email = cut[3];
            String password = cut[4];
            String card = cut[5];
            String phone = cut[6];
            String vouncher = cut[7];
            Uesr uesr = new Uesr(id, firstname, lastname, email, password, card, phone, vouncher);
            userList.add(uesr);
        }
    }

    String[] getUser(String email) {
        String[] user = new String[8];
        for (int i = 0; i < userList.size(); i++) {
            String cEmail = userList.get(i).getEmail();
            if (email.equals(cEmail)) {
                user[0] = userList.get(i).getId();
                user[1] = userList.get(i).getFirstname();
                user[2] = userList.get(i).getLastname();
                user[3] = userList.get(i).getEmail();
                user[4] = userList.get(i).getPassword();
                user[5] = userList.get(i).getCard();
                user[6] = userList.get(i).getPhone();
                user[7] = userList.get(i).getVouncher();
                return user;
            }
        }
        user[0] = "-1";
        return user;
    }

    public void loginPage() throws Exception {
        int count = 0;
        while (true) {
            if (count == 3) {
                System.out.println("Attempt exceed, Please try again later.");
                System.exit(0);
            }
            System.out.println("===== THEAW THAI STORE =====");
            String email, pass, id;
            // email = "chokchak11@gmail.com";
            // pass = "092311";
            // id = "4312";
            System.out.print("Email : ");
            email = input.nextLine();
            System.out.print("Password : ");
            pass = input.nextLine();
            System.out.print("Enter last 4 digits of your ID card : ");
            id = input.nextLine();
            System.out.println("============================");
            MangeLogin L1 = new MangeLogin();
            L1.readHotelsFormText("src/Data/USER.txt");
            String[] user = L1.getUser(email);
            if (user[0] == "-1") {
                count++;
                System.out.println("Error : Invalid Email, Password, or Last 4 Digit. ("
                        + count + ")");
            } else {

                boolean isPass = true;
                String LastCard = user[5].substring(9, 13);
                String password = user[4].substring(0, 6);
                String cEmail = user[3];
                if (!(cEmail.equals(email))) {
                    isPass = false;
                }
                if (!(password.equals(pass))) {
                    isPass = false;
                }
                if (!(id.equals(LastCard))) {
                    isPass = false;
                }

                if (isPass) {
                    index i1 = new index();
                    boolean logout = i1.page(user);
                    if (logout) {
                        break; // กลับไป Main
                    }
                } else {
                    count++;
                    System.out.println("Error : Invalid Email, Password, or Last 4 Digit. (" + count + ")");
                }
            }
        }
    }
}
