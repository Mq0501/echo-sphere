package ForumSite.service.impl;

import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import ForumSite.service.CollectionAndFollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CollectionAndFollowServiceImpl implements CollectionAndFollowService {
    @Autowired
    ForumTextMapper forumTextMapper;
    @Autowired
    FollowAndLikeMapper followAndLikeMapper;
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

    @Override
    public int addFollow(Integer userId, Integer followedUserId) {
        if(userId != null && followedUserId != null && followAndLikeMapper.selectFollowOne(userId,followedUserId) == null)
            return followAndLikeMapper.addFollow(userId,followedUserId);
        return 0;
    }

    @Override
    public int ddeleteFollow(Integer userId, Integer followedUserId) {
        if(userId != null && followedUserId != null){
            return followAndLikeMapper.ddeleteFollow(userId,followedUserId);
        }
        return 0;
    }


    @Override
    public int ddeleteFollowByUserId(Integer[] userId) {
        if(userId != null){
            return followAndLikeMapper.ddeleteFollowByUserId(userId);
        }
        return 0;
    }

    @Override
    public List<User> selectFollow(Integer userId) {
        if(userId != null){
            return followAndLikeMapper.selectFollow(userId);
        }
        return null;
    }
    @Override
    public List<User> selectFollowMe(Integer userId) {
        if(userId != null){
            return followAndLikeMapper.selectFollowMe(userId);
        }
        return null;
    }
}
