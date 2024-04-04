package ForumSite.mapper;

import ForumSite.pojo.User;

public interface UserMapper {
    public User getUserByEmail(String email);
}
