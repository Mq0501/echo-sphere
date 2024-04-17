package ForumSite.service;

import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;

public interface ManagerService {
    PageInfo<User> selectUserPage(int pageNumber);
}
