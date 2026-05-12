package UserAuthenticator;

public class User {

    private String username;
    private String password;
    private String email;
    private String privileges = "user";
    private String phone;
    private String passkey;

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        // TODO write code to ensure password length is above 8 characters and requires
        // special characters
        // TODO password hashing
        this.password = password;
    }

    public void setUsername(String username) {
        // TODO add option to login using username or email
        this.username = username;
    }

    // TODO create passkey method logic
    public void setPasskey(String passkey) {
        // TODO password confirmation, Passkey setup

        // TODO create alternate login using passkey instead of password
        this.passkey = passkey;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public String getPrivliges() {
        return privileges;
    }

    public String getProfile() {
        return this.username + this.email + this.password + this.privileges + this.phone + this.passkey;
    }

    public void resetPassword(String newPassword) {
        // TODO add verification mechanism for resetting of password - like confirmation
        // via email
        if (this.password == newPassword) {
            System.out.println("New password cannot be the same as current password");
        } else {
            setPassword(newPassword);
        }
    }

    public void changePrivileges(String privileges) {
        // TODO ensure that only an admin user is changing privliges
        this.privileges = privileges;
    }
}

class AdminUser extends User {
    String privileges = "admin";

}