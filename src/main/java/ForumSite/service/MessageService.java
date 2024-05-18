package ForumSite.service;

import ForumSite.pojo.MessageAndComment;
import com.github.pagehelper.PageInfo;
import org.springframework.ui.Model;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;

public interface MessageService {
    /**
     * 发送信息
     * @param messageAndComment 封装了发私信的用户和收信的对象id和内容
     * @return 返回影响数据的行数
     */
    int sendMessage(MessageAndComment messageAndComment);

    /**
     * 查询指定作品的评论
     * @param messageId 作品的id
     * @return 返回该作品的所有评论
     */
    PageInfo<MessageAndComment> selectCommentMessage(Integer pageNumber,Integer messageId,Integer count);

    /**
     * 查询指定用户接收的私信
     * @param receiveId 用户的id
     * @return 返回该用户接收的所有信息
     */
    PageInfo<MessageAndComment> selectReceiveMessageOne(Integer pageNumber,Integer receiveId);

    /**
     * 分页查询 用户1发给用户2的所有私信
     * @param receiveId
     * @return
     */
    PageInfo<MessageAndComment> selectReceiveMessageTwo(Integer pageNumber,Integer receiveId,Integer sendId);

    /**
     * 查询指定用户的被举报信息
     * @param receiveId 用户id
     * @return 被举报的信息
     */
    PageInfo<MessageAndComment> selectReportMessage(Integer pageNumber,Integer receiveId);

    /**
     * 根据用户的id查询该用户发的所有信息
     * @param sendId 发信人的id
     * @return 发送信息的所有集合
     */
    List<MessageAndComment> selectSendMessage(Integer sendId);


    /**
     * 删除指定id的信息
     * @param id 指定的id具有唯一性
     * @return 返回影响数据库的行数
     */
    int deleteMessageById(Integer id,boolean isManager);

    /**
     * 删除指定用户发给登录用户的所有的私信
     * @return 影响数据的行数
     */
    int deleteMessageByUserId(Integer sendId,Integer receiveId,String flag);

    /**
     * 查询单独的信息对象
     * @param id 信息id
     * @return 返回信息的实例
     */
    MessageAndComment selectMessageById(Integer id);

    /**
     * 更新查看信息的时间
     * @param sendId 发送者id
     * @param reserveId 接收者id
     */
    int updateCheckTime(Integer sendId,Integer reserveId);

    /**
     * 登录用户发私信
     */
    void loginUserSendMessageSimple(Integer isNotice, Integer receiveId, String content, Integer fotumId,HttpSession session,Model model,HttpServletResponse response);

    /**
     * 首页发评论
     */
    void sendCommentSimple(Integer receiveId,String content,HttpSession session,Model model,HttpServletResponse response);

    void sendCommentInOwnCentry(Integer otherUserId,Integer receiveId,String content,HttpSession session,Model model,HttpServletResponse response);
}
