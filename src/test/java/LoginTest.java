import ForumSite.pojo.User;
import ForumSite.service.impl.LoginImpl;
import org.junit.Test;
public class LoginTest {
    @Test
    public void sixCodeTest(){
        LoginImpl login = new LoginImpl();
        //测试：获取6为随机数，返回验证码 （成功）
        //System.out.println(login.getConfirmCode());

        //测试：邮箱发送邮件，返回验证码 （成功）
        //System.out.println(login.sendEmail("3416177992@qq.com"));


    }
}
