package ForumSite.service;

import ForumSite.pojo.ForumText;

import java.util.List;

public interface SelectForumService {
    /**
     * 查询所有合法的贴子
     * @return 贴子所有信息的集合
     */
    List<ForumText> selectAllAllowForum();
}
