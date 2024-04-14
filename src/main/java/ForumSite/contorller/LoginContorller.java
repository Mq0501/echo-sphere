package ForumSite.contorller;

import ForumSite.pojo.User;
import ForumSite.service.Login;
import com.mysql.cj.result.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpOutputMessage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;
import java.lang.ref.ReferenceQueue;
import java.util.Calendar;
import java.util.Objects;

@Controller
public class LoginContorller {
    @Autowired
    private Login login;

    /**
     * 捕获 获取验证码 的请求
     * @param email 邮箱
     * @param session session对象
     */
    @RequestMapping("/Login/sendConfirmCode")
    public void sendConfirmCode(String email, HttpSession session, Model model){
        if(session.getAttribute("currentTime") == null){ //还没有发送验证码
            String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
            //向session域中放入验证码
            //0 ： 验证码发送失败    不等于 0 ：验证码发送成功
            session.setAttribute("realConfirmCode",confirmCode);
            //向session域中放入分钟，时间，设置时间为有效时间  1 分钟
            Calendar time1 = Calendar.getInstance();
            int time2 = time1.get(Calendar.MINUTE);
            session.setAttribute("currentTime",time2);
            model.addAttribute("email",email);
            model.addAttribute("submitPath","/Login/loginAndRegister");
        } else {
            int t = (int)session.getAttribute("currentTime");
            Calendar time3 = Calendar.getInstance();
            int time4 = time3.get(Calendar.MINUTE);
            if(time4 - t > 1){  //第一次发送的验证码超时了
                String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
                //向session域中放入验证码
                //0 ： 验证码发送失败    不等于 0 ：验证码发送成功
                session.setAttribute("realConfirmCode",confirmCode);
                //向session域中放入分钟，时间，设置时间为有效时间  1 分钟
                Calendar time1 = Calendar.getInstance();
                int time2 = time1.get(Calendar.MINUTE);
                session.setAttribute("currentTime",time2);
                model.addAttribute("email",email);
                model.addAttribute("submitPath","/Login/loginAndRegister");
            } else {  //第一次发送的验证码没有超时了
                //TODO 不发送验证码
                model.addAttribute("email",email);
            }
        }
    }

    /**
     * 捕获 登录并验证验证码是否正确 的请求
     * @param readUserConfirmCode 获取验证码
     * @param session 获取session对象
     */
    @RequestMapping("/Login/loginAndRegister")
    public String login(String email,String readUserConfirmCode,HttpSession session){
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("currentTime")!=null){
            int currentTime = (int)session.getAttribute("currentTime");
            //获取当前的时间
            Calendar time = Calendar.getInstance();
            int Time = time.get(Calendar.MINUTE);
            if((Time-currentTime) <= 1 && realConfirmCode.equals(readUserConfirmCode)){
                //验证码输入的验证码正确
                //试图从数据库中获取邮件信息
                User userByEmail = login.getUserByEmail(email);
                if(userByEmail != null){
                    //TODO 该用户已经登陆过 ----》 直接进入首页
                } else {
                    //TODO 该用户是 新用户
                }
            } else {
                //TODO 输入的验证码错误
            }
        }
        return "Login";  //没有点击发送验证码，直接提交
    }

    /**
     * 处理 新建用户的请求
     * @param email 用户的邮箱
     * @param nickname 用户的昵称
     * @param password 用户的密码
     */
    @RequestMapping("/Login/setPasswordEmailAndNickname")
    public void setPasswordEmailAndNickname(String email,String nickname,String password){
        if(nickname != null && password != null && nickname.length() >= 3 && nickname.length() <= 10
                && password.length() >= 6 && password.length() <= 10){
            User user = new User();
            user.setEmail(email);
            user.setNickname(nickname);
            user.setPassword(password);
            int rows = login.addNewUser(user);
            if(rows !=0 ){
                //TODO 添加用户成功
            } else {
                //TODO 添加用户失败
            }
        } else {
            //TODO 密码或昵称的长度不对
        }

    }

    /**
     * 处理 忘记密码 获取验证码的请求
     * @param email 邮箱
     * @param session 用于储存验证码
     */
    @RequestMapping("/Login/getForgetPasswordConfirmCqde")
    public void getForgetPasswordConfirmCqde(String email,HttpSession session){
       if(login.getUserByEmail(email) != null){  //该用户已经登陆过
           //返送验证码,获取到真正的验证码
           String forgetPasswordConfirmCqde = login.sendEmail(email);
           //向session域中放入验证码
           //0 ： 验证码发送失败    不等于 0 ：验证码发送成功
           session.setAttribute("forgetPasswordConfirmCqde",forgetPasswordConfirmCqde);
           //向session域中放入分钟，时间，设置时间为有效时间  1 分钟
           Calendar time1 = Calendar.getInstance();
           int time2 = time1.get(Calendar.MINUTE);
           session.setAttribute("currentTime2",time2);
       } else {
           //TODO 该用户还未登录
       }
    }

    /**
     * 用于 检验忘记密码的验证码 是否正确
     * @param conformCode 输入的验证码
     * @param session 获取真正的验证码
     */
    @RequestMapping("/Login/isTrueConfirmCode")
    public void isTrueConfirmCode(String conformCode, HttpSession session){
        String  forgetPasswordConfirmCqde = (String) session.getAttribute("forgetPasswordConfirmCqde");
        int  currentTime2 = (int) session.getAttribute("currentTime2");
        //获取当前时间
        Calendar time = Calendar.getInstance();
        int Time = time.get(Calendar.MINUTE);
        if((Time-currentTime2) <= 1 && forgetPasswordConfirmCqde.equals(conformCode)){
            //TODO 验证码正确，跳到重置密码的页面
        } else {
            //TODO 验证码错误
        }
    }

    /**
     * 处理 修改密码 的请求
     * @param email 邮箱
     * @param password1 密码
     * @param password2 确认密码
     */
    @RequestMapping("/Login/overwritePassword")
    public void overwritePassword(String email,String password1,String password2){
        if(null != password1 && null != password2 && password1.length() >= 6 && password1.length() <= 10) {
            if (password1.equals(password2)) {
                //两次密码相同,更改密码
                int rows = login.updatePasswordByEmail(email, password1);
                if(rows != 0){
                    //TODO 密码更改成功
                } else {
                    //TODO 密码更改失败
                }
            } else {
                //TODO 两次密码不相同
            }
        } else {
            //TODO 两次秘密都不能为空
        }
    }

    /**
     * 处理利用邮箱和密码进行登录的请求
     * @param email 邮箱
     * @param password 密码
     */
    @RequestMapping("/Login/loginByEmailAndPassword")
    public void loginByEmailAndPassword(String email,String password){
        boolean isExistence = login.selectUserByEmailAndPassword(email, password);
        if(isExistence){
            //TODO 账号或密码都正确
        } else {
            //TODO 账号或密码错误
        }
    }
}
