package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.service.SelectForumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SelectForumImpl implements SelectForumService {
    @Autowired
    ForumTextMapper forumTextMapper;

    @Override
    public List<ForumText> selectAllAllowForum() {
        return forumTextMapper.selectAllAllowForum();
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
    public List<ForumText> selectDraftWilhTimeLimitForum(Integer userId) {
        return forumTextMapper.selectOwnDraftWithTimeLimitForum(userId);
    }
}
