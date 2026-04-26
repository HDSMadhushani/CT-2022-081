import java.util.Scanner;

public class Q8 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the sentence with(!):");
        String input = scan.nextLine();

        int index =input.indexOf("!");

        String part1 = input.substring(0,index).trim();
        String part2 = input.substring(index+1).trim();

        System.out.println(part1);
        System.out.println(part2);

    }
}