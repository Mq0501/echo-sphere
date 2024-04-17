package ForumSite.service;

import ForumSite.pojo.User;
import org.apache.ibatis.annotations.Param;

import javax.servlet.http.HttpSession;

public interface Login {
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
     * 测试邮箱是否可用
     * @param email 邮箱
     * @return true 可用 false 不可用
     */
    boolean emailTest(String email);

    void setOneMinuteLimit(HttpSession session);

    boolean checkOneMinuteTime(HttpSession session);
}
