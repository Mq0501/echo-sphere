package ForumSite.service;


import ForumSite.pojo.ForumText;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;

public interface SendForum {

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
     * 上传文本和视频
     * @param forumText 文本和视频信息
     * @param photo 视频对象
     * @param session 文本对象
     * @return false 上传失败  true 上传成功
     */
    boolean putForumTextAndVideo(ForumText forumText,MultipartFile photo, HttpSession session);

    /**
     * 定时任务器，用于计算输入的时间与当前的时间相差多少分钟并返回
     * @param time 当前时间的字符 形式：2024-04-16T09:11
     * @return 返回相差的分钟数
     */
    long getValueOfMinutesBetweenNowTime(String time);

    /**
     * 设置定时任务
     * @param forumText 要定时发送的内容
     */
    void setTimeTask(ForumText forumText);
}
