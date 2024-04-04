package ForumSite.mapper;

import ForumSite.pojo.User;

public interface UserMapper {
    /**
     * 通过邮箱搜索用户的信息
     * @param email 用户的邮箱
     * @return 返回搜索到的用户
     */
    public User getUserByEmail(String email);

    /**
     * 增加用户
     * @param user 用户的信息
     * @return 影响数据的行数
     */
    public int addUser(User user);
}
