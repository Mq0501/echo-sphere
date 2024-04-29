package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.service.CollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CollectionServiceImpl implements CollectionService {
    @Autowired
    ForumTextMapper forumTextMapper;
    @Override
    public int addCollection(Integer collectUserId, Integer collectedForumId) {
        Map<String, Object> map = forumTextMapper.selectIsAlreadyCollection(collectUserId, collectedForumId);
        if(map == null || map.isEmpty()){
            return forumTextMapper.addCollection(collectUserId,collectedForumId);
        }
        return 0;
    }

    @Override
    public int deleteCollection(Integer id,Integer userId) {
        return forumTextMapper.deleteCollection(id,userId);
    }

    @Override
    public List<ForumText> selectOwnCollection(Integer userId) {
        return forumTextMapper.selectOwnCollection(userId);
    }
}
