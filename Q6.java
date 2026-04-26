import javax.swing.*;
import java.util.Scanner;

public class Q6 {
        static void main(){
            Scanner scan  = new Scanner(System.in);

            System.out.println("Enter width:");
            int W = scan.nextInt();

            System.out.println("Enter height:");
            int H = scan.nextInt();

            System.out.println("Enter the title:");
            String title =scan.next();// space eken passe dewal next() valin ganne na ekata meka use karanna puluwan nextLine()


            JFrame myWindow = new JFrame();
            myWindow.setSize(W,H);
            myWindow.setTitle(title);
            myWindow.setVisible(true);




        }
}
