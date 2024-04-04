package ForumSite.pojo;
public class User {
    private Integer id;
    private String nickname;
    private String email;
    private String password;
    private String gender;
    private String vatar;
    private String introduce;
    private String isIllegal;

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
                '}';
    }
}
