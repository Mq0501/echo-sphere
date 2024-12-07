package ForumSite.mapper;


import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.servlet.handler.UserRoleAuthorizationInterceptor;

import java.util.List;
import java.util.Map;
@Mapper
public interface FollowAndLikeMapper {
    /**
     * 对点赞的操作
     */

    /**
     * 增加点赞数
     * @param userId 用户id
     * @param forumId 点赞的贴子id
     * @return 影响数据库的行数
     */
    int addLike(@Param("userId") Integer userId, @Param("forumId") Integer forumId);

    /**
     * 删除点赞数
     * @param userId 点赞的id
     * @param forumId 点赞作品id
     * @return 影响数据库的行数
     */
    int deleteLike(@Param("userId") Integer userId,@Param("forumId") Integer forumId);

    /**
     * 根据贴子的id删除点赞数据
     * @param forumId 贴子id
     * @return 影像数据库的行数
     */
    int deleteLikeLin(@Param("forumId") Integer forumId);

    /**
     * 根据用户id删除点赞数
     * @param uaerId 用户的id
     * @return 影响数据库的行数
     */
    int deleteLikeByUserId(@Param("uaerId") Integer[] uaerId);

    /**
     * 查询指定用户的所有点赞的贴子
     * @param userId 用户id
     * @return 所用点赞贴子集合
     */
    List<ForumText> selectLike(@Param("userId") Integer userId);

    /**
     * 查询一个点赞贴子
     * @param userId 用户id
     * @param forumId 贴子id
     * @return 贴子的对象
     */
    ForumText selectOneLike(@Param("userId") Integer userId,@Param("forumId") Integer forumId);

    /**
     * 关注的操作
     */

    /**
     * 增加关注
     * @param userId 自己的id
     * @param followedUserId 被关注者id
     * @return 影响数据库的行数
     */
    int addFollow(@Param("userId") Integer userId,@Param("followedUserId")Integer followedUserId);

    /**
     * 根据用户和被关注着的id删除关注
     * @param userId 关注者id
     * @param followedUserId 被关注者id
     * @return 影响数据的行数
     */
    int ddeleteFollow(@Param("userId")Integer userId,@Param("followedUserId")Integer followedUserId);

    /**
     * 根据用户id删除用户所有的关注信息
     * @param userId 用户id
     * @return 影响数据库的行数
     */
    int ddeleteFollowByUserId(@Param("userId")Integer[] userId);

    /**
     * 根据用户的id，查询该用户关注所有的人
     * @param userId 用户的id
     * @return 被关注的人的集合
     */
    List<User> selectFollow(@Param("userId")Integer userId);

    /**
     * 根据用户的id查询关注该用户的的所有人
     * @param userId 用户id
     * @return 关注我的人的集合
     */
    List<User> selectFollowMe(@Param("userId")Integer userId);

    User selectFollowOne(@Param("userId")Integer userId,@Param("followedUserId")Integer followedUserId);

    /**
     * 查询关注的用户的数量
     * 即：粉丝数
     * @param userId 用户id
     * @return 粉丝数
     */
    int selectCountOfFollowMe(@Param("userId") Integer userId);

    /**
     * 查询用户关注的的数量
     * 即：关注数
     * @param userId 用户id
     * @return 关注数
     */
    int selectCountOfMyFollow(@Param("userId") Integer userId);

    /**
     * 根据用户查询该用户是否被当前用户关注过
     * @param userId 当前前用户
     * @param followedUserId 被关注的人
     * @return Map集合
     */
    @MapKey("")
    Map<String,Object> selectFollowByUserIdAndFollowedUserId(@Param("userId") Integer userId,@Param("followedUserId")Integer followedUserId);

    /**
     * 根据用户的昵称查询
     * @param content 内容
     * @param userId 当前登录用户id
     * @return 返回该用户关注的人的集合
     */
    List<User> fuzzyQueryFollow(@Param("userId") Integer userId,@Param("count") String content);

    /**
     * 根据用户昵称模糊查询关注我的人
     * @param userId 用户id
     * @param content 内容
     * @return 用户列表
     */
    List<User> fuzzyQueryFollowMe(@Param("userId") Integer userId,@Param("count") String content);
}
