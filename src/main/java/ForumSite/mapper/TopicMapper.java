package ForumSite.mapper;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.Topic;
import ForumSite.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TopicMapper {
    /**
     * 创建话题
     *
     * @param topic 话题实体
     * @return 影响数据库的行数
     */
    //创建话题
    int createTopic(@Param("topic") Topic topic);

    /**
     * 用户参与话题
     * @param topicId 话题id
     * @param userId 用户id
     * @return 影响数据据库的行数
     */
    //用户参与话题
    int participateTopic(@Param("topicId") Integer topicId,@Param("userId")Integer userId);

    /**
     * 话题的参与度 + 1
     * @param topicId 话题的id
     * @return 影响数据库的行数
     */
    //话题的参与度 + 1
    int addTopicParticipate(@Param("topicId")Integer topicId);

    /**
     * 话题的参与度 - 1
     * @param topicId 话题id
     * @return 影响数据库的行数
     */
    //话题的参与度 - 1
    int reduceTopicParticipate(@Param("topicId")Integer topicId);

    /**
     * 话题的浏览量 + 1
     * @param topicId 话题id
     * @return 影响数据库的行数
     */
    //话题的浏览量 + 1
    int addTopicViewCount(@Param("topicId")Integer topicId);

    /**
     * 话题的浏览量 - 1
     * @param topicId 话题的id
     * @return 影像数据库的行数
     */
    //话题的浏览量 - 1
    int reduceTopicViewCount(@Param("topicId")Integer topicId);

    /**
     * 用户退出话题
     * @param userId 用户id
     * @param topicId 话题id
     * @return 影响数据库的行数
     */
    //用户退出话题 --- 删除该用户在该话题下发布的贴子id 并 删除 forumText 里的 真正的 贴子
    int removeUserOfThisTopicTwo(@Param("userId")Integer userId,@Param("topicId")Integer topicId);
    int removeUserOfThisTopicThree(@Param("userId")Integer userId);


    /**
     * 用户将贴子发布为该话题
     * @param topicId 话题id
     * @param forumId 贴子id
     * @return 影响数据库的行数
     */
    //用户发布贴子到指定的话题能在首页展示
    int addForumToTopic(@Param("topicId")Integer topicId,@Param("forumId")Integer forumId,@Param("userId")Integer userId);

    /**
     * 将指定的贴子移除该话题
     * @param forumId 贴子id
     * @return 影响数据库的行数
     */
    //用户将指定的贴子移除该话题删除 forumText里的 真正的 贴子
    int reomveForumFromTopicOne(@Param("forumId")Integer forumId);
    int reomveForumFromTopicTwo(@Param("forumId")Integer forumId);

    /**
     * 删除话题
     * @param topicId 话题id
     * @return 影响数据库的行数
     */
    //删除话题 --- 删除对应 连表的用户 和 连表贴子
    int deleteTopic1(@Param("topicId") Integer[] topicId);
    int deleteTopic3(@Param("topicId") Integer[] topicId);
    int deleteTopic4(@Param("topicId") Integer[] topicId);

    /**
     * 查询所有话题的信息
     * @return
     */
    //查询所有话题的所有信息 和 用户信息 该话题下三个点赞量高的贴子
    List<Topic> selectAllTopic();

    /**
     * 查询该话题下所有贴子的信息 和 该话题最新的贴子的发布时间
     * @param topicId 话题id
     * @return 该话题下所有贴子的集合
     */
    //查询该话题下的所有贴子信息 最新一条参与该话题的贴子的发布时间
    List<ForumText> selectThisTopic(@Param("topicId")Integer topicId);

    /**
     * 按 参与度和浏览量 降序排列话题
     * @return 话题的集合
     */
    //查询热门话题，参与度 或 浏览量最高
    List<Topic> selectHighPartAndView();

    /**
     * 发出修改话题的简介的请求
     * @param topicId  话题id
     * @param newIntroduce 新话题的简介
     * @return 影响数据库的行数
     */
    int updateTopicIntroduce(@Param("topicId") Integer topicId, @Param("newIntroduce") String newIntroduce);

    /**
     * 通过修改话题的简介的请求
     * @param topicId  话题id
     * @param newIntroduce 新话题的简介
     * @return 影响数据库的行数
     */
    int realUpdateTopicIntroduce(@Param("topicId") Integer topicId, @Param("newIntroduce") String newIntroduce);

    /**
     * 根据话题标题，模糊查找话题
     * @param content 搜索框内容
     * @return 返回符合条件的所有话题
     */
    List<Topic> fuzzyqurty(@Param("content") String content);

    /**
     * 查询所有话题对应的作品的图片路径
     * @return 返回所有图片路径和话题的id和作品的id
     */
    List<Topic> selectForumImgWithThreeForumImg(@Param("beginId") Integer beginId, @Param("endId") Integer endId);

    /**
     * @param topicId 贴子id
     * @return 参与该贴子的所有用户
     */
    List<User> selectAllUserOfThisTopic(@Param("topicId") Integer topicId);

    /**
     * 查询所有的热门话题的六条图片
     * @return 返回话题 （包含六个图片）
     */
    List<Topic> selectHighViewAndParticipateForumImg();


    /**
     * 根据id查询话题
     * @param topicId 话题的id
     * @return 话题的实体
     */
    Topic selectOneTopicById(@Param("topicId") Integer topicId);

    /**
     * 根据用户id查找该用户参与的所有话题
     * @param userId 用户id
     * @return 所有话题
     */
    List<Topic> selectAllUserParticateTopic(@Param("userId") Integer userId);

    /**
     * 判断该用户是否参与过这个话题
     * @return 主键
     */
    Map<String,String> selectUserIsParticipateThisTopic(@Param("topicId")Integer topicId,@Param("userId") Integer userId);

    /**
     * 根据用户i查询该用户参与的话题的图片
     * @param id 用户id
     * @return 话题图片
     */
    List<Topic> selectMyParticipateTopicImg(@Param("ID") Integer id);

    /**
     * 将话题的状态改为已创建
     * @param topicId 话题id
     * @return 影响数据的行数
     */
    int modifyIsCreate(@Param("topicId") Integer topicId);

    /**
     * 更改话题的是否审核状态
     * @return 影响数据库的行数
     */
    int checkTopic(@Param("topicId") Integer topicId,@Param("zt") String zt);

    /**
     * 查找所有待审核的话题
     * @return 待审核话题的集合
     */
    List<Topic> selectAllCheckTopic();
}
