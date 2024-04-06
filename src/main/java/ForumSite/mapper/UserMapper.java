package ForumSite.mapper;

import ForumSite.pojo.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    /**
     * 通过邮箱搜索用户的信息
     * @param email 用户的邮箱
     * @return 返回搜索到的用户
     */
    public User getUserByEmail(@Param("email") String email);

    /**
     * 增加用户
     * @param user 用户的信息
     * @return 影响数据的行数
     */
    public int addUser(@Param("user")User user);

    /**
     * 根据邮件更改用户密码
     * @param email 用户邮件
     * @param password 新密码
     * @return 数据库被影响的行数
     */
    public int updateUserPasswordByEmail(@Param("email") String email,@Param("password")String password);
}
