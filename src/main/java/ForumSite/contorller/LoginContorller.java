package ForumSite.contorller;

import ForumSite.Util.ResponUtil;
import ForumSite.pojo.User;
import ForumSite.service.LoginService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.nio.channels.ReadPendingException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Controller
@Api(tags = "登录注册",description = " ")
public class LoginContorller {
    @Autowired
    private LoginService login;

    /**
     * 捕获 获取验证码 的请求
     * @param email 邮箱
     * @param session session对象
     */
    @ApiOperation("获取验证码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true)
    })
    @GetMapping ("/Login/sendConfirmCode")
    public void sendConfirmCode(String email,@ApiIgnore("session") HttpSession session, @ApiIgnore("response")HttpServletResponse response){
        if(session.getAttribute("minute") == null && !Objects.equals(email, "")){ //还没有发送验证码
            String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
            //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
            session.setAttribute("realConfirmCode",confirmCode);
            login.setOneMinuteLimit(session);
        } else if(session.getAttribute("minute") != null && !Objects.equals(email, "")){
            if(login.checkOneMinuteTime(session)){  //第一次发送的验证码超时了 要在册发送验证码
                String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
                //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
                session.setAttribute("realConfirmCode",confirmCode);
                login.setOneMinuteLimit(session);
            }
        }
        response.setStatus(200);
    }

    /**
     * 捕获 登录并验证验证码是否正确 的请求
     * @param readUserConfirmCode 获取验证码
     * @param session 获取session对象
     */
    @ApiOperation(value = "检验验证码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "用户输入的验证码",name = "readUserConfirmCode",required = true)
    })
    @PostMapping ("/Login/loginAndRegister")
    public String login(String email, String readUserConfirmCode, String isForgetPassword,@ApiIgnore("session")HttpSession session, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response) {
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("minute")!=null){
            if(!(login.checkOneMinuteTime(session)) && realConfirmCode.equals(readUserConfirmCode) && !realConfirmCode.equals("0")){
                //验证码输入的验证码正确  说明 邮箱没问题但不知道有没有该用户试图从数据库中获取邮件信息
                User userByEmail = login.getUserByEmail(email);
                if(userByEmail != null){
                    if("true".equals(isForgetPassword)){  //老用户 忘记密码
                        model.addAttribute("R",ResponUtil.OK);
                        session.setAttribute("email",email);
                        return "FindPassword";
                    }
                    // 该用户已经登陆过 ----》 直接进入首页
                    session.setAttribute("userId",userByEmail.getId());
                    session.setAttribute("email",userByEmail.getEmail());
                    return "homePage";
                } else {
                    // 新用户 忘记密码
                    if("true".equals(isForgetPassword)){
                        model.addAttribute("L",ResponUtil.OK);
                        model.addAttribute("core","用户未注册，请返回注册");

                        return "Login";
                    }
                    // 登录该用户是 新用户
                    model.addAttribute("email",email);
                    session.setAttribute("email",email);
                    return "SetNewUserPassword";
                }
            } else {
                //忘记密码 验证码错误
                if("true".equals(isForgetPassword)){
                    model.addAttribute("L",ResponUtil.OK);
                    model.addAttribute("core","验证码错误");
                    //false
                    return "FindPassword";
                }
                //登录验证码错误
                login.getCSS(model,0);
                model.addAttribute("email",email);
                return "Login";
            }
        } else {
            return "Login";
        }
    }

    /**
     * 处理 新建用户的请求 注册邮箱和密码
     * @param email 用户的邮箱
     * @param password 用户的密码
     */
    @ApiOperation(value = "设置邮箱和密码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码(必须包含数字，字母6-10位)",name = "password",required = true)
    })
    @PostMapping("/Login/setPasswordAndEmail")
    public String setPasswordAndEmail(String email,String password,@ApiIgnore("model")Model model,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response){
        if(!Objects.equals(password, "") &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,10}$") &&
                !Objects.equals(email, "") &&
                email.matches("^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+\\.([a-zA-Z0-9_-])+$")) {
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            int rows = login.addNewUser(user);
            if (rows != 0) {
                //TODO 添加用户成功
                return "SetNewUserMassage";
            } else {
                //TODO 添加用户失败
                model.addAttribute("boxShadow", "0px 0px 3px 1px pink");
                return "SetNewUserPassword";
            }
        } else {
            //TODO 密码或邮箱不对
            login.getCSS(model,1);
            model.addAttribute("email",email);
            return "SetNewUserPassword";

        }
    }

    /**
     * 接收用户的 更改 或 设置 昵称和性别的请求
     * @param nickname 昵称
     * @param sex 性别
     */
    @ApiOperation(value = "修改和设置昵称和性别")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "昵称",name = "nickname",required = true),
            @ApiImplicitParam(value = "性别",name = "sex",required = true)
    })
    @GetMapping("/Login/setUserNicknameAndSex")
    public String setUserNicknameAndSex(String nickname,String sex,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        String email = (String) session.getAttribute("email");
        if(login.setUserMassage(nickname,sex,email) != 0){
            //TODO 设置用户的昵称和性别成功
            model.addAttribute("R", ResponUtil.OK);  // true
            return "homePage";
        } else {
            //TODO 设置失败
            model.addAttribute("R", ResponUtil.ERROR);  // false
            return "SetNewUserMassage";


        }
    }

    /**
     * 处理 修改密码 的请求
     * @param password 密码
     */
    @ApiOperation(value = "修改密码")
    @ApiImplicitParam(value = "密码",name = "password",required = true)
    @PostMapping("/Login/overwritePassword")
        public String overwritePassword(String password,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response){
        String email = (String)session.getAttribute("email");
        if(email != null && password != null){
            int i = login.updatePasswordByEmail(email, password);
            if(i > 0){
                // TODO 修改成功
                return "Login";
            } else {  //i <= 0
                // TODO 修改失败
                return "FindPassword";
            }
        }
        response.setStatus(200);
        return "FindPassword";
    }

    /**
     * 处理利用邮箱和密码进行登录的请求
     * @param email 邮箱
     * @param password 密码
     */
    @ApiOperation(value = "邮箱+密码登录")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码",name = "password",required = true)
    })
    @PostMapping ("/Login/loginByEmailAndPassword")
    public String loginByEmailAndPassword(String email,String password,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("session") HttpSession session){
        if(email != null && password != null && !email.isEmpty() && !password.isEmpty()) {
            boolean isExistence = login.selectUserByEmailAndPassword(email, password);
            User userMassage = login.getUserByEmail(email);
            if (isExistence) {
                //账号或密码都正确
                response.setStatus(HttpServletResponse.SC_OK);
                session.setAttribute("userId", userMassage.getId());
                session.setAttribute("email", email);
                return "homePage";
            } else {
                //账号或密码错误
                if (userMassage == null) { //账号错误
                    login.getCSS(model,2);
                    model.addAttribute("email",email);
                    return "Login";
                } else {
                    login.getCSS(model,3);
                    //密码错误  userByEmail != null
                    return "Login";
                }
            }
        } else {
            login.getCSS(model,4);
            return "Login";
        }
    }

    @ApiOperation("跳转找回密码页面")
    @GetMapping("/Login/FindPasswordHTML")
    public String FindPasswordHTML( @ApiIgnore("model") Model model){



        return "FindPassword";
    }
}
