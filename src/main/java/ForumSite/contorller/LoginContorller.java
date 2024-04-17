package ForumSite.contorller;

import ForumSite.pojo.User;
import ForumSite.service.Login;
import com.google.protobuf.Value;
import com.mysql.cj.result.Row;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpOutputMessage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.rmi.MarshalledObject;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Controller
@Api(value = "LoginContorller",description = "用户实现登录注册",tags = "实现用户登录注册的请求")
public class LoginContorller {
    @Autowired
    private Login login;

    /**
     * 捕获 获取验证码 的请求
     * @param email 邮箱
     * @param session session对象
     */
    @ApiOperation(value = "获取验证码",tags = "sendConfirmCode")
    @RequestMapping("/Login/sendConfirmCode")
    public void sendConfirmCode(String email, HttpSession session, HttpServletResponse response){
        if(session.getAttribute("minute") == null && !Objects.equals(email, "")){ //还没有发送验证码
            String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
            //向session域中放入验证码
            //0 ： 验证码发送失败    不等于 0 ：验证码发送成功
            session.setAttribute("realConfirmCode",confirmCode);
            //向session域中放入分钟，时间，设置时间为有效时间  1 分钟
            Calendar time1 = Calendar.getInstance();
            int minute = time1.get(Calendar.MINUTE);
            int second = time1.get(Calendar.SECOND);
            session.setAttribute("minute",minute);
            session.setAttribute("second",second);
            response.setStatus(HttpServletResponse.SC_OK);
        } else if(session.getAttribute("minute") != null && !Objects.equals(email, "")){
            int t1 = (int)session.getAttribute("minute");
            int t2 = (int)session.getAttribute("second");
            Calendar time3 = Calendar.getInstance();
            int time4 = time3.get(Calendar.MINUTE);
            int time5 = time3.get(Calendar.SECOND);
            if(time4 > t1 && time5 > t2){  //第一次发送的验证码超时了 要在册发送验证码
                String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
                //向session域中放入验证码
                //0 ： 验证码发送失败    不等于 0 ：验证码发送成功
                session.setAttribute("realConfirmCode",confirmCode);
                //向session域中放入分钟，时间，设置时间为有效时间  1 分钟
                Calendar time1 = Calendar.getInstance();
                int minute = time1.get(Calendar.MINUTE);
                int second = time1.get(Calendar.SECOND);
                session.setAttribute("minute",minute);
                session.setAttribute("second",second);
                response.setStatus(HttpServletResponse.SC_OK);
            } else {  //第一次发送的验证码没有超时了
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        }
    }

    /**
     * 捕获 登录并验证验证码是否正确 的请求
     * @param readUserConfirmCode 获取验证码
     * @param session 获取session对象
     */
    @RequestMapping("/Login/loginAndRegister")
    @ResponseBody
    public Map<String,Integer> login(String email,String readUserConfirmCode,HttpSession session,HttpServletResponse response) {
        Map<String,Integer> map = new HashMap();
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("minute")!=null){
            int t1 = (int)session.getAttribute("minute");
            int t2 = (int)session.getAttribute("second");
            Calendar time3 = Calendar.getInstance();
            int time4 = time3.get(Calendar.MINUTE);
            int time5 = time3.get(Calendar.SECOND);
            if(!(time4 > t1 && time5 > t2) && realConfirmCode.equals(readUserConfirmCode) && !realConfirmCode.equals("0")){
                //验证码输入的验证码正确  说明 邮箱没问题但不知道有没有该用户
                //试图从数据库中获取邮件信息
                User userByEmail = login.getUserByEmail(email);
                if(userByEmail != null){
                    // 该用户已经登陆过 ----》 直接进入首页 或  验证码和邮箱都没问题  --- 重置密码;
                    map.put("isNewUser",-1);
                    return map;
                } else {
                    // 该用户是 新用户 或  在忘记密码中说明该用户的邮箱虽然正确但是并没有注册，因此无法改密码
                    response.setStatus(HttpServletResponse.SC_OK);
                    map.put("isNewUser",1);
                    return map;
                }
            } else {
                // 输入的验证码错误
                response.setStatus(HttpServletResponse.SC_OK);
                map.put("isNewUser",0);
                return map;
            }
        }
        return new HashMap();
    }

    /**
     * 处理 新建用户的请求 注册邮箱和密码
     * @param email 用户的邮箱
     * @param password 用户的密码
     */
    @RequestMapping("/Login/setPasswordAndEmail")
    public void setPasswordAndEmail(String email,String password){
        if(!Objects.equals(password, "") &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,10}$") &&
                !Objects.equals(email, "") &&
                email.matches("^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+\\.([a-zA-Z0-9_-])+$") &&
                login.emailTest(email)){
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            int rows = login.addNewUser(user);
            if(rows !=0 ){
                //TODO 添加用户成功
            } else {
                //TODO 添加用户失败
            }
        } else {
            //TODO 密码或邮箱不对
        }
    }

    /**
     * 接收用户的 更改 或 设置 昵称和性别的请求
     * @param email 邮箱
     * @param nickname 昵称
     * @param sex 性别
     */
    @RequestMapping("/Login/setUserNicknameAndSex")
    public void setUserNicknameAndSex(String email,String nickname,String sex){
        if(login.setUserMassage(nickname,sex,email) != 0){
            //TODO 设置用户的昵称和性别成功
        } else {
            //TODO 设置失败
        }
    }

    /**
     * 处理 修改密码 的请求
     * @param email 邮箱
     * @param password 密码
     */
    @RequestMapping("/Login/overwritePassword")
    public void overwritePassword(String email,String password){
        if(email != null && password != null){
            int i = login.updatePasswordByEmail(email, password);
            if(i > 0){
                // TODO 修改成功
            } else {  //i <= 0
                // TODO 修改失败
            }
        }
    }

    /**
     * 处理利用邮箱和密码进行登录的请求
     * @param email 邮箱
     * @param password 密码
     */
    @RequestMapping("/Login/loginByEmailAndPassword")
    @ResponseBody
    public Map<String,Integer> loginByEmailAndPassword(String email,String password,HttpServletResponse response){
        Map<String,Integer> map = new HashMap();
        boolean isExistence = login.selectUserByEmailAndPassword(email, password);
        User userByEmail = login.getUserByEmail(email);
        if(isExistence){
            //账号或密码都正确
            response.setStatus(HttpServletResponse.SC_OK);
            map.put("check",1);
            return map;
        } else {
            //账号或密码错误
            if(userByEmail == null){ //账号错误
                response.setStatus(HttpServletResponse.SC_OK);
                map.put("check",0);
                return map;
            } else {  //密码错误  userByEmail != null
                response.setStatus(HttpServletResponse.SC_OK);
                map.put("check",-1);
                return map;
            }
        }
    }
}
