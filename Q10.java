import java.util.Scanner;

public class Q10 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter odd length word:");
        String word = scan.nextLine();

        int length = word.length();

        if (length % 2 != 0) {  // check odd length
            int middleIndex = length / 2;
            char middleChar = word.charAt(middleIndex);

            System.out.println("Middle character: " + middleChar);
        } else {
            System.out.println("Please enter a word with odd length");
        }



    }
}
