import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Stack;

public class Q5 {
    static void main(){
        Date today = new Date();
        SimpleDateFormat simpleDateFormat =new SimpleDateFormat("EEEE, MMM yyyy");
        System.out.println(simpleDateFormat.format(today));

    }
}
