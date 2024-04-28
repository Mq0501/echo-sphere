package ForumSite.service;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface CollectionService {
    /**
     * 增加收藏
     * @param collectUserId 收藏人id
     * @param collectedForumId 被收藏贴子id
     * @return 影响数据库的行数
     */
    int addCollection(Integer collectUserId,Integer collectedForumId);

    /**
     * 根据收藏列表的id删除指定收藏
     * @param id 收藏的id
     * @return 影响数据库的行数
     */
    int deleteCollection(Integer id,Integer userId);

    /**
     * 查询指定用户的收藏列表
     * @param userId 用户id
     * @return 返回 收藏作品的集合
     */
    List<ForumText> selectOwnCollection(Integer userId);
}
