package ForumSite.service;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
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
    int deleteUser(Integer[] userId);

    /**
     * 修改用户是否违规
     * @param userId 用户的id
     * @param isIllegal 是否违规
     * @return 影响数据库的行数
     *
     */
    int updateUserIsIllegal(Integer userId,String isIllegal);

    /**
     * 根据用户的id查询用户对象
     * @param id 用户id
     * @return 一个用户对象
     */
    User selectUserById(Integer id);

    /**
     * 模糊查询
     * @param nickName 昵称
     * @return 所有符合条件的用户集合
     */
    PageInfo<User> fuzzyQuery(Integer pageNumber,String nickName);

    /**
     * 模糊查询
     * @param nickName 昵称
     * @return 所有符合条件的用户集合
     */
    List<User> fuzzyQuery(String nickName);

    /**
     * 修改用户的信息
     * @param userMessage 新的用户的信息
     * @return 影响数据哭的行数
     */
    int updateUserMessage(Integer id,User userMessage,HttpSession session,MultipartFile photo);

    /**
     * 查询贴子
     * @param type 查询的类型
     *             0 查询非违规、非审核、已发布的贴子
     *             1 查询违规、已发布的贴子
     *             2 查询审核、已发布的贴子
     * @return 符合要求的帖子的集合
     */
    PageInfo<ForumText> selectForumManager(Integer pageNumber,String type);

    /**
     * 根据指定的id删除贴子
     * @param ids 贴子的id
     * @return 影响数据库的行数
     */
    int deleteForum(Integer[] ids);

    /**
     * 根据指定的id改变作品的Illegal属性
     * @param id 作品的id
     * @param status 状态属性
     *               0 表示可以发布
     *               1 表示判定违规
     *               2 表示待审核
     * @return 影响数据库的行数
     */
    int updateStauts(Integer id,String status);

    /**
     * 分页查询所有举报数据
     * @return 返回举报数据的所有信息
     */
    PageInfo<MessageAndComment> selectReportMessage(int pageNumber);

    /**
     * 修改用户的头像
     * @param photo 头像文件
     * @return 图片的储存路径
     */
    String updataUserVatar(MultipartFile photo,HttpSession session,String oldPath,Integer UserId,String nickname);

    /**
     * 为前端的数据专门解析数据的方法
     * @param str 数据字符串
     * @return 返回int的数组
     */
    Integer[] getIntegetArrays(String str);

    PageInfo<ForumText> selectForumSuperManager(Integer pageNumber);
}
