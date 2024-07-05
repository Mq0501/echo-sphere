package ForumSite.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Objects;
@ApiModel(value = "贴子类实体")
public class ForumText {
    @ApiModelProperty(value = "贴子id",name = "id")
    private Integer id;
    @ApiModelProperty(value = "发贴用户id",name = "userId")
    private Integer userId;
    @ApiModelProperty(value = "用户昵称",name = "userId")
    private String userNickname;
    @ApiModelProperty(value = "发贴用户头像",name = "sendUserVatar")
    private String sendUserVatar;
    @ApiModelProperty(value = "标题",name = "textTitle")
    private String textTitle;
    @ApiModelProperty(value = "文本内容",name = "text")
    private String text;
    @ApiModelProperty(value = "照片路径",name = "textImgPath")
    private String textImgPath;
    @ApiModelProperty(value = "视频路径",name = "textVideoPath")
    private String textVideoPath;
    @ApiModelProperty(value = "帖子的标签",name = "kindOfForumText")
    private String kindOfForumText;
    @ApiModelProperty(value = "是否为草稿('0' 没有 '1' 有)",name = "isDraft")
    private String isDraft;
    @ApiModelProperty(value = "定时时间",name = "time")
    private String time;
    @ApiModelProperty(value = "该帖子的发布时间",name = "putTime")
    private String putTime;
    @ApiModelProperty(value = "是否仅自己可见('0' 没有 '1' 有)",name = "isOnlyMe")
    private String isOnlyMe;
    @ApiModelProperty(value = "点赞数0",name = "likeCount")
    private int likeCount;
    @ApiModelProperty(value = "浏览量3",name = "viewCount")
    private int viewCount;
    @ApiModelProperty(value = "收藏量2",name = "collectionCount")
    private int collectionCount;
    @ApiModelProperty(value = "评论量1",name = "commentCount")
    private int commentCount;
    @ApiModelProperty(value = "是否没举报('0' 没有 '1' 有 '2' 待审核 '3' 审核不通过)",name = "isIllegal")
    private String isIllegal;
    @ApiModelProperty(value = "收藏标记,收藏的id",name = "collectionId")
    private Integer collectionId;
    @ApiModelProperty(value = "如果值，就表示当前用户收藏过该作品",name = "collectionForum")
    private Integer collectionForum;
    @ApiModelProperty(value = "如果有值，就表示当前用户点赞过该作品",name = "likeForumId")
    private Integer likeForumId;
    @ApiModelProperty(value = "值为该话题加入的贴子标题",name = "topicTitle")
    private String topicTitle;
    @ApiModelProperty(value = "值为该话题id",name = "topicId")
    private String topicId;
    @ApiModelProperty(value = "话题的最新时间",name = "maxTime")
    private String maxTime;

    public ForumText() {
    }

    public ForumText(Integer id, Integer userId, String userNickname, String sendUserVatar, String textTitle, String text, String textImgPath, String textVideoPath, String kindOfForumText, String isDraft, String time, String putTime, String isOnlyMe, int likeCount, int viewCount, int collectionCount, int commentCount, String isIllegal) {
        this.id = id;
        this.userId = userId;
        this.userNickname = userNickname;
        this.sendUserVatar = sendUserVatar;
        this.textTitle = textTitle;
        this.text = text;
        this.textImgPath = textImgPath;
        this.textVideoPath = textVideoPath;
        this.kindOfForumText = kindOfForumText;
        this.isDraft = isDraft;
        this.time = time;
        this.putTime = putTime;
        this.isOnlyMe = isOnlyMe;
        this.likeCount = likeCount;
        this.viewCount = viewCount;
        this.collectionCount = collectionCount;
        this.commentCount = commentCount;
        this.isIllegal = isIllegal;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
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

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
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
    public String getPutTime() {
        return putTime;
    }

    public void setPutTime(String putTime) {
        this.putTime = putTime;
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

    public String getSendUserVatar() {
        return sendUserVatar;
    }

    public void setSendUserVatar(String sendUserVatar) {
        this.sendUserVatar = sendUserVatar;
    }

    public String getUserNickname() {
        return userNickname;
    }

    public void setUserNickname(String userNickname) {
        this.userNickname = userNickname;
    }

    public Integer getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(Integer collectionId) {
        this.collectionId = collectionId;
    }

    public Integer getCollectionForum() {
        return collectionForum;
    }

    public void setCollectionForum(Integer collectionForum) {
        this.collectionForum = collectionForum;
    }

    public Integer getLikeForumId() {
        return likeForumId;
    }

    public void setLikeForumId(Integer likeForumId) {
        this.likeForumId = likeForumId;
    }

    public String getTopicTitle() {
        return topicTitle;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public String getMaxTime() {
        return maxTime;
    }

    public void setMaxTime(String maxTime) {
        this.maxTime = maxTime;
    }

    @Override
    public String toString() {
        return "ForumText{" +
                "id=" + id +
                ", userId=" + userId +
                ", userNickname='" + userNickname + '\'' +
                ", sendUserVatar='" + sendUserVatar + '\'' +
                ", textTitle='" + textTitle + '\'' +
                ", text='" + text + '\'' +
                ", textImgPath='" + textImgPath + '\'' +
                ", textVideoPath='" + textVideoPath + '\'' +
                ", kindOfForumText='" + kindOfForumText + '\'' +
                ", isDraft='" + isDraft + '\'' +
                ", time='" + time + '\'' +
                ", putTime='" + putTime + '\'' +
                ", isOnlyMe='" + isOnlyMe + '\'' +
                ", likeCount=" + likeCount +
                ", viewCount=" + viewCount +
                ", collectionCount=" + collectionCount +
                ", commentCount=" + commentCount +
                ", isIllegal='" + isIllegal + '\'' +
                ", collectionId=" + collectionId +
                ", collectionForum=" + collectionForum +
                ", likeForumId=" + likeForumId +
                ", topicTitle='" + topicTitle + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        ForumText forumText = (ForumText) object;
        return likeCount == forumText.likeCount && viewCount == forumText.viewCount && collectionCount == forumText.collectionCount && commentCount == forumText.commentCount && Objects.equals(id, forumText.id) && Objects.equals(userId, forumText.userId) && Objects.equals(sendUserVatar, forumText.sendUserVatar) && Objects.equals(textTitle, forumText.textTitle) && Objects.equals(text, forumText.text) && Objects.equals(textImgPath, forumText.textImgPath) && Objects.equals(textVideoPath, forumText.textVideoPath) && Objects.equals(kindOfForumText, forumText.kindOfForumText) && Objects.equals(isDraft, forumText.isDraft) && Objects.equals(time, forumText.time) && Objects.equals(putTime, forumText.putTime) && Objects.equals(isOnlyMe, forumText.isOnlyMe) && Objects.equals(isIllegal, forumText.isIllegal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, sendUserVatar, textTitle, text, textImgPath, textVideoPath, kindOfForumText, isDraft, time, putTime, isOnlyMe, likeCount, viewCount, collectionCount, commentCount, isIllegal);
    }
}
