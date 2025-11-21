package lizziepoe;

import java.util.Scanner;

public class Registration {
    private String name;
    private String surname;
    private String username;
    private String password;
    private String cellphone_number;

    public void userInput() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Hi, please enter your name:");
        name = scan.nextLine();

        System.out.println("Hi, please enter your surname:");
        surname = scan.nextLine();

        // Username
        do {
            System.out.println("Enter username (must contain _ and be at most 5 characters):");
            username = scan.nextLine();
        } while (!checkUsername(username));

        // Password
        do {
            System.out.println("Enter password (min 8 characters, uppercase, number, special char.):");
            password = scan.nextLine();
        } while (!checkPassword(password));

        // Cellphone number
        do {
            System.out.println("Enter phone number with +27 and 9 digits (e.g., +27812345678):");
            cellphone_number = scan.nextLine();
        } while (!checkPhoneNumber(cellphone_number));

        System.out.println("Registration completed successfully!");
    }

    public boolean checkUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured.");
            return true;
        } else {
            System.out.println("Username is not correctly formatted.");
            return false;
        }
    }

    public boolean checkPassword(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialCharacter = password.matches(".*[!@#$%^&*()\\-_=+{}\\[\\]:;\"'<>,.?/\\\\|].*");

        if (hasMinLength && hasDigit && hasUppercase && hasSpecialCharacter) {
            System.out.println("Password successfully captured.");
            return true;
        } else {
            System.out.println("Password does not meet the requirements.");
            return false;
        }
    }

    public boolean checkPhoneNumber(String phoneNumber) {
        boolean startsWithPlus27 = phoneNumber.startsWith("+27");
        boolean hasCorrectLength = phoneNumber.length() == 12;
        boolean isAllDigits = phoneNumber.substring(3).matches("\\d{9}");

        if (startsWithPlus27 && hasCorrectLength && isAllDigits) {
            System.out.println("Cellphone number successfully captured.");
            return true;
        } else {
            System.out.println("Invalid cellphone number format.");
            return false;
        }
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
