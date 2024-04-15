package ForumSite.service.impl;

import ForumSite.mapper.UserMapper;
import ForumSite.pojo.User;
import ForumSite.service.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;
import java.util.Random;

@Service
public class LoginImpl implements Login {

    @Autowired
    private UserMapper userMapper;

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
    public boolean emailTest(String email) {
        // 发件人邮箱地址
        String from = "wkldzwq@163.com";
        // 发件人邮箱授权密码
        String password = "FOAPSFOUQBZBYMXN";
        // 邮件主题
        String subject = "测试邮箱是否可用";
        // 邮件内容 验证码
        String body = "";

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
            return false;
        }
        return true;
    }
}
