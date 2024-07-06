package ForumSite.service;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import javax.servlet.http.HttpSession;
import java.util.List;

public interface SelectForumService {
    /**
     * 查询所有合法的贴子
     * @return 贴子所有信息的集合
     */
    PageInfo<ForumText> selectAllAllowForum(int pageSize,int pageNumber, HttpSession session);

    /**
     * 查询指定用户已经发布的贴子
     * @param userId 用户的id
     * @return 返回包含该用户发布的贴子的所有信息
     */
    List<ForumText> selectOwnForum(Integer userId);

    /**
     * 查询用户的草稿贴子
     * @param userId 用户的id
     * @return 返回包含该用户草稿和定时发送的所贴子的所有信息
     */
    List<ForumText> selectDraftForum(Integer userId);

    /**
     * 查询用户的审核未通过
     * @param userId 用户的id
     * @return 返回包含该用户草稿和定时发送的所贴子的所有信息
     */
    List<ForumText> selectNotPassForum(@Param("userId") Integer userId);

    /**
     * 查询用户的定时的贴子
     * @param userId 用户的id
     * @return 回包含该用户定时发送的贴子的所有信息
     */
    List<ForumText> selectDraftWilhTimeLimitForum(Integer userId);

    /**
     * 根据id查询指定的贴子
     * @param id 指定的id
     * @return 贴子的实类对象
     */
    ForumText selectForumById(Integer id,Integer userId);

    /**
     * 查询指定用户待审核的贴子
     * @param userId 用户的id
     * @return 返回待审核的所有贴子
     */
    List<ForumText> selectOwnWillPutForum(@Param("userId") Integer userId);

    /**
     * 模糊查询帖子
     * @param kindOfForum 贴子的标签
     * @param forumContent 贴子的内容
     * @return 符合条件的贴子的集合
     */
    PageInfo<ForumText> fuzzyQueryForum(Integer pageNumber,String kindOfForum,String forumContent);

    /**
     * 模糊查询帖子
     * @param kindOfForum 贴子的标签
     * @param forumContent 贴子的内容
     * @return 符合条件的贴子的集合
     */
    List<ForumText> fuzzyQueryForum(String kindOfForum,String forumContent);

    /**
     * 模糊查询特定用户的帖子
     * @param kindOfForum 贴子的标签
     * @param forumContent 贴子的内容
     * @return 符合条件的贴子的集合
     */
    List<ForumText> fuzzyQueryOwnForum(@Param("kindOfForum")String kindOfForum,@Param("forumContent")String forumContent,@Param("userId")Integer userId);

    /**
     * 查询仅自己可见的贴子
     * @param userId 登录用户的id
     * @return 返回仅自己可见的贴子集合
     */
    List<ForumText> selectOnyMe(Integer userId);
}
