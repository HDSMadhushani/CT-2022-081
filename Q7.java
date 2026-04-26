import javax.swing.*;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;

public class Q7 {
    static void main(String[] args) {
        Date time;
        SimpleDateFormat sdf;
        time =new Date();
        sdf = new SimpleDateFormat("HH:mm:ss:a");
        System.out.println(sdf.format(time));

        JFrame myWindow = new JFrame();
        myWindow.setSize(400,400);
        myWindow.setTitle(sdf.format(time));
        myWindow.setVisible(true);
    }
}
