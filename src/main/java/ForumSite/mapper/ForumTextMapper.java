package ForumSite.mapper;

import ForumSite.pojo.ForumText;

public interface ForumTextMapper {
    /**
     * 发布贴子
     * @param forumText 帖子所包含的信息
     *        userId,textTitle,text,textImgPath,textVideoPath,kindOfForumText,
     *        isDraft,time,isOnlyMe,isIllegal
     * @return 返回影响数据库的行数
     */
    int putForumText(ForumText forumText);
}
