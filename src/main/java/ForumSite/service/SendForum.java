package ForumSite.service;


import ForumSite.pojo.ForumText;

public interface SendForum {
    /**
     * 发布帖子的方法
     * @param forumText 贴子的必要信息
     *        userId,textTitle,text,textImgPath,textVideoPath,kindOfForumText,
     *        isDraft,time,isOnlyMe,isIllegal
     * @return
     */
    boolean putForumText(ForumText forumText);
}
