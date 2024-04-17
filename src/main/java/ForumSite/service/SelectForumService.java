package ForumSite.service;

import ForumSite.pojo.ForumText;

import java.util.List;

public interface SelectForumService {
    /**
     * 查询所有合法的贴子
     * @return 贴子所有信息的集合
     */
    List<ForumText> selectAllAllowForum();

    /**
     * 查询登录用户已经发布的贴子
     * @param userId 用户的id
     * @return 返回包含该用户发布的贴子的所有信息
     */
    List<ForumText> selectOwnForum(Integer userId);
}
