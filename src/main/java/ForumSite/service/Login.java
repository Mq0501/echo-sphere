package ForumSite.service;

import ForumSite.pojo.User;

public interface Login {
    /**
     * 获取随机的6位数字
     * @return 返回获取的随机数
     */
    public String getConfirmCode();

    /**
     * 从数据库获邮件对应的用户
     * @param email 用户的邮箱
     * @return 用户的信息
     */
    public User getUserByEmail(String email);

    /**
     * 向验证的邮箱发送验证码
     * @param email 邮箱
     * @return 验证码
     */
    public String sendEmail(String email);

    /**
     * 添加新的用户
     * @param user 新用户的信息
     * @return 影响数据哭的行数
     */
    public int addNewUser(User user);

    /**
     * 根据用户邮件更改密码
     * @param email 用户邮件
     * @param password 新密码
     * @return 影响数据库的行数
     */
    public int updatePasswordByEmail(String email,String password);
}
