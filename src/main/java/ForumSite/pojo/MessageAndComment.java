package ForumSite.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Objects;

@ApiModel("私信和评论的实体类")
public class MessageAndComment {
    @ApiModelProperty(value = "该条私信或评论的id",name = "id")
    private Integer id;
    @ApiModelProperty(value ="发私信或评论的id",name = "sendId")
    private Integer sendId;
    @ApiModelProperty(value ="发私信或评论的用户头像",name = "sendVatar")
    private String sendVatar;
    @ApiModelProperty(value ="发私信或评论的用户昵称",name = "sendNickname")
    private String sendNickname;
    @ApiModelProperty(value = "私信或评论的内容",name = "context")
    private String context;
    @ApiModelProperty(value ="接收私信的用户 或 被评论的作品",name = "receiveId")
    private Integer receiveId;
    @ApiModelProperty(value ="接收私信或评论的用户头像",name = "receiveVatar")
    private String receiveVatar;
    @ApiModelProperty(value ="接收私信或评论的用户昵称",name = "receiveNickname")
    private String receiveNickname;
    @ApiModelProperty(value = "被举报的贴子id",name = "forumId")
    private Integer forumId;
    @ApiModelProperty(value = "贴子的图片",name = "forumImg")
    private String forumImg;
    @ApiModelProperty(value ="发送时间",name = "time")
    private String time;
    @ApiModelProperty(value ="标记 0 为私信 / 1 为评论 / 2 为举报信",name = "flag")
    private String flag;
    @ApiModelProperty(value ="查询举报时携带的被举报的贴子",name = "forumText")
    private ForumText forumText;
    @ApiModelProperty(value ="某个私信未读的条数",name = "counts")
    private Integer counts = 0;
    @ApiModelProperty(value ="私信的查看时间",name = "checkTime")
    private String checkTime;
    @ApiModelProperty(value ="违规类型",name = "typeOfViolation")
    private String typeOfViolation;

    public MessageAndComment() {
    }

    public MessageAndComment(Integer id, Integer sendId, String sendVatar,
                             String sendNickname, String context, Integer receiveId,
                             String receiveVatar, String receiveNickname, String time,
                             String flag,String typeOfViolation) {
        this.id = id;
        this.sendId = sendId;
        this.sendVatar = sendVatar;
        this.sendNickname = sendNickname;
        this.context = context;
        this.receiveId = receiveId;
        this.receiveVatar = receiveVatar;
        this.receiveNickname = receiveNickname;
        this.time = time;
        this.flag = flag;
        this.typeOfViolation = typeOfViolation;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSendId() {
        return sendId;
    }

    public void setSendId(Integer sendId) {
        this.sendId = sendId;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public Integer getReceiveId() {
        return receiveId;
    }

    public void setReceiveId(Integer receiveId) {
        this.receiveId = receiveId;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getSendVatar() {
        return sendVatar;
    }

    public void setSendVatar(String sendVatar) {
        this.sendVatar = sendVatar;
    }

    public String getReceiveVatar() {
        return receiveVatar;
    }

    public void setReceiveVatar(String receiveVatar) {
        this.receiveVatar = receiveVatar;
    }

    public String getSendNickname() {
        return sendNickname;
    }

    public void setSendNickname(String sendNickname) {
        this.sendNickname = sendNickname;
    }

    public String getReceiveNickname() {
        return receiveNickname;
    }

    public void setReceiveNickname(String receiveNickname) {
        this.receiveNickname = receiveNickname;
    }

    public Integer getForumId() {
        return forumId;
    }

    public void setForumId(Integer forumId) {
        this.forumId = forumId;
    }

    public ForumText getForumText() {
        return forumText;
    }

    public void setForumText(ForumText forumText) {
        this.forumText = forumText;
    }

    public Integer getCounts() {
        return counts;
    }

    public void setCounts(Integer counts) {
        this.counts = counts;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public String getForumImg() {
        return forumImg;
    }

    public void setForumImg(String forumImg) {
        this.forumImg = forumImg;
    }

    public String getTypeOfViolation() {
        return typeOfViolation;
    }

    public void setTypeOfViolation(String typeOfViolation) {
        this.typeOfViolation = typeOfViolation;
    }

    @Override
    public String toString() {
        return "MessageAndComment{" +
                "id=" + id +
                ", sendId=" + sendId +
                ", sendVatar='" + sendVatar + '\'' +
                ", sendNickname='" + sendNickname + '\'' +
                ", context='" + context + '\'' +
                ", receiveId=" + receiveId +
                ", receiveVatar='" + receiveVatar + '\'' +
                ", receiveNickname='" + receiveNickname + '\'' +
                ", forumId=" + forumId +
                ", forumImg='" + forumImg + '\'' +
                ", time='" + time + '\'' +
                ", flag='" + flag + '\'' +
                ", forumText=" + forumText +
                ", counts=" + counts +
                ", checkTime='" + checkTime + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        MessageAndComment that = (MessageAndComment) object;
        return Objects.equals(id, that.id) && Objects.equals(sendId, that.sendId) && Objects.equals(sendVatar, that.sendVatar) && Objects.equals(sendNickname, that.sendNickname) && Objects.equals(context, that.context) && Objects.equals(receiveId, that.receiveId) && Objects.equals(receiveVatar, that.receiveVatar) && Objects.equals(receiveNickname, that.receiveNickname) && Objects.equals(forumId, that.forumId) && Objects.equals(time, that.time) && Objects.equals(flag, that.flag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sendId, sendVatar, sendNickname, context, receiveId, receiveVatar, receiveNickname, forumId, time, flag);
    }
}
