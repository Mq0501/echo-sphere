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
     * @param email
     * @return 用户的信息
     */
    public User getUserByEmail(String email);

    /**
     * 向验证的邮箱发送验证码
     * @param email 邮箱
     * @return 验证码
     */
    public String sendEmail(String email);
}
