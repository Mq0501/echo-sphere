package ForumSite.service;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface CollectionAndFollowService {
    /**
     * 增加收藏
     * @param collectUserId 收藏人id
     * @param collectedForumId 被收藏贴子id
     * @return 影响数据库的行数
     */
    int addCollection(Integer collectUserId,Integer collectedForumId);

    /**
     * 根据收藏列表的id删除指定收藏
     * @param id 收藏的id
     * @return 影响数据库的行数
     */
    int deleteCollection(Integer id,Integer userId);

    /**
     * 查询指定用户的收藏列表
     * @param userId 用户id
     * @return 返回 收藏作品的集合
     */
    List<ForumText> selectOwnCollection(Integer userId);

    /**
     * 增加关注
     * @param userId 自己的id
     * @param followedUserId 被关注者id
     * @return 影响数据库的行数
     */
    int addFollow(Integer userId, Integer followedUserId);

    /**
     * 根据用户和被关注着的id删除关注
     * @param userId 关注者id
     * @param followedUserId 被关注者id
     * @return 影响数据的行数
     */
    int ddeleteFollow(Integer userId,Integer followedUserId);

    /**
     * 根据用户id删除用户所有的关注信息
     * @param userId 用户id
     * @return 影响数据库的行数
     */
    int ddeleteFollowByUserId(Integer[] userId);

    /**
     * 根据用户的id，查询该用户所有关注的人
     * @param userId 用户的id
     * @return 被关注的人的集合
     */
    PageInfo<User> selectFollow(Integer userId, Integer pageNumber);

    /**
     * 根据用户的id查询关注该用户的的所有人
     * @param userId 用户id
     * @return 关注我的人的集合
     */
    PageInfo<User> selectFollowMe(Integer userId, Integer pageNumber);

    /**
     * 查询当前用户是否关注过点开的用户
     * @param userId 当前用户id
     * @param followedUserId 猜测被关注的用户id
     * @return true 关注过，false 没关注过
     */
    boolean selectFollowByUserIdAndFollowedUserId(Integer userId, Integer followedUserId);

    /**
     * 根据用户昵称模糊查询当前登录用户关注的人
     * @param userId 当前用户登录的id
     * @param centont 查询的内容
     * @return 昵称符合的所有我关注的用户信息
     */
    List<User> queryFuzzyMyFollowUser(Integer userId,String centont);

    /**
     * 根据用户昵称模糊查询关注当前登录用户的人
     * @param userId 当前用户登录的id
     * @param centont 查询的内容
     * @return 昵称符合的所有我关注的用户信息
     */
    List<User> queryFuzzyMyFollowMe(Integer userId,String centont);

    /**
     * 根据贴子的id删除点赞数据
     * @param id 贴子id
     * @return 影像数据库的行数
     */
    int deleteLikeLine(@Param("forumId") Integer id);
}
