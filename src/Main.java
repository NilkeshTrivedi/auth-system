import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();

        while(true){
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter Username : ");
                    String rUser = sc.nextLine();
                    System.out.println("Enter Password: ");
                    String rpass = sc.nextLine();
                    authService.register(rUser, rpass);
                    break;

                case 2:
                    System.out.println("Enter username: ");
                    String lUser = sc.nextLine();
                    System.out.println("Enter password: ");
                    String lPass = sc.nextLine();
                    authService.login(lUser, lPass);
                    break;

                case 3:
                    System.out.println("Exiting");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }

        }
    }
}