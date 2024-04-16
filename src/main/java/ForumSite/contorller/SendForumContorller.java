package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.service.SendForum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

@Controller
public class SendForumContorller {
    @Autowired
    SendForum sendForum;
    private final Map<Integer, TimerTask> managerMap = new HashMap();
    @RequestMapping("/option/sendForumPhoto")
    //这里的photo就是文件的属性的 name
    // 前端：<form th:action="@{/option/sendForumText}" method="post" enctype="multipart/form-data">
    public void sendForumPhoto(ForumText forumText, MultipartFile photo, HttpSession session) throws IOException {
        sendForum.putForumPhoto(forumText,photo,session);  //上传图片
        if(forumText.getTime() != null && !forumText.getTime().isEmpty()){  //不是空字符串
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
    }

    @RequestMapping("/option/sendForumVideo")
    public void sendForumVideo(ForumText forumText, MultipartFile video, HttpSession session){
        sendForum.putForumVideo(forumText,video,session);  //上传视频
        if(forumText.getTime() != null && !forumText.getTime().isEmpty()){
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
    }

    @RequestMapping("/option/sendForumText")
    public void sendForumText(ForumText forumText){
        sendForum.putForumText(forumText);  //上传文本
        if(forumText.getTime() != null && !forumText.getTime().isEmpty()){
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
    }

    @RequestMapping("/option/sendForumTextAndPhoto")
    public void sendForumTextAndPhoto(ForumText forumText,MultipartFile photo, HttpSession session){
        sendForum.putForumTextAndVideo(forumText,photo,session);  //上传图片和文本
        if(forumText.getTime() != null && !forumText.getTime().isEmpty()){
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
    }

    @RequestMapping("/option/cancelTiming")
    public void cancelTiming(Integer forumId){
        //由于定时任务在设置了定时时间后，即被标记为草稿，定时执行时，有标记为非草稿
        //因此，在这里只需要将时间更改为
        if(sendForum.marketForumTimeToZero(forumId)){
            //TODO 成功 就真的取消定时任务
            managerMap.get(forumId).cancel();  //取消定时
            managerMap.remove(forumId);  //删除对该定时任务的管理
        } else {
            //TODO 失败不取消定时任务
        }
    }

    @RequestMapping("/option/overSetTimingTask")
    public void overSetTimingTask(Integer forumId,String time){
        managerMap.get(forumId).cancel();  //取消原来的定时任务
        managerMap.remove(forumId);  //从管理中删除
        //将数据库中的时间改为新的时间
        sendForum.setNewTime(forumId,time);
        //添加新的定时时间
        managerMap.put(forumId,sendForum.setTimeTask(time,forumId));
    }
}
