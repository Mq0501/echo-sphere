package ForumSite.service;


import ForumSite.pojo.ForumText;
import io.swagger.annotations.ApiParam;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.TimerTask;

public interface SendForumService {

    /**
     * 上传照片
     * @param photo 照片对象
     * @param session 域
     * @return false 上传失败  true 上传成功
     */
    boolean putForumPhoto(ForumText forumText,MultipartFile photo, HttpSession session);

    /**
     * 上传视频
     * @param forumText 视频信息
     * @param video 视频对象
     * @param session 域
     * @return false 上传失败  true 上传成功
     */
    boolean putForumVideo(ForumText forumText,MultipartFile video, HttpSession session);

    /**
     * 上传文本
     * @param forumText 文本信息
     * @return false 上传失败  true 上传成功
     */
    boolean putForumText(ForumText forumText);

    /**
     * 上传文本和图片
     * @param forumText 文本和图片信息
     * @param photo 图片对象
     * @param session 文本对象
     * @return false 上传失败  true 上传成功
     */
    boolean putForumTextAndPhoto(ForumText forumText,MultipartFile photo, HttpSession session);

    /**
     * 上传文本和视频
     * @param forumText 文本和视频信息
     * @param video 视频对象
     * @param session 文本对象
     * @return false 上传失败  true 上传成功
     */
    boolean putForumTextAndVideo(ForumText forumText,MultipartFile video, HttpSession session);


    /**
     * 定时任务器，用于计算输入的时间与当前的时间相差多少分钟并返回
     * @param time 当前时间的字符 形式：2024-04-16T09:11
     * @return 返回相差的分钟数
     */
    long getValueOfMinutesBetweenNowTime(String time);

    /**
     * 设置定时时间
     * @param userTime 定时的时间
     * @param forumId 被设置的贴子
     * @return 定时器的引用对象
     */
    TimerTask setTimeTask(String userTime,Integer forumId);

    /**
     * 将指定的贴子的定时时间设置为 0
     * @param forumId 指定贴子的 id
     */
    boolean marketForumTimeToZero(Integer forumId);

    /**
     * 设置新的时间
     * @param forumId 贴子的id
     * @param time 新的时间
     * @return 是否设置成功
     */
    boolean setNewTime(Integer forumId,String time);

    /**
     * 取消贴子的草稿状态
     * @param id 贴子的id
     * @return 返回影响数据库的行数
     */
    int cancelForumIsDraf(Integer id);

    /**
     * 修改贴子的点赞数、浏览量、收藏量、评论量
     * @param forumText 新的贴子对象
     * @return 影响数据库的行数
     */
    int updateForumText(ForumText forumText,Integer type,boolean isAdd,Integer userId);

    /**
     * 修改贴子
     * @param forum 被修改的贴子原有的信息
     * @return 影响数据库的行数
     */
    void updateForum(ForumText forum,MultipartFile file,HttpSession session,Integer isToHTML);

    String isPut(ForumText forumText);

    /**
     * 登录用户发图片
     */
    String sendForumPhoto(ForumText forumText, Integer topicId,MultipartFile photo,HttpSession session,Model model,HttpServletResponse response);

    /**
     * 登录用户发视频
     */
    String sendForumVideo(ForumText forumText,MultipartFile video,Integer topicId,HttpSession session,Model model,HttpServletResponse response);

    /**
     * 发文本
     */
    String sendForumText(ForumText forumText,Integer topicId,HttpSession session,HttpServletResponse response);

    /**
     * 发长文本
     */
    String sendForumTextAndPhoto(ForumText forumText,MultipartFile file,Integer topicId,HttpSession session,Model model,HttpServletResponse response);
}
