package ForumSite.contorller;

import ForumSite.pojo.User;
import ForumSite.service.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;

@Controller
public class LoginContorller {
    @Autowired
    private Login login;

    /**
     * 捕获 获取验证码 的请求
     * @param email 邮箱
     * @param s session对象
     */
    @RequestMapping("/sendConfirmCode")
    public void sendConfirmCode(String email, HttpSession s){
        String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
        if(!confirmCode.equals("0")){
            //验证码发送成功
        } else {
            //验证码发送失败
        }
    }

    /**
     * 捕获 登录 的请求
     * @param readUserConfirmCode 获取验证码
     * @param session 获取session对象
     */
    @RequestMapping("/login")
    public void login(String email,String readUserConfirmCode,HttpSession session){
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        if(readUserConfirmCode.equals(realConfirmCode)){
            //验证码输入的验证码正确
            //试图从数据库中获取邮件信息
            User userByEmail = login.getUserByEmail(email);
            if(userByEmail != null){
                //该用户已经登陆过 ----》 直接进入首页
            } else {
                //该用户是 新用户 跳到 设置密码的页面
            }
        } else {
            //输入的验证码错误
        }
    }

    @RequestMapping("/setPasswordAndNickname")
    public void setPasswordAndNickname(String nickname,String password){

    }
}
