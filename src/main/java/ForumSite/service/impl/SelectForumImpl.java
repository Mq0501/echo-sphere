package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import ForumSite.service.SelectForumService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.List;

@Service
public class SelectForumImpl implements SelectForumService {
    @Autowired
    ForumTextMapper forumTextMapper;

    @Override
    public PageInfo<ForumText> selectAllAllowForum(int pageSize,int pageNumber,HttpSession session) {
        PageHelper.startPage(pageNumber,pageSize); //每页显示 pageSize 条贴子信息
        Integer userId = (Integer) session.getAttribute("userId");
        //查询所有贴子
        List<ForumText> list = forumTextMapper.selectAllAllowForum(userId);
        PageInfo<ForumText> page = new PageInfo(list);
        return page;
    }

    @Override
    public List<ForumText> selectOwnForum(Integer userId) {
        return forumTextMapper.selectOwnForum(userId);
    }

    @Override
    public List<ForumText> selectDraftForum(Integer userId) {
        return forumTextMapper.selectOwnDraftForum(userId);
    }

    @Override
    public List<ForumText> selectNotPassForum(Integer userId) {
        return forumTextMapper.selectNotPassForum(userId);
    }

    @Override
    public List<ForumText> selectDraftWilhTimeLimitForum(Integer userId) {
        return forumTextMapper.selectOwnDraftWithTimeLimitForum(userId);
    }

    @Override
    public ForumText selectForumById(Integer id,Integer userId) {
        return forumTextMapper.selectForumById(id,userId);
    }

    @Override
    public List<ForumText> selectOwnWillPutForum(Integer userId) {
        return forumTextMapper.selectOwnWillPutForum(userId);
    }

    @Override
    public PageInfo<ForumText> fuzzyQueryForum(Integer pageNumber,String kindOfForum, String forumContent) {
        PageHelper.startPage(pageNumber,5); //每页显示 5 条贴子信息
        List<ForumText> list = forumTextMapper.fuzzyQueryForum(kindOfForum, forumContent);
        PageInfo<ForumText> page = new PageInfo(list);
        return page;
    }

    @Override
    public List<ForumText> fuzzyQueryForum(String kindOfForum, String forumContent) {
        List<ForumText> list = forumTextMapper.fuzzyQueryForum(kindOfForum, forumContent);
        return list;
    }

    @Override
    public List<ForumText> fuzzyQueryOwnForum(String kindOfForum, String forumContent, Integer userId) {
        return forumTextMapper.fuzzyQueryOwnForum(kindOfForum,forumContent,userId);
    }

    @Override
    public List<ForumText> selectOnyMe(Integer userId) {
        return forumTextMapper.selectOnlyMeForum(userId);
    }
}
