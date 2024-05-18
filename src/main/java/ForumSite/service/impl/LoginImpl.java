package ForumSite.service.impl;

import ForumSite.Util.Encryption;
import ForumSite.Util.ResponUtil;
import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.UserMapper;
import ForumSite.pojo.User;
import ForumSite.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import springfox.documentation.annotations.ApiIgnore;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Calendar;
import java.util.Objects;
import java.util.Properties;
import java.util.Random;

@Service
public class LoginImpl implements LoginService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private FollowAndLikeMapper followAndLikeMapper;

    @Override
    public String getConfirmCode() {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        int i = 4;
        while(i-- != 0){
            code.append(random.nextInt(10));  //生成 0 - 9 的数字
        }
        return code.toString();
    }

    @Override
    public User getUserByEmail(String email) {
        return userMapper.getUserByEmail(email);
    }

    @Override
    public String sendEmail(String email) {
        // 发件人邮箱地址
        String from = "wkldzwq@163.com";
        // 发件人邮箱授权密码
        String password = "FOAPSFOUQBZBYMXN";
        // 邮件主题
        String subject = "验证码";
        String confirmCode = getConfirmCode();
        // 邮件内容 验证码
        String body = "您的验证码为：" + confirmCode;

        // SMTP 服务器地址
        String smtpHost = "smtp.163.com";
        // SMTP 服务器端口号
        String smtpPort = "25";

        // 设置邮件发送的属性
        Properties properties = new Properties();
        properties.setProperty("mail.smtp.host", smtpHost);
        properties.setProperty("mail.smtp.port", smtpPort);
        properties.setProperty("mail.smtp.auth", "true");
        properties.setProperty("mail.smtp.starttls.enable", "true");

        // 创建认证对象
        Authenticator authenticator = new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        };

        // 创建邮件会话
        Session session = Session.getDefaultInstance(properties, authenticator);
        try {
            // 创建邮件消息对象
            MimeMessage message = new MimeMessage(session);
            // 设置发件人
            message.setFrom(new InternetAddress(from));
            // 设置收件人的邮箱
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email));
            // 设置邮件主题
            message.setSubject(subject);
            // 设置邮件内容
            message.setText(body);
            // 发送邮件
            Transport.send(message);
        } catch (MessagingException e) {
            return "0";
        }
        return confirmCode;
    }

    @Override
    public int addNewUser(User user) {
        return userMapper.addUser(user);
    }

    @Override
    public int setUserMassage(String nickname, String sex, String email) {
        return userMapper.addUserMassage(nickname,sex,email);
    }

    @Override
    public int updatePasswordByEmail(String email, String password) {
        return userMapper.updateUserPasswordByEmail(email,password);
    }

    @Override
    public boolean selectUserByEmailAndPassword(String email, String password) {
        return userMapper.selectUserByEmailAndPassword(email, password) != null;
    }

    @Override
    public void setOneMinuteLimit(HttpSession session) {
        //向session域中放入分钟，时间，设置时间为有效时间  1 分钟
        Calendar time1 = Calendar.getInstance();
        int minute = time1.get(Calendar.MINUTE);
        int second = time1.get(Calendar.SECOND);
        session.setAttribute("minute",minute);
        session.setAttribute("second",second);
    }

    @Override
    public boolean checkOneMinuteTime(HttpSession session) {
        int t1 = (int)session.getAttribute("minute");
        int t2 = (int)session.getAttribute("second");
        Calendar time3 = Calendar.getInstance();
        int time4 = time3.get(Calendar.MINUTE);
        int time5 = time3.get(Calendar.SECOND);
        return time4 > t1 && time5 > t2;
    }

    @Override
    public void getCSS(Model model, int type) {
        if(type == 0){
            model.addAttribute("checkCode","验证码错误");
            model.addAttribute("color2","#ff6c93");
            model.addAttribute("boxShadow2","0px 0px 3px 1px pink");
            model.addAttribute("border2","solid 1px #ff6cae");
        } else if(type == 1) {
            model.addAttribute("boxshadow","0px 0px 3px 1px pink");
            model.addAttribute("border","solid 1px #ff6cae");
            model.addAttribute("error","密码格式错误");
        } else if(type == 2){
            model.addAttribute("#dadada","#dadada");
            model.addAttribute("none","none");
            model.addAttribute("block","block");
            model.addAttribute("height","68%");
            model.addAttribute("black","black");
            model.addAttribute("boxShadow3","0px 0px 3px 1px pink");
            model.addAttribute("border3","solid 1px #ff6cae");
            model.addAttribute("passwordrightemail","邮箱未注册");
        } else if (type == 3){
            model.addAttribute("#dadada","#dadada");
            model.addAttribute("none","none");
            model.addAttribute("block","block");
            model.addAttribute("height","68%");
            model.addAttribute("black","black");
            model.addAttribute("boxShadow4","0px 0px 3px 1px pink");
            model.addAttribute("border4","solid 1px #ff6cae");
            model.addAttribute("passwordcorerightemail","用户密码错误");
        } else if(type == 4){
            model.addAttribute("color","#ff6cae");
            model.addAttribute("classList","#ronblur");
            model.addAttribute("boxShadow","0px 0px 3px 1px pink");
            model.addAttribute("border","solid 1px #ff6cae");
        }
    }

    @Override
    public void setLoginMessage(HttpSession session, User user) {
        //放置基本信息
        session.setAttribute("userId",user.getId());
        session.setAttribute("nickname",user.getNickname());
        session.setAttribute("userVatar",user.getVatar());
        session.setAttribute("email",user.getEmail());
        //粉丝的数量
        session.setAttribute("countOfFollowMe",followAndLikeMapper.selectCountOfFollowMe(user.getId()));
        //关注数
        session.setAttribute("countOfMyFollow",followAndLikeMapper.selectCountOfMyFollow(user.getId()));
    }

    @Override
    public void deleteUserMessage(HttpSession session) {
        session.removeAttribute("userId");
        session.removeAttribute("nickname");
        session.removeAttribute("userVatar");
        session.removeAttribute("email");
        session.removeAttribute("countOfFollowMe");
        session.removeAttribute("countOfMyFollow");
        session.removeAttribute("changeImg");
        session.removeAttribute("topicId");
    }

    @Override
    public void sendCodeSimple(String email,HttpSession session) {
        if(session.getAttribute("minute") == null && !Objects.equals(email, "")){ //还没有发送验证码
            String confirmCode = sendEmail(email);  //confirmCode就是验证码
            //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
            session.setAttribute("realConfirmCode",confirmCode);
            setOneMinuteLimit(session);
        } else if(session.getAttribute("minute") != null && !Objects.equals(email, "")){
            if(checkOneMinuteTime(session)){  //第一次发送的验证码超时了 要在册发送验证码
                String confirmCode = sendEmail(email);  //confirmCode就是验证码
                //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
                session.setAttribute("realConfirmCode",confirmCode);
                setOneMinuteLimit(session);
            }
        }
    }

    @Override
    public String loginAccount(String email, String readUserConfirmCode, String isForgetPassword, HttpSession session, Model model) {
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("minute")!=null){
            if(!(checkOneMinuteTime(session)) && realConfirmCode.equals(readUserConfirmCode) && !realConfirmCode.equals("0")){
                //验证码输入的验证码正确  说明 邮箱没问题但不知道有没有该用户试图从数据库中获取邮件信息
                User userByEmail = getUserByEmail(email);
                if(userByEmail != null){
                    if("true".equals(isForgetPassword)){  //老用户 忘记密码
                        model.addAttribute("R", ResponUtil.OK);
                        session.setAttribute("email",email);
                        return "FindPassword";
                    }
                    // 该用户已经登陆过 ----》 直接进入首页
                    setLoginMessage(session,userByEmail);
                    return "redirect:/select/selectAllAllowForumsFirst";
                } else {
                    // 新用户 忘记密码
                    if("true".equals(isForgetPassword)){
                        model.addAttribute("L",ResponUtil.OK);
                        model.addAttribute("core","用户未注册，请返回注册");
                        return "FindPassword";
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
                model.addAttribute("isCodeSuccess","false");
                model.addAttribute("CodeSuccessText","验证码错误");
                model.addAttribute("email",email);
                return "Login";
            }
        } else {
            return "Login";
        }
    }

    @Override
    public String setEmailAndPassword(String email, String password, Model model) {
        if(!Objects.equals(password, "") &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,10}$") &&
                !Objects.equals(email, "") &&
                email.matches("^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+\\.([a-zA-Z0-9_-])+$")) {
            User user = new User();
            user.setEmail(email);
            String newPassword = Encryption.encrypt(password,Encryption.key);
            user.setPassword(newPassword);
            //设置默认头像
            user.setVatar("http://123.57.144.143/vatar/defaultUserVatar.png");
            int rows = addNewUser(user);
            if (rows != 0) {
                // 添加用户成功
                return "SetNewUserMassage";
            } else {
                // 添加用户失败
                model.addAttribute("boxShadow", "0px 0px 3px 1px pink");
                return "SetNewUserPassword";
            }
        } else {
            // 密码或邮箱不对
            model.addAttribute("isEmailAndPasswordSuccess","false");
            model.addAttribute("email",email);
            return "SetNewUserPassword";
        }
    }

    @Override
    public String loginByEmailAndPassword(String email, String password, Model model, HttpServletResponse response, HttpSession session) {
        String newPassword = Encryption.encrypt(password,Encryption.key);
        if(email != null && newPassword != null && !email.isEmpty() && !newPassword.isEmpty()) {
            boolean isExistence = selectUserByEmailAndPassword(email, newPassword);
            User userMassage = getUserByEmail(email);
            if(isExistence && "admin@admin.com".equals(userMassage.getEmail())){
                //是管理员
                setLoginMessage(session,userMassage);
                response.setStatus(HttpServletResponse.SC_OK);
                return "backStage";
            }
            if (isExistence) {
                //账号或密码都正确
                setLoginMessage(session,userMassage);
                response.setStatus(HttpServletResponse.SC_OK);
                return "redirect:/select/selectAllAllowForumsFirst";
            } else {
                //账号或密码错误
                if (userMassage == null) { //账号错误
                    model.addAttribute("isEmailCorrect","false");
                    model.addAttribute("errorText","邮箱或密码错误");
                    model.addAttribute("email",email);
                    return "Login";
                } else {
                    model.addAttribute("isPasswordCorrect","false");
                    model.addAttribute("errorText","邮箱或密码错误");
                    //密码错误  userByEmail != null
                    return "Login";
                }
            }
        } else {
            model.addAttribute("isEmailAndPasswordNotEmpty","false");
            model.addAttribute("errorText","邮箱或密码错误");
            return "Login";
        }
    }
}
