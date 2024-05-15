package ForumSite.service.impl;

import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import ForumSite.service.CollectionAndFollowService;
import ForumSite.service.SendForumService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class CollectionAndFollowServiceImpl implements CollectionAndFollowService {
    @Autowired
    ForumTextMapper forumTextMapper;
    @Autowired
    FollowAndLikeMapper followAndLikeMapper;
    @Autowired
    SendForumService sendForumService;
    @Override
    public int addCollection(Integer collectUserId, Integer collectedForumId) {
        Map<String, Object> map = forumTextMapper.selectIsAlreadyCollection(collectUserId, collectedForumId);
        if(map == null || map.isEmpty()){
            sendForumService.updateForumText(forumTextMapper.selectForumByForumId(collectedForumId),2,true,null);
            return forumTextMapper.addCollection(collectUserId,collectedForumId);
        }
        return 0;
    }

    @Override
    public int deleteCollection(Integer id,Integer userId) {
        sendForumService.updateForumText(forumTextMapper.selectForumByForumId(id),2,false,null);
        return forumTextMapper.deleteCollection(id,userId);
    }

    @Override
    public List<ForumText> selectOwnCollection(Integer userId) {
        return forumTextMapper.selectOwnCollection(userId);
    }

    @Override
    public int addFollow(Integer userId, Integer followedUserId) {
        User user = followAndLikeMapper.selectFollowOne(userId, followedUserId);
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
    public PageInfo<User> selectFollow(Integer userId,Integer pageNumber) {
        PageHelper.startPage(pageNumber,6);
        if(userId != null){
            List<User> users = followAndLikeMapper.selectFollow(userId);
            PageInfo<User> page = new PageInfo<>(users);
            return page;
        }
        return null;
    }
    @Override
    public PageInfo<User> selectFollowMe(Integer userId, Integer pageNumber) {
        PageHelper.startPage(pageNumber,8);
        if(userId != null){
            List<User> users = followAndLikeMapper.selectFollowMe(userId);
            PageInfo<User> page = new PageInfo<>(users);
            return page;
        }
        return null;
    }
    @Override
    public boolean selectFollowByUserIdAndFollowedUserId(Integer userId, Integer followedUserId) {
        return followAndLikeMapper.selectFollowByUserIdAndFollowedUserId(userId,followedUserId) != null;
    }

    @Override
    public List<User> queryFuzzyMyFollowUser(Integer userId, String centont) {
        if(centont != null && userId != null && !Objects.equals(centont, "")){
            List<User> users = followAndLikeMapper.fuzzyQueryFollow(userId, centont);
            return users;
        } else {
            return null;
        }
    }

    @Override
    public List<User> queryFuzzyMyFollowMe(Integer userId, String centont) {
        if(centont != null && userId != null && !Objects.equals(centont, "")){
            return followAndLikeMapper.fuzzyQueryFollowMe(userId,centont);
        } else {
            return null;
        }
    }

    @Override
    public int deleteLikeLine(Integer id) {
        return followAndLikeMapper.deleteLikeLin(id);
    }
}
