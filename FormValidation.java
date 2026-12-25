import java.util.Scanner;

public class FormValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== FORM VALIDATION SYSTEM =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.println("\n===== VALIDATION RESULT =====");

        if (name.matches("[a-zA-Z ]+")) {
            System.out.println("Name: Valid");
        } else {
            System.out.println("Name: Invalid");
        }

        if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Email: Valid");
        } else {
            System.out.println("Email: Invalid");
        }

        if (phone.matches("[0-9]{10}")) {
            System.out.println("Phone: Valid");
        } else {
            System.out.println("Phone: Invalid");
        }

        if (password.length() >= 8) {
            System.out.println("Password: Valid");
        } else {
            System.out.println("Password: Invalid");
        }

        sc.close();
    }
}