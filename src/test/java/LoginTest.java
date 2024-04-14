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

        /*
         * @ResponseBody使方法的返回值为jason对象
         * Map集合 和 自定义的类 返回的是对象 ，键值对
         * list集合返回的是数组
         * String 返回在 responseText但是中文乱码
         *
         * 前端：
         *    console.log(data.responseText) 类型：字符串
         * */
    }
}
