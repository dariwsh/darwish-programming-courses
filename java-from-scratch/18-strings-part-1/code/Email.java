// Lesson 14 Part 1 - Split an email into user and domain with indexOf + substring
public class Email {
    public static void main(String[] args) {
        String email = "ahmed@site.com";
        int at = email.indexOf('@');                 // 5
        String user = email.substring(0, at);         // everything before @
        String domain = email.substring(at + 1);      // everything after @ (+ 1 skips the @)
        System.out.println("User: " + user);
        System.out.println("Domain: " + domain);
    }
}
