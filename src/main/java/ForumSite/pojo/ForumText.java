package ForumSite.pojo;

import java.util.Objects;

public class ForumText {
    private Integer id;
    private Integer userId;
    private String textTitle;
    private String test;
    private String textImgPath;
    private String textVideoPath;
    private String kindOfForumText;
    private String isDraft;
    private String time;
    private String isOnlyMe;
    private int likeCount;
    private int viewCount;
    private int collectionCount;
    private int commentCount;
    private String isIllegal;

    public ForumText() {
    }

    public ForumText(Integer id, Integer userId, String textTitle, String test,
                     String textImgPath, String textVideoPath, String kindOfForumText,
                     String isDraft, String time, String isOnlyMe, int likeCount,
                     int viewCount, int collectionCount, int commentCount, String isIllegal) {
        this.id = id;
        this.userId = userId;
        this.textTitle = textTitle;
        this.test = test;
        this.textImgPath = textImgPath;
        this.textVideoPath = textVideoPath;
        this.kindOfForumText = kindOfForumText;
        this.isDraft = isDraft;
        this.time = time;
        this.isOnlyMe = isOnlyMe;
        this.likeCount = likeCount;
        this.viewCount = viewCount;
        this.collectionCount = collectionCount;
        this.commentCount = commentCount;
        this.isIllegal = isIllegal;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getTextTitle() {
        return textTitle;
    }

    public void setTextTitle(String textTitle) {
        this.textTitle = textTitle;
    }

    public String getTest() {
        return test;
    }

    public void setTest(String test) {
        this.test = test;
    }

    public String getTextImgPath() {
        return textImgPath;
    }

    public void setTextImgPath(String textImgPath) {
        this.textImgPath = textImgPath;
    }

    public String getTextVideoPath() {
        return textVideoPath;
    }

    public void setTextVideoPath(String textVideoPath) {
        this.textVideoPath = textVideoPath;
    }

    public String getKindOfForumText() {
        return kindOfForumText;
    }

    public void setKindOfForumText(String kindOfForumText) {
        this.kindOfForumText = kindOfForumText;
    }

    public String getIsDraft() {
        return isDraft;
    }

    public void setIsDraft(String isDraft) {
        this.isDraft = isDraft;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getIsOnlyMe() {
        return isOnlyMe;
    }

    public void setIsOnlyMe(String isOnlyMe) {
        this.isOnlyMe = isOnlyMe;
    }

    public int getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void setViewCount(int viewCount) {
        this.viewCount = viewCount;
    }

    public int getCollectionCount() {
        return collectionCount;
    }

    public void setCollectionCount(int collectionCount) {
        this.collectionCount = collectionCount;
    }

    public int getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(int commentCount) {
        this.commentCount = commentCount;
    }

    public String getIsIllegal() {
        return isIllegal;
    }

    public void setIsIllegal(String isIllegal) {
        this.isIllegal = isIllegal;
    }

    @Override
    public String toString() {
        return "ForumText{" +
                "id=" + id +
                ", userId=" + userId +
                ", textTitle='" + textTitle + '\'' +
                ", test='" + test + '\'' +
                ", textImgPath='" + textImgPath + '\'' +
                ", textVideoPath='" + textVideoPath + '\'' +
                ", kindOfForumText='" + kindOfForumText + '\'' +
                ", isDraft='" + isDraft + '\'' +
                ", time='" + time + '\'' +
                ", isOnlyMe='" + isOnlyMe + '\'' +
                ", likeCount=" + likeCount +
                ", viewCount=" + viewCount +
                ", collectionCount=" + collectionCount +
                ", commentCount=" + commentCount +
                ", isIllegal='" + isIllegal + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        ForumText forumText = (ForumText) object;
        return likeCount == forumText.likeCount && viewCount == forumText.viewCount && collectionCount == forumText.collectionCount && commentCount == forumText.commentCount && Objects.equals(id, forumText.id) && Objects.equals(userId, forumText.userId) && Objects.equals(textTitle, forumText.textTitle) && Objects.equals(test, forumText.test) && Objects.equals(textImgPath, forumText.textImgPath) && Objects.equals(textVideoPath, forumText.textVideoPath) && Objects.equals(kindOfForumText, forumText.kindOfForumText) && Objects.equals(isDraft, forumText.isDraft) && Objects.equals(time, forumText.time) && Objects.equals(isOnlyMe, forumText.isOnlyMe) && Objects.equals(isIllegal, forumText.isIllegal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, textTitle, test, textImgPath, textVideoPath, kindOfForumText, isDraft, time, isOnlyMe, likeCount, viewCount, collectionCount, commentCount, isIllegal);
    }
}
