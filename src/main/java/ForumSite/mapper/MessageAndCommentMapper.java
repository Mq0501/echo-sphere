package ForumSite.mapper;

import ForumSite.pojo.MessageAndComment;
import org.apache.ibatis.annotations.Param;

import java.util.List;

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
}
