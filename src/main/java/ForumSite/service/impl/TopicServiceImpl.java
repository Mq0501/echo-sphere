package ForumSite.service.impl;

import ForumSite.mapper.TopicMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.Topic;
import ForumSite.pojo.User;
import ForumSite.service.TopicService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class TopicServiceImpl implements TopicService {
    @Autowired
    TopicMapper topicMapper;
    @Autowired
    TopicService topicService;

    @Override
    public int createTopic(String title, String introduce,Integer uid) {
        if(title != null && !title.isEmpty() && !introduce.isEmpty() && title.length() <= 10 && introduce.length() < 100) {
            Topic topic = new Topic();
            topic.setTitle(title);
            topic.setIntroduce(introduce);
            topic.setUserId(uid);
            topic.setIsCheckTopic("0");
            //将现在的时间添加到信息中
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            topic.setCreateTime(now.format(formatter));
            return topicMapper.createTopic(topic);
        }
        else
            return 0;
    }

    @Override
    public int participateTopic(Integer topicId, Integer userId) {
        if (topicId != null && userId != null) {
            return topicMapper.participateTopic(topicId,userId);
        }
        return 0;
    }

    @Override
    public int changeParticipateAndViewCount(Integer topicId, Integer type, boolean isAdd) {
        if(topicId != null){
            if(type == 0 && isAdd){
                return topicMapper.addTopicViewCount(topicId);
            } else if (type == 0) {
                return topicMapper.reduceTopicViewCount(topicId);
            } else if(type == 1 && isAdd){
                return topicMapper.addTopicParticipate(topicId);
            } else if(type == 1){
                return topicMapper.reduceTopicParticipate(topicId);
            }
        }
        return 0;
    }

    @Override
    public int removeUserOfThisTopic(Integer userId, Integer topicId) {
        if(userId != null && topicId != null){
            topicMapper.removeUserOfThisTopicTwo(userId,topicId);
            topicMapper.removeUserOfThisTopicThree(userId);
            return 1;
        }
        return 0;
    }

    @Override
    public int addForumToTopic(Integer topicId, Integer forumId,Integer userId) {
        if(topicId != null && forumId != null){
            return topicMapper.addForumToTopic(topicId,forumId,userId);
        }
        return 0;
    }

    @Override
    public int reomveForumFromTopic(Integer forumId) {
        if(forumId != null){
            topicMapper.reomveForumFromTopicOne(forumId);
            topicMapper.reomveForumFromTopicTwo(forumId);
            return 1;
        }
        return 0;
    }

    @Override
    public int deleteTopic(Integer[] topicId) {
        if(topicId != null){
            topicMapper.deleteTopic1(topicId);
            topicMapper.deleteTopic3(topicId);
            topicMapper.deleteTopic4(topicId);
        }
        return 0;
    }

    @Override
    public PageInfo<Topic> selectAllTopic(Integer pageNumber) {
        PageHelper.startPage(pageNumber,6);
        PageInfo<Topic> page = new PageInfo<>(topicMapper.selectAllTopic());
        return page;
    }

    @Override
    public List<ForumText> selectThisTopic(Integer topicId) {
        if(topicId != null){
            return topicMapper.selectThisTopic(topicId);
        }
        return null;
    }

    @Override
    public List<Topic> selectHighPartAndView() {
        return topicMapper.selectHighPartAndView();
    }

    @Override
    public int updateTopic(Integer topicId, String newIntroduce) {
        checkTopic(topicId,"0");
        return topicMapper.updateTopicIntroduce(topicId,newIntroduce);
    }

    @Override
    public List<Topic> fuzzySelectTopic(String content) {
        if(content != null && !content.isEmpty()){
            List<Topic> page = topicMapper.fuzzyqurty(content);
            return page;
        } else {
            return null;
        }
    }

    @Override
    public List<Topic> selectForumImgWithThreeForumImg(Integer beginId, Integer endId) {
        return topicMapper.selectForumImgWithThreeForumImg(beginId,endId);
    }

    @Override
    public List<User> selectAllUserOfThisTopic(Integer topicId) {
        if(topicId != null){
            return topicMapper.selectAllUserOfThisTopic(topicId);
        }
        return null;
    }

    @Override
    public List<Topic> selectHighViewAndParticipateForumImg() {
        return topicMapper.selectHighViewAndParticipateForumImg();
    }

    @Override
    public Topic selectOneTopicById(Integer topicId) {
        if(topicId != null){
            return topicMapper.selectOneTopicById(topicId);
        }
        return null;
    }

    @Override
    public List<Topic> selectAllUserParticateTopic(Integer userId) {
        if(userId != null){
            return topicMapper.selectAllUserParticateTopic(userId);
        }
        return null;
    }

    @Override
    public int selectUserIsParticipateThisTopic(Integer topicId, Integer userId) {
        if(topicId != null && userId != null){
            Map<String, String> map = null;
            map = topicMapper.selectUserIsParticipateThisTopic(topicId, userId);
            if(map != null){
                return 1;
            } else {
                return 0;
            }
        }
        return 0;
    }

    @Override
    public List<Topic> selectMyParticipateTopicImg(Integer id) {
        if(id != null){
            return topicMapper.selectMyParticipateTopicImg(id);
        } else {
            return null;
        }
    }

    @Override
    public int realUpdateTopicIntroduce(Integer topicId, String newIntroduce) {
        return topicMapper.realUpdateTopicIntroduce(topicId,newIntroduce);
    }

    @Override
    public void notAllownTopicIntorduce(Integer topicId) {
        topicService.checkTopic(topicId,"1");
        Topic topic = selectOneTopicById(topicId);
        if(topic.getIsCreate().equals("0")){  //未创建过
            topicService.deleteTopic(new Integer[]{topicId});  //审核不通过，删除
        } else {  //已经创建过，审核不通过，用原来的简介
            topicMapper.realUpdateTopicIntroduce(topicId,topic.getIntroduce());

        }
    }

    @Override
    public void allownTopicIntorduce(Integer topicId) {
        topicService.checkTopic(topicId,"1");
        Topic topic = selectOneTopicById(topicId);
        if(topic.getIsCreate().equals("0")){  //未创建过
            topicMapper.modifyIsCreate(topicId);  //审核通过，将状态改为已经创建
        } else {  //已经创建过，审核通过，用新的的简介
            topicMapper.realUpdateTopicIntroduce(topicId,topic.getTempIntroduce());
        }
    }

    @Override
    public int checkTopic(Integer topicId, String zt) {
        return topicMapper.checkTopic(topicId,zt);
    }

    @Override
    public PageInfo<Topic> selectAllCheckTopic(Integer pageNumber) {
        PageHelper.startPage(pageNumber,5);
        PageInfo<Topic> page = new PageInfo<>(topicMapper.selectAllCheckTopic());
        return page;
    }
}
