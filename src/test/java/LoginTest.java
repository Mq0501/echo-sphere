import ForumSite.pojo.User;
import ForumSite.service.impl.LoginImpl;
import org.junit.Test;

import java.util.Calendar;

public class LoginTest {
    @Test
    public void sixCodeTest(){
        LoginImpl login = new LoginImpl();
        //测试：获取6为随机数，返回验证码 （成功）
        //System.out.println(login.getConfirmCode());

        //测试：邮箱发送邮件，返回验证码 （成功）
        //System.out.println(login.sendEmail("3416177992@qq.com"));

        //正则测试
        String s = "AAa124444";
        //六位包含大小写字母和数字的密码
        System.out.println(s.matches(""));

        String ss = "3416177992@qq.com";
        System.out.println(ss.matches(""));

    }
}
