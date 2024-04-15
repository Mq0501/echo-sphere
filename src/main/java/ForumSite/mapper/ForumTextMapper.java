package ForumSite.mapper;

import ForumSite.pojo.ForumText;

public interface ForumTextMapper {
    /**
     * 向数据库中储存照片路径
     * @param forumText 照片的信息
     * @return 影响数据库的行数
     */
    int sendForumPhoto(ForumText forumText);

    /**
     * 向数据库中储存视频路径
     * @param forumText 视频的信息
     * @return 影响数据库的行数
     */
    int sendForumVideo(ForumText forumText);

    /**
     * 向数据库中储存文章
     * @param forumText 文章的信息
     * @return 影响数据库的行数
     */
    int sendForumText(ForumText forumText);

    /**
     * 向数据库中储存文章和图片
     * @param forumText 文章和图片信息
     * @return 影响数据库的行数
     */
    int sendForumTextAndPhoto(ForumText forumText);
}
