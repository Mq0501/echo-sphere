package ForumSite.mapper;

import ForumSite.pojo.MessageAndComment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface MessageAndCommentMapper {

    /**
     * 发送私信 或 评论 或 举报信
     * @param messageAndComment 封装私信或评论的对象
     * @return 影响数据库的行数
     */
    int sendMessage(MessageAndComment messageAndComment);

    /**
     * 根据用户的信息查询该用户发送的私信或评论
     * @param userId 用户的id
     * @param flag 查询类型 0 私信 1 评论
     * @return 封装该用户的私信或评论的对象
     */
    List<MessageAndComment> selectMessageBySendId(@Param("userId") Integer userId, @Param("flag") String flag);

    /**
     * 根据收信的作品或用户的id查询该用户收到的信息
     * @param reciveId 收信息的用户id
     * @param flag 要查询的类型
     * @return 返回封装了该用户或该作品的品论或私信
     */
    List<MessageAndComment> selectMessageByReceiveId(@Param("reciveId") Integer reciveId,@Param("flag") String flag);

    /**
     * 查询发送给用户的私信 不重复 一个人只查一次
     * @param reciveId 接收者id
     * @param flag 标记
     * @return 返回不重复人的信息
     */
    List<MessageAndComment> selectMessageByReceiveIdNotReSendId(@Param("reciveId") Integer reciveId,@Param("flag") String flag);

    /**
     * 查询特定发送人的私信
     * @param reciveId 接收者id
     * @param flag 标记
     * @return 返回该用户 该发送用户发送的所有信息
     */
    List<MessageAndComment> selectMessageByReceiveIdAndSendId(@Param("reciveId") Integer reciveId,@Param("sendId") Integer sendId,@Param("flag") String flag);


    /**
     * 查询所有举报信息
     * @return 包含举报信息的集合
     */
    List<MessageAndComment> selectReportMessage();

    /**
     * 根据私信的id删除指定的信息
     * @param id 指定信息的id
     * @return 影响数据库的行数
     */
    int deleteMessageByID(@Param("id")Integer id);

    /**
     * 删除指定用用户的发的所有私信
     * @return 影响数据库的行数
     */
    int deleteMessageByUserID(@Param("sendId")Integer sendId,@Param("receiveId")Integer receiveId,@Param("flag")String flag);

    /**
     * 查询单个的信息对象
     * @param id 信息id
     * @return 返回该信息的实例
     */
    MessageAndComment selectMessageById(@Param("id") Integer id);

    /**
     * 修改信息中的用户头象
     * @param userId 用户id
     * @return 影响数据库中的行数
     */
    int updataSnedVatar(@Param("userId") Integer userId,@Param("vatar") String vatar,@Param("nickname")String nickname);

    /**
     * 修改信息中的接收者头像
     * @param userId 用户id
     * @param vatar 头像
     * @return 影响数据库的行数
     */
    int updataReceiveVatar(@Param("userId") Integer userId,@Param("vatar") String vatar,@Param("nickname")String nickname);

    /**
     * 删除用户给自己发的私信
     * @param userId 用户id
     * @return 影响数据库的行数
     */
    int deleteMessageByUserId(@Param("userId")Integer[] userId);

    /**
     * 更新私信的查看时间
     * @param sendId 发送者id
     * @param receiveId 接收者id
     * @return 影响数据库的行数
     */
    int updateCheckTime(@Param("sendId") Integer sendId,@Param("receiveId")Integer receiveId,@Param("checkTime") String checkTime);
}
