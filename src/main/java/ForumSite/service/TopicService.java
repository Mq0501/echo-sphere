package ForumSite.service;


import ForumSite.pojo.ForumText;
import ForumSite.pojo.Topic;
import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

public interface TopicService {
    /**
     * 创建话题
     * @param title 话题标题
     * @param introduce 话题简介
     * @return 影响数据库的行数
     */
    //创建话题
    int createTopic(String title, String introduce,Integer uid);

    /**
     * 用户参与话题
     * @param topicId 话题id
     * @param userId 用户id
     * @return 影响数据据库的行数
     */
    //用户参与话题
    int participateTopic(Integer topicId,Integer userId);

    /**
     * 改变话题的浏览量 或 参与量
     * @param topicId 话题id
     * @param type 改变的类型 0 浏览量 ， 1 参与量
     * @param isAdd 是否 + 1
     * @return 影响数据库的行数
     */
    int changeParticipateAndViewCount(Integer topicId,Integer type,boolean isAdd);

    /**
     * 用户退出话题
     * @param userId 用户id
     * @param topicId 话题id
     * @return 影响数据库的行数
     */
    //用户退出话题 --- 删除该用户在该话题下发布的贴子id 并 删除 forumText 里的 真正的 贴子
    int removeUserOfThisTopic(Integer userId,Integer topicId);

    /**
     * 用户将贴子发布为该话题
     * @param topicId 话题id
     * @param forumId 贴子id
     * @return 影响数据库的行数
     */
    //用户发布贴子到指定的话题能在首页展示
    int addForumToTopic(Integer topicId,Integer forumId,Integer userId);

    /**
     * 将指定的贴子移除该话题
     * @param forumId 贴子id
     * @return 影响数据库的行数
     */
    //用户将指定的贴子移除该话题删除 forumText里的 真正的 贴子
    int reomveForumFromTopic(Integer forumId);

    /**
     * 删除话题
     * @param topicId 话题id
     * @return 影响数据库的行数
     */
    //删除话题 --- 删除对应 连表的用户 和 连表贴子删除 forumText里的 真正的 贴子
    int deleteTopic(Integer[] topicId);

    /**
     * 查询所有话题的信息
     * @return
     */
    //查询所有话题的所有信息 和 用户信息 该话题下三个点赞量高的贴子
    PageInfo<Topic> selectAllTopic(Integer pageNumber);

    /**
     * 查询该话题下所有贴子的信息 和 该话题最新的贴子的发布时间
     * @param topicId 话题id
     * @return 该话题下所有贴子的集合
     */
    //查询该话题下的所有贴子信息 最新一条参与该话题的贴子的发布时间
    List<ForumText> selectThisTopic(Integer topicId);

    /**
     * 按 参与度和浏览量 降序排列话题
     * @return 话题的集合
     */
    //查询热门话题，参与度 或 浏览量最高
    List<Topic> selectHighPartAndView();

    /**
     * 更改话题的标题
     * @param topicId  话题id
     * @param newIntroduce 新话题的标题
     * @return 影响数据库的行数
     */
    int updateTopic(Integer topicId, String newIntroduce);

    /**
     * 模糊查找话题
     * @param content    搜索框内容
     * @return 返回符合的所有话题
     */
    List<Topic> fuzzySelectTopic(String content);

    /**
     * 查询所有话题对应的作品的图片路径
     * @return 返回所有图片路径和话题的id和作品的id
     */
    List<Topic> selectForumImgWithThreeForumImg(Integer beginId, Integer endId);

    /**
     * @param topicId 贴子id
     * @return 参与该贴子的所有用户
     */
    List<User> selectAllUserOfThisTopic(Integer topicId);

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
    Topic selectOneTopicById(Integer topicId);

    /**
     * 根据用户id查找该用户参与的所有话题
     * @param userId 用户id
     * @return 所有话题
     */
    List<Topic> selectAllUserParticateTopic(Integer userId);

    /**
     * 判断该用户是否参与过这个话题
     * @return 主键
     */
    int selectUserIsParticipateThisTopic(Integer topicId,Integer userId);

    /**
     * 根据用户i查询该用户参与的话题的图片
     * @param id 用户id
     * @return 话题图片
     */
    List<Topic> selectMyParticipateTopicImg(Integer id);

    /**
     * 真正的修改话题的简介
     * @param topicId 话题id
     * @param newIntroduce 新的简介
     * @return 影响数据库的行数
     */
    int realUpdateTopicIntroduce(Integer topicId,String newIntroduce);

    /**
     * 审核不通过
     * @param topicId 话题id
     */
    void notAllownTopicIntorduce(Integer topicId);

    /**
     * 审核通过
     * @param topicId 话题id
     */
    void allownTopicIntorduce(Integer topicId);

    /**
     * 更改话题的是否审核状态
     * @return 影响数据库的行数
     */
    int checkTopic(Integer topicId,String zt);

    /**
     * 查找所有待审核的话题
     * @return 待审核话题的集合
     */
    PageInfo<Topic> selectAllCheckTopic(Integer pageNumber);
}
