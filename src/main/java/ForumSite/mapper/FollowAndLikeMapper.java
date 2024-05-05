package ForumSite.mapper;


import org.apache.ibatis.annotations.Param;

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

    int deleteLike(@Param("likeId") Integer likeId);

    int selectLike(@Param("userId") Integer userId);

}
