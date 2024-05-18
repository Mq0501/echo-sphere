package ForumSite.service;

import ForumSite.pojo.User;
import org.springframework.ui.Model;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public interface LoginService {
    /**
     * 获取随机的6位数字
     * @return 返回获取的随机数
     */
    String getConfirmCode();

    /**
     * 从数据库获邮件对应的用户
     * @param email 用户的邮箱
     * @return 用户的信息
     */
    User getUserByEmail(String email);

    /**
     * 向验证的邮箱发送验证码
     * @param email 邮箱
     * @return 验证码
     */
    String sendEmail(String email);

    /**
     * 添加新的用户
     * @param user 新用户的信息
     * @return 影响数据哭的行数
     */
    int addNewUser(User user);

    /**
     * 设置指定邮箱的用户信息
     * @param nickname 昵称
     * @param sex 性别
     * @param email 邮箱
     * @return 影响数据库的行数
     */
    int setUserMassage(String nickname,String sex,String email);

    /**
     * 根据用户邮件更改密码
     * @param email 用户邮件
     * @param password 新密码
     * @return 影响数据库的行数
     */
    int updatePasswordByEmail(String email,String password);

    /**
     * 判断对应的 邮箱和密码是否存在
     * @param email 邮箱
     * @param password 密码
     * @return 存在 true 不存在 false
     */
    boolean selectUserByEmailAndPassword(String email,String password);

    /**
     * 设置验证码时效为1分钟
     */
    void setOneMinuteLimit(HttpSession session);

    /**
     * 检验验证码是否超时
     */
    boolean checkOneMinuteTime(HttpSession session);

    /**
     * 更改前端样式
     * @param type 样式类型
     */
    void getCSS(Model model,int type);

    /**
     * 设置用户登录是的信息
     * @param session 域
     * @param user 用户信息
     */
    void setLoginMessage(HttpSession session,User user);

    void deleteUserMessage(HttpSession session);

    /**
     * 发送验证码
     */
    void sendCodeSimple(String email,HttpSession session);

    /**
     * 检验验证码
     */
    String loginAccount(String email, String readUserConfirmCode, String isForgetPassword,HttpSession session,Model model);

    /**
     * 设置邮箱密码
     */
    String setEmailAndPassword(String email,String password,Model model);

    /**
     * 邮箱密码登录
     */
    String loginByEmailAndPassword(String email, String password,Model model,HttpServletResponse response,HttpSession session);
}
