package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.mapper.MessageAndCommentMapper;
import ForumSite.mapper.UserMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    UserMapper userMapper;
    @Autowired
    ForumTextMapper forumTextMapper;
    @Autowired
    MessageAndCommentMapper messageAndCommentMapper;

    @Override
    public PageInfo<User> selectUserPage(int pageNumber) {
        PageHelper.startPage(pageNumber,5); //每个页面显示 5 条用户信息
        //查询所有用户
        List<User> usersList = userMapper.selectAlluser();
        //navigatePages ：导航页数  上一页 2 3 4 下一页 导航页数为 3
        PageInfo<User> page = new PageInfo(usersList);
        return page;
    }

    @Override
    public int deleteUser(Integer userId) {
        return userMapper.deleteUser(userId);
    }

    @Override
    public int updateUserIsIllegal(Integer userId, String isIllegal) {
        return userMapper.updateUserisIllegal(userId,isIllegal);
    }

    @Override
    public User selectUserById(Integer id) {
        return userMapper.getUserById(id);
    }

    @Override
    public List<User> fuzzyQuery(String nickName) {
        return userMapper.fuzzySelect(nickName);
    }

    @Override
    public int updateUserMessage(User userMessage) {
        return userMapper.updateUserMassage(userMessage);
    }

    @Override
    public PageInfo<ForumText> selectForumManager(Integer pageNumber,String type) {
        PageHelper.startPage(pageNumber,5);
        List<ForumText> list = forumTextMapper.selectForumManager(type);
        PageInfo<ForumText> p = new PageInfo(list);
        return p;
    }

    @Override
    public int deleteForum(Integer[] ids) {
        return forumTextMapper.deleteForumManager(ids);
    }

    @Override
    public int updateStauts(Integer id, String status) {
        return forumTextMapper.updateForumIllegalStatus(id, status);
    }

    @Override
    public PageInfo<MessageAndComment> selectReportMessage(int pageNumber) {
        PageHelper.startPage(pageNumber,5); //每个页面显示 5 条用户信息
        //查询所有用户
        List<MessageAndComment> reportMessageList = messageAndCommentMapper.selectReportMessage();
        //navigatePages ：导航页数  上一页 2 3 4 下一页 导航页数为 3
        PageInfo<MessageAndComment> page = new PageInfo(reportMessageList);
        return page;
    }
}
