package ForumSite.service.impl;
import ForumSite.mapper.MessageAndCommentMapper;
import ForumSite.pojo.MessageAndComment;
import ForumSite.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {
    @Autowired
    MessageAndCommentMapper messageAndCommentMapper;

    @Override
    public int sendPrivateMessage(MessageAndComment messageAndComment) {
        //0 为私信
        messageAndComment.setFlag("0");
        return messageAndCommentMapper.sendMessage(messageAndComment);
    }

    @Override
    public List<MessageAndComment> selectCommentMessage(Integer messageId) {
        //1 为评论
        return messageAndCommentMapper.selectMessageByReceiveId(messageId, "1");
    }

    @Override
    public List<MessageAndComment> selectSendMessage(Integer sendId) {
        //0 为私信
        return messageAndCommentMapper.selectMessageBySendId(sendId, "0");
    }

    @Override
    public List<MessageAndComment> selectReceiveMessage(Integer receiveId) {
        //0 为私信
        return messageAndCommentMapper.selectMessageByReceiveId(receiveId, "0");
    }

    @Override
    public int deleteMessageById(Integer id) {
        return messageAndCommentMapper.deleteMessageByID(id);
    }
}
