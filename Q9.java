import java.util.Scanner;

public class Q9 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter sentence:");
        String name = scan.nextLine();
        System.out.println(name.length());
        System.out.println(name.substring(0,1));
        System.out.println(name.substring(name.length()-1));


    }
}
