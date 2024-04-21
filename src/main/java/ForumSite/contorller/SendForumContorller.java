package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.service.ManagerService;
import ForumSite.service.SelectForumService;
import ForumSite.service.SendForumService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FastByteArrayOutputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;

@Controller
@Api(tags = "对帖子的操作")
public class SendForumContorller {
    @Autowired
    SendForumService sendForum;
    @Autowired
    SelectForumService selectForumService;
    private static Map<Integer, TimerTask> managerMap = new HashMap();
    @ApiOperation(value = "仅发送照片")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "发帖的信息(该项不填)",name = "forumText"),
            @ApiImplicitParam(value = "照片文件",name = "photo"),
    })
    @PostMapping("/option/sendForumPhoto")
    //这里的photo就是文件的属性的 name
    public String sendForumPhoto(ForumText forumText, MultipartFile photo, @ApiIgnore("session") HttpSession session, @ApiIgnore("model")Model model,@ApiIgnore("response") HttpServletResponse response) {
        if(sendForum.putForumPhoto(forumText,photo,session))  //上传图片
            model.addAttribute("isPut","true");  //成功
        else
            model.addAttribute("isPut", "false");  //失败
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){  //不是空字符串
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
        response.setStatus(200);
        return "homePage";
    }

    @ApiOperation(value = "仅发送视频")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "发帖的信息(该项不填)",name = "forumText"),
            @ApiImplicitParam(value = "视频文件",name = "video"),
    })
    @PostMapping("/option/sendForumVideo")
    public String sendForumVideo(ForumText forumText, MultipartFile video,@ApiIgnore("session") HttpSession session,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
        if(sendForum.putForumVideo(forumText,video,session))//上传视频
            model.addAttribute("isPut","true");  //成功
        else
            model.addAttribute("isPut", "false");  //失败
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
        response.setStatus(200);
        return "homePage";

    }

    @ApiOperation(value = "仅发送文本")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "发帖的信息(该项不填)",name = "forumText"),
    })
    @PostMapping("/option/sendForumText")
    public String sendForumText(ForumText forumText,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
        if(sendForum.putForumText(forumText))  //上传文本
            model.addAttribute("isPut","true");  //成功
        else
            model.addAttribute("isPut", "false");  //失败
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
        response.setStatus(200);
        return "homePage";
    }

    @ApiOperation(value = "仅发送照片和文本")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "发帖的信息(该项不填)",name = "forumText"),
            @ApiImplicitParam(value = "照片文件",name = "photo"),
    })
    @PostMapping("/option/sendForumTextAndPhoto")
    public String sendForumTextAndPhoto(ForumText forumText,MultipartFile photo,@ApiIgnore("session") HttpSession session,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
        if(sendForum.putForumTextAndPhoto(forumText,photo,session))  //上传图片和文本
            model.addAttribute("isPut","true");  //成功
        else
            model.addAttribute("isPut", "false");  //失败
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){
            managerMap.put(forumText.getId(),sendForum.setTimeTask(forumText.getTime(),forumText.getId()));
        }
        response.setStatus(200);
        return "homePage";
    }

    @ApiOperation(value = "取消定时发送")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "被取消的贴子id",name = "forumId",required = true),
    })
    @GetMapping("/option/cancelTiming")
    public void cancelTiming(Integer forumId,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        //由于定时任务在设置了定时时间后，即被标记为草稿，定时执行时，有标记为非草稿
        //因此，在这里只需要将时间更改为
        if(sendForum.marketForumTimeToZero(forumId)){
            //TODO 成功 就真的取消定时任务
            managerMap.get(forumId).cancel();  //取消定时
            managerMap.remove(forumId);  //删除对该定时任务的管理
            model.addAttribute("isSuccess","true");
        } else {
            //TODO 失败不取消定时任务
            model.addAttribute("isSuccess","false");
        }
        response.setStatus(200);
    }

    @ApiOperation(value = "重新设置定时发送")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "操作的贴子id",name = "forumId",required = true),
            @ApiImplicitParam(value = "重新设置的发送时间",name = "time",required = true),
    })
    @GetMapping("/option/overSetTimingTask")
    public void overSetTimingTask(Integer forumId,String time,@ApiIgnore("response")HttpServletResponse response){
        if(forumId != null && time != null && !time.isEmpty()) {
            managerMap.get(forumId).cancel();  //取消原来的定时任务
            managerMap.remove(forumId);  //从管理中删除
            //将数据库中的时间改为新的时间
            sendForum.setNewTime(forumId, time);
            //添加新的定时时间
            managerMap.put(forumId, sendForum.setTimeTask(time, forumId));
        }
        response.setStatus(200);
    }

    @ApiOperation(value = "发布草稿箱中的贴子")
    @ApiImplicitParam(value = "贴子id",name = "forumId",required = true)
    @GetMapping("/option/putOwnDraft")
    public void putOwnDraft(Integer forumId,@ApiIgnore("response")HttpServletResponse response){
        if(sendForum.cancelForumIsDraf(forumId) != 0){
            //成功
        } else {
            //失败
        }
        response.setStatus(200);
    }

    @ApiOperation("分页查询贴子")
    @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)
    @GetMapping("/select/selectAllAllowForums")
    @ResponseBody
    public PageInfo<ForumText> selectAllAllowForums(Integer pageNumber, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        if(pageNumber != null){
            //实现无限滚动
            PageInfo<ForumText> page = selectForumService.selectAllAllowForum(pageNumber);
            return page;
        }
        response.setStatus(200);
        return null;
    }

    @ApiOperation("查询用户发布的贴子")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户的id",name = "userId",required = true)})
    @GetMapping("/select/selectOwnForum")
    public void selectOwnForum(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        if(userId != null){
            List<ForumText> list = selectForumService.selectOwnForum(userId);
            model.addAttribute("OwnForumList",list);
        }
        response.setStatus(200);
    }

    @ApiOperation("查询用户的草稿和定时发布的贴子")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户的id",name = "userId",required = true)})
    @GetMapping("/select/selectOwnDraftForum")
    public void selectOwnDraftForum(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        if(userId != null) {
            List<ForumText> draftForum = selectForumService.selectDraftForum(userId);
            List<ForumText> draftWilhTimeLimit = selectForumService.selectDraftWilhTimeLimitForum(userId);
            model.addAttribute("draftForum",draftForum);
            model.addAttribute("draftWilhTimeLimit",draftWilhTimeLimit);
        }
        response.setStatus(200);
    }
}
