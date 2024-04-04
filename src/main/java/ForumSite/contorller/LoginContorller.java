package ForumSite.contorller;

import ForumSite.pojo.User;
import ForumSite.service.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.mail.*;
import javax.servlet.http.HttpSession;

@Controller
public class LoginContorller {
    @Autowired
    private Login login;

    /*
    * 用于捕获按下“发送验证码”的请求
    * */
    @RequestMapping("/sendConfirmCode")
    public void sendConfirmCode(String email, HttpSession s){
        String confirmCode = login.sendEmail(email);
        if(!confirmCode.equals("0")){
            //验证码发送成功
        } else {
            //验证码发送失败
        }
    }

    /*
    * 当用户按下登录 | 注册按钮时
    * */
    @RequestMapping("/login")
    public void login(String email,String readUserConfirmCode,HttpSession session){
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        if(readUserConfirmCode.equals(realConfirmCode)){
            //验证码输入的验证码正确
            //试图从数据库中通过邮件获取用户的信息
            User userByEmail = login.getUserByEmail(email);
            if(userByEmail != null){
                //用户的信息可以查到，用户已经注册过
            } else {
                //用户没有注册过,跳到注册页面
            }
        } else {
            //输入的验证码错误
        }
    }
}
