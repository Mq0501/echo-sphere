package ForumSite.pojo;

import java.util.Arrays;
import java.util.Objects;

public class Topic {
    private Integer id;  //话题id
    private String title;  //话题标题
    private String introduce; //话题简介
    private Integer participate;  //话题的参与度 就是参与该话题的用户的数量
    private Integer viewVolume;  //话题的浏览量
    private Integer forumId;  // 该话题的贴子id
    private String forumImg;  //该话题的贴子图片
    private String createTime;  //话题的创建时间
    private String[] imgs;  //话题图片
    private Integer i;
    private String isCreate; // 0 表示新创建的话题，1 表示已经创建过的话题
    private String tempIntroduce;  // 暂时的话题简介，将要修改的话题简介
    private int userId;  // 创建话题的人的id
    private String isCheckTopic;  // 0表示待审核的话题，1表示审核同通过的话题
    private User user; //用户信息

    public Topic() {
    }

    public Topic(Integer id, String title, String introduce, Integer participate, Integer viewVolume) {
        this.id = id;
        this.title = title;
        this.introduce = introduce;
        this.participate = participate;
        this.viewVolume = viewVolume;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getParticipate() {
        return participate;
    }

    public void setParticipate(Integer participate) {
        this.participate = participate;
    }

    public Integer getViewVolume() {
        return viewVolume;
    }

    public void setViewVolume(Integer viewVolume) {
        this.viewVolume = viewVolume;
    }

    public String getIntroduce() {
        return introduce;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public Integer getForumId() {
        return forumId;
    }

    public void setForumId(Integer forumId) {
        this.forumId = forumId;
    }

    public String getForumImg() {
        return forumImg;
    }

    public void setForumImg(String forumImg) {
        this.forumImg = forumImg;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String[] getImgs() {
        return imgs;
    }

    public void setImgs(String[] imgs) {
        this.imgs = imgs;
    }

    public Integer getI() {
        return i;
    }

    public void setI(Integer i) {
        this.i = i;
    }

    public String getIsCreate() {
        return isCreate;
    }

    public void setIsCreate(String isCreate) {
        this.isCreate = isCreate;
    }

    public String getTempIntroduce() {
        return tempIntroduce;
    }

    public void setTempIntroduce(String tempIntroduce) {
        this.tempIntroduce = tempIntroduce;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getIsCheckTopic() {
        return isCheckTopic;
    }

    public void setIsCheckTopic(String isCheckTopic) {
        this.isCheckTopic = isCheckTopic;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Topic{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", introduce='" + introduce + '\'' +
                ", participate=" + participate +
                ", viewVolume=" + viewVolume +
                ", forumId=" + forumId +
                ", forumImg='" + forumImg + '\'' +
                ", createTime='" + createTime + '\'' +
                ", imgs=" + Arrays.toString(imgs) +
                ", i=" + i +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Topic topic = (Topic) object;
        return Objects.equals(id, topic.id) && Objects.equals(title, topic.title) && Objects.equals(participate, topic.participate) && Objects.equals(viewVolume, topic.viewVolume);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, participate, viewVolume);
    }
}
