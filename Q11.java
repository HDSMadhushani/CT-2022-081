import java.util.Scanner;

public class Q11 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your first name:");
        String fname = scanner.next();

        System.out.println("Enter your second name:");
        String midname = scanner.next();

         System.out.println("Enter your last name");
         String lname =scanner.next();

      System.out.println(lname+","+fname+midname.substring(0,1));

    }
}
