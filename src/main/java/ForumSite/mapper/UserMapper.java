package ForumSite.mapper;

import ForumSite.pojo.User;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface UserMapper {
    /**
     * 通过邮箱搜索用户的信息
     * @param email 用户的邮箱
     * @return 返回搜索到的用户
     */
    User getUserByEmail(@Param("email") String email);

    /**
     * 根据用户的id查询特定的用户
     * @param id 用户id
     * @return 用户对象
     */
    User getUserById(@Param("id") Integer id);

    /**
     * 增加用户 的邮箱和密码
     * @param user 用户的信息
     * @return 影响数据的行数
     */
    int addUser(User user);

    /**
     * 将新建的用户调添加用户信息
     * @param nickname 昵称
     * @param sex 性别
     * @return 影响数据库的行数
     */
    int addUserMassage(@Param("nickname") String nickname,@Param("sex") String sex,@Param("email")String email);


    /**
     * 根据邮件更改用户密码
     * @param email 用户邮件
     * @param password 新密码
     * @return 数据库被影响的行数
     */
    int updateUserPasswordByEmail(@Param("email") String email,@Param("password")String password);

    /**
     * 根据邮箱和密码查找指定的用户
     * @param email 邮箱
     * @param password 密码
     * @return 返回用户的信息
     */
    User selectUserByEmailAndPassword(@Param("email") String email,@Param("password") String password);

    /**
     * 查询所有的用户信息
     * @return 用户所有信息的集合
     */
    List<User> selectAlluser();

    /**
     * 删除指定的用户
     * @param userId 用户id
     * @return 影响数据库的行数
     */
    int deleteUser(@Param("userId") Integer[] userId);


    /**
     * 修改指定用户是否违规
     * @param userId 用户的id
     * @param isIllegal 是否为违规
     * @return 影响数据库的行数
     */
    int updateUserisIllegal(@Param("userId") Integer userId,@Param("isIllegal") String isIllegal);

    /**
     * 根据用户昵称模糊查询
     * @param nickName 用户昵称
     * @return 符合要求的所有用户集合
     */
    List<User> fuzzySelect(@Param("nickName") String nickName);

    /**
     * 修改用户的非必要信息
     * @param userMassage 用户信息
     * @return 影响数据库的行数
     */
    int updateUserMassage(User userMassage);

}
