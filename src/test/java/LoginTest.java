import ForumSite.pojo.User;
import ForumSite.service.impl.LoginImpl;
import org.junit.Test;

import javax.xml.crypto.Data;
import java.sql.Time;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Calendar;

public class LoginTest {
    @Test
    public void sixCodeTest(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        String format = now.format(formatter);
        System.out.println(format);
    }
}
