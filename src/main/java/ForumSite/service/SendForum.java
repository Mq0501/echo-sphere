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
}
