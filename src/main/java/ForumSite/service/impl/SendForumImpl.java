package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.service.SendForum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SendForumImpl implements SendForum {
    @Autowired
    private ForumTextMapper forumTextMapper;
}
