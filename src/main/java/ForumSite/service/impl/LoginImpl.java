package ForumSite.service.impl;

import ForumSite.Util.Encryption;
import ForumSite.Util.ResponUtil;
import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.UserMapper;
import ForumSite.pojo.User;
import ForumSite.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.Random;

@Service
public class LoginImpl implements LoginService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private FollowAndLikeMapper followAndLikeMapper;
    @Autowired
    JavaMailSender javaMailSender;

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
        String code = getConfirmCode();
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(email);
        simpleMailMessage.setText("您的验证码为：" + code);
        simpleMailMessage.setSubject("FUTURE");
        javaMailSender.send(simpleMailMessage);
        return code;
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
        //向session域中放入时间，设置时间为有效时间  1 分钟
        Calendar t = Calendar.getInstance();
        LocalDateTime startTime = LocalDateTime.of(
                t.get(Calendar.YEAR),
                t.get(Calendar.MONTH) + 1,
                t.get(Calendar.DATE),
                t.get(Calendar.HOUR_OF_DAY),  // 24 小时制的时间
                t.get(Calendar.MINUTE),
                t.get(Calendar.SECOND),
                t.get(Calendar.MILLISECOND));
        session.setAttribute("minute",startTime);
    }

    @Override
    public boolean checkOneMinuteTime(HttpSession session) {
        LocalDateTime startTime = (LocalDateTime)session.getAttribute("minute");
        Calendar t = Calendar.getInstance();
        LocalDateTime endTime = LocalDateTime.of(
                t.get(Calendar.YEAR),
                t.get(Calendar.MONTH) + 1,
                t.get(Calendar.DATE),
                t.get(Calendar.HOUR_OF_DAY),  // 24 小时制的时间
                t.get(Calendar.MINUTE),
                t.get(Calendar.SECOND),
                t.get(Calendar.MILLISECOND));
        //计算两个时间相差的毫秒数
        long between = ChronoUnit.MILLIS.between(startTime, endTime);
        return between > 60000;  // > 1 min true || < 1 min false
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
        session.removeAttribute("countOfFollowMe");
        session.removeAttribute("countOfMyFollow");
        session.removeAttribute("changeImg");
        session.removeAttribute("topicId");
        session.setAttribute("minute",-1);
    }

    @Override
    public int sendCodeSimple(String email,HttpSession session) {
        if(session.getAttribute("minute") == null && !Objects.equals(email, "")){ //还没有发送验证码
            String confirmCode = sendEmail(email);  //confirmCode就是验证码
            //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
            session.setAttribute("realConfirmCode",confirmCode);
            session.setAttribute("email",email);
            setOneMinuteLimit(session);
            return Integer.parseInt(confirmCode);
        } else if(session.getAttribute("minute") != null && !Objects.equals(email, "")){
            if(checkOneMinuteTime(session)){  //第一次发送的验证码超时了 要在册发送验证码
                String confirmCode = sendEmail(email);  //confirmCode就是验证码
                //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
                session.setAttribute("realConfirmCode",confirmCode);
                session.setAttribute("email",email);
                setOneMinuteLimit(session);
                return Integer.parseInt(confirmCode);
            }
        }
        return 0;
    }

    @Override
    public String loginAccount(String email, String readUserConfirmCode, String isForgetPassword, HttpSession session, Model model) {
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        String userEmail = (String)session.getAttribute("email");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("minute")!=null && userEmail != null){
            if(userEmail.equals(email) && !checkOneMinuteTime(session) && realConfirmCode.equals(readUserConfirmCode) && !realConfirmCode.equals("0")){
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
