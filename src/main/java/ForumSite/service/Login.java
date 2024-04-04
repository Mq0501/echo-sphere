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

    public String sendEmail(String email);
}
