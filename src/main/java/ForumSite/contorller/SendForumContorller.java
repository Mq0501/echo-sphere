package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.service.SendForum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Timer;

@Controller
public class SendForumContorller {
    @Autowired
    SendForum sendForum;
    @RequestMapping("/option/sendForumPhoto")
    //这里的photo就是文件的属性的 name
    // 前端：<form th:action="@{/option/sendForumText}" method="post" enctype="multipart/form-data">
    public void sendForumPhoto(ForumText forumText, MultipartFile photo, HttpSession session) throws IOException {
        String time = forumText.getTime();
        if(!time.isEmpty()){
            sendForum.setTimeTask(forumText);
        }
        sendForum.putForumPhoto(forumText,photo,session);  //上传图片
    }

    @RequestMapping("/option/sendForumVideo")
    public void sendForumVideo(ForumText forumText, MultipartFile video, HttpSession session){
        String time = forumText.getTime();
        if(!time.isEmpty()){
            sendForum.setTimeTask(forumText);
        }
        sendForum.putForumVideo(forumText,video,session);  //上传视频
    }

    @RequestMapping("/option/sendForumText")
    public void sendForumText(ForumText forumText){
        String time = forumText.getTime();
        if(!time.isEmpty()){
            sendForum.setTimeTask(forumText);
        }
        sendForum.putForumText(forumText);  //上传文本
    }

    @RequestMapping("/option/sendForumTextAndPhoto")
    public void sendForumTextAndPhoto(ForumText forumText,MultipartFile photo, HttpSession session){
        String time = forumText.getTime();
        if(!time.isEmpty()){
            sendForum.setTimeTask(forumText);
        }
        sendForum.putForumTextAndVideo(forumText,photo,session);  //上传图片和文本
    }
}
