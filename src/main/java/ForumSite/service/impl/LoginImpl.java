package ForumSite.service.impl;

import ForumSite.util.Encryption;
import ForumSite.util.ResponUtil;
import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.UserMapper;
import ForumSite.pojo.User;
import ForumSite.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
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
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        try {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String format = now.format(formatter);
            //设置内容时 HTML 格式
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true);
            helper.setTo(email);
            helper.setSubject("ForumSite");
            //设置是 HTML 格式
            helper.setText("<!DOCTYPE html>\n" +
                    "<html lang=\"en\">\n" +
                    "<head>\n" +
                    "    <meta charset=\"UTF-8\">\n" +
                    "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                    "    <title>Email Verification</title>\n" +
                    "    <style>\n" +
                    "        body {\n" +
                    "            font-family: Arial, sans-serif;\n" +
                    "            background-color: #f4f4f4;\n" +
                    "            margin: 0;\n" +
                    "            padding: 0;\n" +
                    "        }\n" +
                    "        .container {\n" +
                    "            width: 600px;\n" +
                    "            margin: 20px auto;\n" +
                    "            background-color: #ffffff;\n" +
                    "            border-radius: 8px;\n" +
                    "            box-shadow: 0 0 10px rgba(0,0,0,0.1);\n" +
                    "            padding: 20px;\n" +
                    "            text-align: center;\n" +
                    "        }\n" +
                    "        .logo {\n" +
                    "            max-width: 150px;\n" +
                    "            margin: 20px 0;\n" +
                    "        }\n" +
                    "        .header {\n" +
                    "            font-size: 30px;\n" +
                    "            font-weight: bold;\n" +
                    "            color: black;\n" +
                    "        }\n" +
                    "        .verification-code {\n" +
                    "            font-size: 28px;\n" +
                    "            font-weight: bold;\n" +
                    "            color: #4A90E2;\n" +
                    "            background: #f0f8ff;\n" +
                    "            padding: 15px;\n" +
                    "            border-radius: 8px;\n" +
                    "            margin-top: 50px;\n" +
                    "            margin-bottom: 30px;\n" +
                    "        }\n" +
                    "\n" +
                    "        /* 定义轻微跳动动画 */\n" +
                    "        @keyframes gentleBounce {\n" +
                    "            0%, 100% {\n" +
                    "                transform: translateY(0);\n" +
                    "            }\n" +
                    "            50% {\n" +
                    "                transform: translateY(-5px); /* 减小跳动幅度 */\n" +
                    "            }\n" +
                    "        }\n" +
                    "\n" +
                    "        /* 应用轻微跳动动画到验证码 */\n" +
                    "        .verification-code {\n" +
                    "            animation: gentleBounce 2s infinite; /* 使用新的轻微跳动动画 */\n" +
                    "        }\n" +
                    "\n" +
                    "        .details {\n" +
                    "            font-size: 14px;\n" +
                    "            color: #666;\n" +
                    "            line-height: 1.6;\n" +
                    "        }\n" +
                    "        .details ul {\n" +
                    "            list-style-type: none; /* 移除默认的项目符号 */\n" +
                    "            padding: 0; /* 移除内边距 */\n" +
                    "            margin: 0; /* 移除外边距 */\n" +
                    "        }\n" +
                    "        .details li {\n" +
                    "            margin-bottom: 10px; /* 给列表项增加间距 */\n" +
                    "        }\n" +
                    "        .footer {\n" +
                    "            margin-top: 20px;\n" +
                    "            font-size: 12px;\n" +
                    "            color: #999;\n" +
                    "            line-height: 1.4;\n" +
                    "        }\n" +
                    "        .footer a {\n" +
                    "            color: #4A90E2;\n" +
                    "            text-decoration: none;\n" +
                    "        }\n" +
                    "        .footer a:hover {\n" +
                    "            text-decoration: underline;\n" +
                    "        }\n" +
                    "        .date {\n" +
                    "            font-style: italic;\n" +
                    "            margin-bottom: 20px;\n" +
                    "        }\n" +
                    "\n" +
                    "        .timer .item{\n" +
                    "            font-size: 24px;\n" +
                    "            font-weight: bold;\n" +
                    "            color: #067d17;\n" +
                    "            position: absolute;\n" +
                    "            /*opacity: 0;*/\n" +
                    "            /*animation:flash 1s;*/\n" +
                    "        }\n" +
                    "\n" +
                    "        /*.timer .item:nth-child(2){*/\n" +
                    "        /*    animation-delay: 1s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(3) {*/\n" +
                    "        /*    animation-delay: 2s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(4){*/\n" +
                    "        /*    animation-delay: 3s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(5){*/\n" +
                    "        /*    animation-delay: 4s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(6){*/\n" +
                    "        /*    animation-delay: 5s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(7){*/\n" +
                    "        /*    animation-delay: 6s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(8){*/\n" +
                    "        /*    animation-delay: 7s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(9){*/\n" +
                    "        /*    animation-delay: 8s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(10){*/\n" +
                    "        /*    animation-delay: 9s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(11){*/\n" +
                    "        /*    animation-delay: 10s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(12){*/\n" +
                    "        /*    animation-delay: 11s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(13){*/\n" +
                    "        /*    animation-delay: 12s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(14){*/\n" +
                    "        /*    animation-delay: 13s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(15){*/\n" +
                    "        /*    animation-delay: 14s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(16){*/\n" +
                    "        /*    animation-delay: 15s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(17){*/\n" +
                    "        /*    animation-delay: 16s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(18){*/\n" +
                    "        /*    animation-delay: 17s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(19){*/\n" +
                    "        /*    animation-delay: 18s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(20){*/\n" +
                    "        /*    animation-delay: 19s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(21){*/\n" +
                    "        /*    animation-delay: 20s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(22){*/\n" +
                    "        /*    animation-delay: 21s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(23){*/\n" +
                    "        /*    animation-delay: 22s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(24){*/\n" +
                    "        /*    animation-delay: 23s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(25){*/\n" +
                    "        /*    animation-delay: 24s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(26){*/\n" +
                    "        /*    animation-delay: 25s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(27){*/\n" +
                    "        /*    animation-delay: 26s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(28){*/\n" +
                    "        /*    animation-delay: 27s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(29){*/\n" +
                    "        /*    animation-delay: 28s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(30){*/\n" +
                    "        /*    animation-delay: 29s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(31){*/\n" +
                    "        /*    animation-delay: 30s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(32){*/\n" +
                    "        /*    animation-delay: 31s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(33){*/\n" +
                    "        /*    animation-delay: 32s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(34){*/\n" +
                    "        /*    animation-delay: 33s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(35){*/\n" +
                    "        /*    animation-delay: 34s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(36){*/\n" +
                    "        /*    animation-delay: 35s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(37){*/\n" +
                    "        /*    animation-delay: 36s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(38){*/\n" +
                    "        /*    animation-delay: 37s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(39){*/\n" +
                    "        /*    animation-delay: 38s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(40){*/\n" +
                    "        /*    animation-delay: 39s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(41){*/\n" +
                    "        /*    animation-delay: 40s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(42){*/\n" +
                    "        /*    animation-delay: 41s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(43){*/\n" +
                    "        /*    animation-delay: 42s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(44){*/\n" +
                    "        /*    animation-delay: 43s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(45){*/\n" +
                    "        /*    animation-delay: 44s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(46){*/\n" +
                    "        /*    animation-delay: 45s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(47){*/\n" +
                    "        /*    animation-delay: 46s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(48){*/\n" +
                    "        /*    animation-delay: 47s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(49){*/\n" +
                    "        /*    animation-delay: 48s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(50){*/\n" +
                    "        /*    animation-delay: 49s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(51){*/\n" +
                    "        /*    animation-delay: 50s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(52){*/\n" +
                    "        /*    animation-delay: 51s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(53){*/\n" +
                    "        /*    animation-delay: 52s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(54){*/\n" +
                    "        /*    animation-delay: 53s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(55){*/\n" +
                    "        /*    animation-delay: 54s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(56){*/\n" +
                    "        /*    animation-delay: 55s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(57){*/\n" +
                    "        /*    animation-delay: 56s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(58){*/\n" +
                    "        /*    animation-delay: 57s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(59){*/\n" +
                    "        /*    animation-delay: 58s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(60){*/\n" +
                    "        /*    animation-delay: 59s;*/\n" +
                    "        /*}*/\n" +
                    "        /*.timer .item:nth-child(61){*/\n" +
                    "        /*    animation-fill-mode: forwards;*/\n" +
                    "        /*    animation-delay: 60s;*/\n" +
                    "        /*}*/\n" +
                    "        /* 计时器样式 */\n" +
                    "        .timer {\n" +
                    "            font-family: 'Helvetica Neue', Helvetica, Arial, sans-serif;\n" +
                    "            background-color: #f0f8ff;\n" +
                    "            padding: 12px 14px;\n" +
                    "            border-radius: 30px;\n" +
                    "            border: 2px solid #f0f8ff;\n" +
                    "            width: 168px;\n" +
                    "            height: 35px;\n" +
                    "            text-align: center;\n" +
                    "            margin-left: 200px;\n" +
                    "            margin-top: 0;\n" +
                    "            margin-bottom: 70px;\n" +
                    "            animation: flash 1s; /* 应用闪烁动画，持续时间1秒，无限循环 */\n" +
                    "        }\n" +
                    "        /*!* 定义闪烁动画 *!*/\n" +
                    "        /*@keyframes flash {*/\n" +
                    "        /*    0%, 100% { opacity: 1; }*/\n" +
                    "        /*    50% { opacity: 0.5; }*/\n" +
                    "        /*}*/\n" +
                    "    </style>\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "<div class=\"container\">\n" +
                    "    <img src=\"http://123.57.144.143/vatar/defoultLogo.png\" alt=\"Company Logo\" class=\"logo\">\n" +
                    "    <div class=\"header\">您的验证码为</div>\n" +
                    "    <div class=\"verification-code\">"+code+"</div>\n" +
                    "    <div class=\"timer\">\n" +
                    "        <div class=\"item\">有效时间为 1 分钟</div>\n" +
                    "<!--        <div class=\"item\">有效时间：0:59</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:58</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:57</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:56</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:55</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:54</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:53</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:52</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:51</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:50</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:49</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:48</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:47</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:46</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:45</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:44</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:43</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:42</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:41</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:40</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:39</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:38</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:37</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:36</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:35</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:34</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:33</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:32</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:31</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:30</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:29</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:28</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:27</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:26</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:25</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:24</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:23</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:22</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:21</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:20</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:19</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:18</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:17</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:16</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:15</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:14</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:13</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:12</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:11</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:10</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:09</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:08</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:07</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:06</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:05</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:04</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:03</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:02</div>-->\n" +
                    "<!--        <div class=\"item\">有效时间：0:01</div>-->\n" +
                    "<!--        <div class=\"item\" style=\"margin-left: 50px;color: red\">已过期</div>-->\n" +
                    "    </div>\n" +
                    "    <div class=\"details\">\n" +
                    "        <p>为了验证您的电子邮件地址，请使用上面的验证码完成此过程</p>\n" +
                    "        <p><strong>注意:</strong></p>\n" +
                    "        <ul>\n" +
                    "            <li>验证码有效时间为 1 分钟</li>\n" +
                    "            <li>如果您没有进行此操作，请忽略此电子邮件</li>\n" +
                    "            <li>出于安全考虑，请勿泄露验证码</li>\n" +
                    "        </ul>\n" +
                    "        <p class=\"date\">发送于: "+format+"</p>\n" +
                    "    </div>\n" +
                    "    <div class=\"footer\">\n" +
                    "        <p>感谢使用</p>\n" +
                    "        <p><a href=\"http://49.232.183.67\" target=\"_blank\">未来软件工作室</a></p>\n" +
                    "        <p>我们致力于为您提供卓越的体验</p>\n" +
                    "    </div>\n" +
                    "</div>\n" +
                    "</body>\n" +
                    "</html>\n",true);
            javaMailSender.send(mimeMessage);
        } catch (MessagingException e) {
            System.out.println("创建 MimeMessageHelper 类时，出现异常：" + e.getMessage());
        }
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
