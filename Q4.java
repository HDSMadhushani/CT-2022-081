import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

public class Q4 {
    static void main() {
        Date today = new Date();
        SimpleDateFormat simpleDateFormat =new SimpleDateFormat("dd MMM yyyy");
        System.out.println(simpleDateFormat.format(today));
    }
}
