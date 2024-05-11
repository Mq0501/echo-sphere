package ForumSite.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("用户的实体类")
public class User {
    @ApiModelProperty(value = "用户id",name = "id")
    private Integer id;
    @ApiModelProperty(value = "昵称",name = "nickname")
    private String nickname;
    @ApiModelProperty(value = "邮箱",name = "email")
    private String email;
    @ApiModelProperty(value = "密码",name = "password")
    private String password;
    @ApiModelProperty(value = "性别",name = "gender")
    private String gender;
    @ApiModelProperty(value = "头像地址路径",name = "vatar")
    private String vatar;
    @ApiModelProperty(value = "自我介绍",name = "introduce")
    private String introduce;
    @ApiModelProperty(value = "是否被举报('0' 没有 '1' 有)",name = "isIllegal")
    private String isIllegal;
    @ApiModelProperty(value = "最寻发布作品的时间",name = "maxPutTime")
    private String maxPutTime;

    @ApiModelProperty(value = "我是否关注他",name = "isFollowHe")
    private String isFollowHe;
    public User() {
    }

    public User(Integer id, String nickname, String email, String password, String gender, String vatar, String introduce, String isIllegal) {
        this.id = id;
        this.nickname = nickname;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.vatar = vatar;
        this.introduce = introduce;
        this.isIllegal = isIllegal;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getVatar() {
        return vatar;
    }

    public void setVatar(String vatar) {
        this.vatar = vatar;
    }

    public String getIntroduce() {
        return introduce;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public String getIsIllegal() {
        return isIllegal;
    }

    public void setIsIllegal(String isIllegal) {
        this.isIllegal = isIllegal;
    }

    public String getMaxPutTime() {
        return maxPutTime;
    }

    public void setMaxPutTime(String maxPutTime) {
        this.maxPutTime = maxPutTime;
    }

    public String getIsFollowHe() {
        return isFollowHe;
    }

    public void setIsFollowHe(String isFollowHe) {
        this.isFollowHe = isFollowHe;
    }


    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nickname='" + nickname + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", gender='" + gender + '\'' +
                ", vatar='" + vatar + '\'' +
                ", introduce='" + introduce + '\'' +
                ", isIllegal='" + isIllegal + '\'' +
                ", maxPutTime='" + maxPutTime + '\'' +
                ", isFollowHe='" + isFollowHe + '\'' +
                '}';
    }
}
