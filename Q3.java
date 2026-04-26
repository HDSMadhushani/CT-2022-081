import java.util.Scanner;

public class Q3 {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first name:");
        String fname =scanner.next();
        System.out.println("Enter middle name:");
        String midnmae =scanner.next();
        System.out.println("Enter your last name");
        String lname =scanner.next();

        System.out.println(fname + midnmae.substring(0,1)+lname);
    }}