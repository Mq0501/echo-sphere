package ForumSite.mapper;

import ForumSite.pojo.ForumText;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Objects;
@Mapper
public interface ForumTextMapper {
    /**
     * 向数据库中储存照片路径
     * @param forumText 照片的信息
     * @return 影响数据库的行数
     */
    int sendForumPhoto(ForumText forumText);

    /**
     * 向数据库中储存视频路径
     * @param forumText 视频的信息
     * @return 影响数据库的行数
     */
    int sendForumVideo(ForumText forumText);

    /**
     * 向数据库中储存文章
     * @param forumText 文章的信息
     * @return 影响数据库的行数
     */
    int sendForumText(ForumText forumText);

    /**
     * 向数据库中储存文章和图片
     * @param forumText 文章和图片信息
     * @return 影响数据库的行数
     */
    int sendForumTextAndPhoto(ForumText forumText);

    /**
     * 向数据库中储存文章和视频
     * @param forumText 文章和视频信息
     * @return 影响数据库的行数
     */
    int sendForumTextAndVideo(ForumText forumText);

    /**
     * 更新时间
     * @param id 作品编号
     * @param time 时间
     * @return 影响数据库的行数
     */
    int updataTimeAndisDraft(@Param("id") Integer id,@Param("time") String time,@Param("isDraft") String isDraft);

    /**
     * 将指定id的贴子标记为草稿
     * @param id 贴子的id
     * @return 影响数据库的行数
     */
    int setForumTimeToZero(@Param("id") Integer id);

    /**
     * 查询所有的用户发的贴子
     * @return 贴子信息的集合
     */
    List<ForumText> selectAllAllowForum(@Param("userId") Integer userId);

    /**
     * 查询指定用户id的贴子
     * @param userId 用户的id
     * @return 包含指定用户所有已经发布贴子的信息
     */
    List<ForumText> selectOwnForum(@Param("userId") Integer userId);

    /**
     * 通过用户的id获得该用户的所有草稿
     * @param userId 用户的id
     * @return 包含指定用户的所有已经被标记为草稿的贴子
     */
    List<ForumText> selectOwnDraftForum(@Param("userId") Integer userId);

    /**
     * 通过用户的id获得该用户的审核未通过
     * @param userId 用户的id
     * @return 包含指定用户的所有已经被标记为草稿的贴子
     */
    List<ForumText> selectNotPassForum(@Param("userId") Integer userId);

    /**
     * 通过用户的id获得该用户的限时发送的草稿
     * @param userId 用户的id
     * @return 用户定时贴子的集合
     */
    List<ForumText> selectOwnDraftWithTimeLimitForum(@Param("userId") Integer userId);

    /**
     * 查询贴子
     * @param type 查询的类型
     *             0 查询非违规、非审核、已发布的贴子
     *             1 查询违规、已发布的贴子
     *             2 查询审核、已发布的贴子
     * @return 符合要求的帖子的集合
     */
    List<ForumText> selectForumManager(@Param("type")String type);

    /**
     * 根据作品id删除指定的作品
     * @param ids 作品id的数组
     * @return 影响数据库的行数
     */
    int deleteForumManager(@Param("ids") Integer[] ids);

    /**
     * 根据作品的 id 更新作品的 状态属性
     * @param id 作品的 id
     * @param status 状态属性
     *               0 表示可以发布
     *               1 表示判定违规
     *               2 表示待审核
     *               3 审核不通过
     * @return 影响数据库的行数
     */
    int updateForumIllegalStatus(@Param("id") Integer id,@Param("status")String status);

    /**
     *
     * @param id 帖子的id
     * @return 帖子的实体类
     */
    ForumText selectForumById(@Param("id") Integer id,@Param("userId") Integer userId);

    /**
     *
     * @param forumId 帖子的id
     * @return 帖子的实体类
     */
    ForumText selectForumByForumId(@Param("id") Integer forumId);

    /**
     * 更新贴子的点赞数、收藏量、评论量、关注量
     * @param forumText 新的帖子的实例
     * @return 影响数据库的行数
     */
    int updateForumText(ForumText forumText);

    /**
     * 更新贴子的用户头像
     * @param userId 用户id
     * @param newUserVatar 新的头像
     * @return 影响数据库的行数
     */
    int updataForumTextUserVatar(@Param("userId") Integer userId,@Param("newUserVatar") String newUserVatar,@Param("userNickname") String userNickname);

    /**
     * 增加收藏的SQL语句
     * @param collectedUserId 收藏人id
     * @param collectedForumId 被收藏贴子id
     * @return 影响数据库的行数
     */
    int addCollection(@Param("collectedUserId") Integer collectedUserId,@Param("collectedForumId") Integer collectedForumId);

    /**
     * 根据收藏的id删除指定收藏贴子
     * @param id 收藏的id
     * @return 影响数据库的行数
     */
    int deleteCollection(@Param("id") Integer id,@Param("userId")Integer userId);

    /**
     * 查询是定用户的收藏列表
     * @param userId 用户id
     * @return 返回 收藏作品的集合
     */
    List<ForumText> selectOwnCollection(@Param("userId") Integer userId);

    /**
     * 查询收藏的贴子
     * @param userId 用户id
     * @param forumId 收藏的作品id
     * @return 收藏
     */
    Map<String, Object> selectIsAlreadyCollection(@Param("userId") Integer userId, @Param("forumId") Integer forumId);

    /**
     * 查询指定用户待审核的贴子
     * @param userId 用户的id
     * @return 返回待审核的所有贴子
     */
    List<ForumText> selectOwnWillPutForum(@Param("userId") Integer userId);

    /**
     * 模糊查询帖子
     * @param kindOfForum 贴子的标签
     * @param forumContent 贴子的内容
     * @return 符合条件的贴子的集合
     */
    List<ForumText> fuzzyQueryForum(@Param("kindOfForum")String kindOfForum,@Param("forumContent")String forumContent);

    /**
     * 模糊查询帖子
     * @param kindOfForum 贴子的标签
     * @param forumContent 贴子的内容
     * @return 符合条件的贴子的集合
     */
    List<ForumText> fuzzyQueryOwnForum(@Param("kindOfForum")String kindOfForum,@Param("forumContent")String forumContent,@Param("userId")Integer userId);

    /**
     * 修改用户的信息
     * @param userId 用户id
     * @param newVatar 新的头像
     * @return 影像数据库的行数
     */
    int upadteUserVatar(@Param("userId") Integer userId,@Param("newVatar") String newVatar,@Param("nickname")String nickname);

    /**
     * 查询仅自己可见的贴子
     * @param id 登录用户的id
     * @return  返回仅自己可见的贴子集合
     */
    List<ForumText> selectOnlyMeForum(@Param("id") Integer id);

    /**
     * 根据用户的id删除对应的贴子
     * @param userId 用户的id
     * @return 影响数据库的行数
     */
    int deleteForumByUserId(@Param("userId") Integer[] userId);

    /**
     * 根据用户的id删除对应的收藏列表
     * @param userId 用户id
     * @return 影响数据库的行数
     */
    int deleteCollectiontionByUserId(@Param("userId")Integer[] userId);

    /**
     * 查询所有的发布的贴子
     * @return 贴子集合
     */
    List<ForumText> selectAllForum();

    /**
     * 查询该用户的所有作品
     * @param userId 用户id
     * @return 贴子集合
     */
    List<ForumText> selectAllForumByUserId(@Param("userId")Integer userId);

    /**
     * 修改贴子的是否为草稿的状态
     * @param forumId 贴子id
     * @param status 状态 0 非草稿 1 草稿
     * @return 影响数据库的行数
     */
    int updataIsDraft(@Param("forumId") Integer forumId,@Param("status") String status);

    /**
     * 修改贴子的所有信息
     * @param forumText 贴子
     * @return 影响数据库的行数
     */
    int updateForumTextAllMessage(@Param("forumText") ForumText forumText);
}
