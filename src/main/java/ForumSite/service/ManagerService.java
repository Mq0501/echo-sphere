package ForumSite.service;

import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;

public interface ManagerService {

    /**
     * 分页查询所有用户
     * @param pageNumber 当前页数
     * @return 包含分页的信息
     */
    PageInfo<User> selectUserPage(int pageNumber);

    /**
     * 删除指定的用用户
     * @param userId 用户的id
     * @return 影响数据库的行数
     */
    int deleteUser(Integer userId);

    /**
     * 修改用户是否违规
     * @param userId 用户的id
     * @param isIllegal 是否违规
     * @return 影响数据库的行数
     *
     */
    int updateUserIsIllegal(Integer userId,String isIllegal);
}
