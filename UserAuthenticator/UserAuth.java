package UserAuthenticator;

import java.util.Scanner;

public class UserAuth {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = scan.nextLine();
        System.out.print("Enter password: ");// TODO write code to hide and show password later
        String password = scan.nextLine();
        scan.close();
        createUser(email, password);
        loginUser(email, password);

    }

    public static void createUser(String email, String password) {
        // TODO check for existing user with same username
        User userID = new User();
        userID.setEmail(email);
        userID.setPassword(password);

        System.out.println(userID.getProfile());
    }

    public static void loginUser(String email, String password) {
        // TODO check user exists and log user in
        // TODO Add check to see if user has entered email or username, and whether user
        // has entered password or passkey - program would need to read in existing
        // users to do this
        System.out.println("User successfully logged in");
    }

}