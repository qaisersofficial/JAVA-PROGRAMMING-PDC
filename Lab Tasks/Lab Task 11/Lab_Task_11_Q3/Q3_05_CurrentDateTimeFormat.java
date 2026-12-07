import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Q3_05_CurrentDateTimeFormat {
    public static void main(String[] args) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss.SSS");
        System.out.println("Now: " + LocalDateTime.now().format(format));
    }
}
