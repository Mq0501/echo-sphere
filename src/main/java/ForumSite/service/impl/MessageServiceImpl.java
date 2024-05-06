package ForumSite.service.impl;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.mapper.MessageAndCommentMapper;
import ForumSite.pojo.MessageAndComment;
import ForumSite.service.MessageService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {
    @Autowired
    MessageAndCommentMapper messageAndCommentMapper;
    @Autowired
    ForumTextMapper forumTextMapper;


    @Override
    public int sendMessage(MessageAndComment messageAndComment) {
        //添加时间
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        messageAndComment.setTime(now.format(formatter));
        //发信息
        return messageAndCommentMapper.sendMessage(messageAndComment);
    }

    @Override
    public PageInfo<MessageAndComment> selectCommentMessage(Integer pageNumber,Integer messageId,Integer count) {
        //1 为评论 查评论
        //开启分页查询
        PageHelper.startPage(pageNumber,count);
        List<MessageAndComment> list = messageAndCommentMapper.selectMessageByReceiveId(messageId, "1");
        PageInfo<MessageAndComment> info = new PageInfo(list);
        return info;
    }
    @Override
    public PageInfo<MessageAndComment> selectReceiveMessageOne(Integer pageNumber,Integer receiveId) {
        //0 为私信  查私信 出查询不重复的发信人用户
        //开启分页查询
        PageHelper.startPage(pageNumber,5);
        List<MessageAndComment> list = messageAndCommentMapper.selectMessageByReceiveIdNotReSendId(receiveId,"0");
        PageInfo<MessageAndComment> info = new PageInfo(list);
        return info;
    }

    @Override
    public PageInfo<MessageAndComment> selectReceiveMessageTwo(Integer pageNumber,Integer receiveId,Integer sendId) {
        PageHelper.startPage(pageNumber,5);
        //0 为私信  查私信 出查询不重复的发信人用户
        List<MessageAndComment> list = messageAndCommentMapper.selectMessageByReceiveIdAndSendId(receiveId,sendId,"0");
        PageInfo<MessageAndComment> info = new PageInfo(list);
        return info;
    }



    @Override
    public PageInfo<MessageAndComment> selectReportMessage(Integer pageNumber,Integer receiveId) {
        //2 为举报  查举报
        //开启分页查询
        PageHelper.startPage(pageNumber,5);
        List<MessageAndComment> list = messageAndCommentMapper.selectMessageByReceiveId(receiveId, "2");
        PageInfo<MessageAndComment> info = new PageInfo(list);
        return info;
    }

    @Override
    public List<MessageAndComment> selectSendMessage(Integer sendId) {
        //0 为私信
        return messageAndCommentMapper.selectMessageBySendId(sendId, "0");
    }


    @Override
    public int deleteMessageById(Integer id,boolean isManager) {
        if(isManager){
            MessageAndComment message = messageAndCommentMapper.selectMessageById(id);
            forumTextMapper.updateForumIllegalStatus(message.getForumId(),"0");
        }
        return messageAndCommentMapper.deleteMessageByID(id);
    }

    @Override
    public int deleteMessageByUserId(Integer sendId,Integer receiveId,String flag) {
        return messageAndCommentMapper.deleteMessageByUserID(sendId,receiveId,flag);
    }

    @Override
    public MessageAndComment selectMessageById(Integer id) {
        return messageAndCommentMapper.selectMessageById(id);
    }

    @Override
    public int updateCheckTime(Integer sendId, Integer reserveId) {
        //添加时间
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return messageAndCommentMapper.updateCheckTime(sendId,reserveId,now.format(formatter));
    }
}
