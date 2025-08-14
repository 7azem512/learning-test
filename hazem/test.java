package hazem;

import java.util.*;
import java.io.*;

class Main {

    public static boolean CodelandUsernameValidation(String username) {
        if (username.length() < 4 || username.length() > 25) {
            return false;
        }

        // Check if it starts with a letter
        char firstChar = username.charAt(0);
        if (!Character.isLetter(firstChar)) {
            return false;
        }

        // Check characters one by one
        for (int i = 0; i < username.length(); i++) {
            char ch = username.charAt(i);
            if (!(Character.isLetterOrDigit(ch) || ch == '_')) {
                return false;
            }
        }

        // Check if it ends with an underscore
        if (username.endsWith("_")) {
            return false;
        }

        return true;

    }

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a username: ");
        String username = scanner.nextLine();

        if (CodelandUsernameValidation(username)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

        scanner.close();
    }

}
