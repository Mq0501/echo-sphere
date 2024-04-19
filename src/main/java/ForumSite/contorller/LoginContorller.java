package ForumSite.contorller;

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
@Api(tags = "用户登录和注册API")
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
    @ApiOperation(value = "登录并验证验证码是否正确的请求")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "用户输入的验证码",name = "readUserConfirmCode",required = true)
    })
    @GetMapping ("/Login/loginAndRegister")
    public String login(String email, String readUserConfirmCode, @ApiIgnore("session")HttpSession session, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response) {
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("minute")!=null){
            if(!(login.checkOneMinuteTime(session)) && realConfirmCode.equals(readUserConfirmCode) && !realConfirmCode.equals("0")){
                //验证码输入的验证码正确  说明 邮箱没问题但不知道有没有该用户试图从数据库中获取邮件信息
                User userByEmail = login.getUserByEmail(email);
                if(userByEmail != null){
                    // 该用户已经登陆过 ----》 直接进入首页
                    session.setAttribute("userId",userByEmail.getId());
                    session.setAttribute("email",userByEmail.getEmail());
                    return "homePage";
                } else {
                    // 该用户是 新用户
                    model.addAttribute("email",email);

                    return "SetNewUserPassword";
                }
            } else {
                model.addAttribute("checkCode","验证码错误");
                model.addAttribute("color2","#ff6c93");
                model.addAttribute("boxShadow2","0px 0px 3px 1px pink");
                model.addAttribute("border2","solid 1px #ff6cae");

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
    @ApiOperation(value = "设置用户的邮箱和密码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码(必须包含数字，字母6-10位)",name = "password",required = true)
    })
    @GetMapping("/Login/setPasswordAndEmail")
    public String setPasswordAndEmail(String email,String password,@ApiIgnore("model")Model model,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response){
        if(!Objects.equals(password, "") &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,10}$") &&
                !Objects.equals(email, "") &&
                email.matches("^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+\\.([a-zA-Z0-9_-])+$") &&
                login.emailTest(email)) {
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            int rows = login.addNewUser(user);
            if (rows != 0) {
                //TODO 添加用户成功
//                User userMassage = login.getUserByEmail(email);
//                session.setAttribute("userId",userMassage.getId());
//                session.setAttribute("email",email);
                return "SetNewUserMassage";
            } else {
                //TODO 添加用户失败
                model.addAttribute("boxShadow", "0px 0px 3px 1px pink");

                return "SetNewUserPassword";
            }
        } else {
            //TODO 密码或邮箱不对
            model.addAttribute("boxshadow","0px 0px 3px 1px pink");
            model.addAttribute("border","solid 1px #ff6cae");
            model.addAttribute("error","密码格式错误");
            model.addAttribute("email",email);

            return "SetNewUserPassword";

        }
    }

    /**
     * 接收用户的 更改 或 设置 昵称和性别的请求
     * @param email 邮箱
     * @param nickname 昵称
     * @param sex 性别
     */
    @ApiOperation(value = "接收用户的修改和设置昵称和性别")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "昵称",name = "nickname",required = true),
            @ApiImplicitParam(value = "性别",name = "sex",required = true)
    })
    @GetMapping("/Login/setUserNicknameAndSex")
    public void setUserNicknameAndSex(String email,String nickname,String sex,@ApiIgnore("response")HttpServletResponse response){
        if(login.setUserMassage(nickname,sex,email) != 0){
            //TODO 设置用户的昵称和性别成功

        } else {
            //TODO 设置失败

        }
        response.setStatus(200);
    }

    /**
     * 处理 修改密码 的请求
     * @param email 邮箱
     * @param password 密码
     */
    @ApiOperation(value = "修改密码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码",name = "password",required = true)
    })
    @GetMapping("/Login/overwritePassword")
    public void overwritePassword(String email,String password,@ApiIgnore("response")HttpServletResponse response){
        if(email != null && password != null){
            int i = login.updatePasswordByEmail(email, password);
            if(i > 0){
                // TODO 修改成功

            } else {  //i <= 0
                // TODO 修改失败

            }
        }
        response.setStatus(200);
    }

    /**
     * 处理利用邮箱和密码进行登录的请求
     * @param email 邮箱
     * @param password 密码
     */
    @ApiOperation(value = "用户使用邮箱和密码登录")
    @GetMapping ("/Login/loginByEmailAndPassword")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码",name = "password",required = true)
    })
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
                    model.addAttribute("#dadada","#dadada");
                    model.addAttribute("none","none");
                    model.addAttribute("block","block");
                    model.addAttribute("height","68%");
                    model.addAttribute("black","black");
                    model.addAttribute("boxShadow3","0px 0px 3px 1px pink");
                    model.addAttribute("border3","solid 1px #ff6cae");
                    model.addAttribute("passwordrightemail","邮箱未注册");
                    model.addAttribute("email",email);


                    return "Login";
                } else {
                    //密码错误  userByEmail != null
                    model.addAttribute("#dadada","#dadada");
                    model.addAttribute("none","none");
                    model.addAttribute("block","block");
                    model.addAttribute("height","68%");
                    model.addAttribute("black","black");
                    model.addAttribute("boxShadow4","0px 0px 3px 1px pink");
                    model.addAttribute("border4","solid 1px #ff6cae");
                    model.addAttribute("passwordcorerightemail","用户密码错误");


                    return "Login";
                }
            }
        } else {
            model.addAttribute("color","#ff6cae");
            model.addAttribute("classList","#ronblur");
            model.addAttribute("boxShadow","0px 0px 3px 1px pink");
            model.addAttribute("border","solid 1px #ff6cae");
            return "Login";
        }

    }
}
