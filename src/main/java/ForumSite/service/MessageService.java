package ForumSite.service;

import ForumSite.pojo.MessageAndComment;

import java.util.List;

public interface MessageService {
    /**
     * 发送私信
     * @param messageAndComment 封装了发私信的用户和收信的对象id和内容
     * @return 返回影响数据的行数
     */
    int sendPrivateMessage(MessageAndComment messageAndComment);

    /**
     * 查询指定作品的评论
     * @param messageId 作品的id
     * @return 返回该作品的所有评论
     */
    List<MessageAndComment> selectCommentMessage(Integer messageId);

    /**
     * 根据用户的id查询该用户发的所有信息
     * @param sendId 发信人的id
     * @return 发送信息的所有集合
     */
    List<MessageAndComment> selectSendMessage(Integer sendId);

    /**
     * 查询指定用户接收的信息
     * @param receiveId 用户的id
     * @return 返回该用户接收的所有信息
     */
    List<MessageAndComment> selectReceiveMessage(Integer receiveId);

    /**
     * 删除指定id的信息
     * @param id 指定的id具有唯一性
     * @return 返回影响数据库的行数
     */
    int deleteMessageById(Integer id);
}
