package ForumSite.service;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;

import java.util.List;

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

    /**
     * 模糊查询
     * @param nickName 昵称
     * @return 所有符合条件的用户集合
     */
    List<User> fuzzyQuery(String nickName);

    /**
     * 查询贴子
     * @param type 查询的类型
     *             0 查询非违规、非审核、已发布的贴子
     *             1 查询违规、已发布的贴子
     *             2 查询审核、已发布的贴子
     * @return 符合要求的帖子的集合
     */
    List<ForumText> selectForumManager(String type);
}
