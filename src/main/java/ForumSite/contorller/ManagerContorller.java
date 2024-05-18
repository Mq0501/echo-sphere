package ForumSite.contorller;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.pojo.Topic;
import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import ForumSite.service.MessageService;
import ForumSite.service.SelectForumService;
import ForumSite.service.TopicService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.*;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.mail.Session;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Api(tags = "管理员",description = " ")
@Controller
public class ManagerContorller {
    @Autowired
    ManagerService managerService;
    @Autowired
    MessageService messageService;
    @Autowired
    SelectForumService selectForumService;
    @Autowired
    ForumTextMapper forumTextMapper;
    @Autowired
    TopicService topicService;
    /**
     * 对用户的管理
     */
    @ApiOperation("分页查询用户")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)})
    @GetMapping("/forumManager/selectAllUser")
    public String selectAllUser(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(pageNumber != null) {
            PageInfo<User> page = managerService.selectUserPage(pageNumber);
            model.addAttribute("page",page);
        }
        response.setStatus(200);
        return "UserManagement";
    }

    @ApiOperation("删除用户")
    @ApiImplicitParam(value = "用户id",name = "userId")
    @PostMapping("/forumManager/deleteUser")
    public void deleteUser(@RequestBody String userId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer[] user = managerService.getIntegetArrays(userId);
        if(userId != null){
            model.addAttribute("isSuccess",managerService.deleteUser(user) != 0);
        }
        response.setStatus(200);
    }

    @ApiOperation("取消用户违规")
    @ApiImplicitParam(value = "用户id",name = "userId",required = true)
    @GetMapping("/forumManager/updateUserIsNotIlleage")
    public void updateUserIsNotIlleage(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(userId != null){
            model.addAttribute("isSuccess",managerService.updateUserIsIllegal(userId,"0") != 0);
        }
        response.setStatus(200);
    }

    @ApiOperation("添加违规用户")
    @ApiImplicitParam(value = "用户id",name = "userId",required = true)
    @GetMapping("/forumManager/updateUserIsAlreadyIlleage")
    public void updateUserIsAlreadyIlleage(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(userId != null){
            model.addAttribute("isSuccess",managerService.updateUserIsIllegal(userId,"1") != 0);
        }
        response.setStatus(200);
    }

    @ApiOperation("修改用户信息")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "用户ID",name = "id"),
            @ApiImplicitParam(value = "昵称",name = "nickname"),
            @ApiImplicitParam(value = "性别",name = "sex"),
            @ApiImplicitParam(value = "自我介绍",name = "introduce"),
            @ApiImplicitParam(value = "是否合法(0合法/1不合法)",name = "isIllegal")
    })
    @PostMapping("/forumManager/updateUserMessage")
    public void updateUserMessage(Integer id, String nickname, String sex, String isllegal, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response,@ApiIgnore("sesson") HttpSession session){
        String sex1 = "1".equals(sex) ? "男" : "女";
        if(nickname.length() <= 10 && sex.length() <= 1){
            User user = new User(null, nickname, null, null, sex1, null, "", isllegal);
            if(managerService.updateUserMessage(id,user,session,null)!=0){
                //成功
                model.addAttribute("isPut","true");  //成功
            } else {
                //失败
                model.addAttribute("isPut", "false");  //失败
            }
        } else {
            //失败
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
    }

    @ApiOperation("模糊查询用户")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "用户昵称",name = "nickName",required = true),
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
    })
    @GetMapping("/forumManager/fuzzyQuery")
    @ResponseBody
    public PageInfo<User> fuzzyQuery(String nickName, Integer pageNumber, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        if(nickName != null && !nickName.isEmpty() && pageNumber != null){
            response.setStatus(200);
            return managerService.fuzzyQuery(pageNumber,nickName);
        } else {
            response.setStatus(200);
            return null;
        }
    }

    /**
     * 对作品的管理
     */
    @ApiOperation("分页查询所有贴子")
    @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)
    @GetMapping("/forumManager/queryAllowForum")
    public String queryAllowForum(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        PageInfo<ForumText> page = managerService.selectForumSuperManager(pageNumber);
        model.addAttribute("AllowForum",page);
        response.setStatus(200);
        return "InvitationManagement";
    }

    @ApiOperation("分页查询待审核的贴子")
    @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)
    @GetMapping("/forumManager/queryWillPutForum")
    public String queryWillPutForum(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        PageInfo<ForumText> page = managerService.selectForumManager(pageNumber,"2");
        model.addAttribute("WillPutForum",page);
        System.out.println(page.getSize());
        response.setStatus(200);
        return "audit";
    }

    @ApiOperation("分页查询被举报的贴子")
    @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)
    @GetMapping("/forumManager/queryIllegalForum")
    public String queryIllegalForum(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        PageInfo<ForumText> page = managerService.selectForumManager(pageNumber,"1");
        model.addAttribute("IllegalForum",page);
        response.setStatus(200);
        return "report";
    }

    @ApiOperation("删除贴子")
    @ApiImplicitParam(value = "贴子的id",name = "id")
    @PostMapping("/forumManager/deleteForum")
    public void deleteForum(@RequestBody String id, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        if(id != null){
            model.addAttribute("isSuccess",managerService.deleteForum(managerService.getIntegetArrays(id)) != 0);
            response.setStatus(200);
        }
    }

    @ApiOperation("审核通过贴子")
    @ApiImplicitParam(value = "贴子的id",name = "id",required = true)
    @GetMapping("/forumManager/updateForumStatus")
    public void updateForumStatus(Integer id,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(id != null){
            model.addAttribute("isSuccess",managerService.updateStauts(id,"0"));
        }
        response.setStatus(200);
    }

    @ApiOperation("审核反馈")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "反馈用户id",name = "id",required = true),
            @ApiImplicitParam(value = "反馈内容",name = "content",required = true),
            @ApiImplicitParam(value = "审核贴子id",name = "messageId",required = true),
    })
    @PostMapping("/forumManager/feedbackWillPutForum")
    public void feedbackWillPutForum(Integer messageId,Integer id,String content,@ApiIgnore("model") Model model, @ApiIgnore("session")HttpSession session, @ApiIgnore("response") HttpServletResponse response){
        if(content.length() <= 200){
            Integer Mid = (Integer)session.getAttribute("userId");
            User MidUser = managerService.selectUserById(Mid);
            User idUser = managerService.selectUserById(id);
            MessageAndComment feedback = new MessageAndComment(null,Mid,MidUser.getVatar(),MidUser.getNickname(),content,id,idUser.getVatar(),idUser.getNickname(),null,"0");
            messageService.sendMessage(feedback);  // 发送反馈信息
            managerService.updateStauts(messageId,"3");  //将贴子归为审核未通过
            forumTextMapper.updataIsDraft(messageId,"1");
            model.addAttribute("isPut","true");  //成功
        } else {
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
    }

    @ApiOperation("分页查询待处理举报消息")
    @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)
    @GetMapping("/forumManager/selectReportMessage")
    public String selectReportMessage(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(pageNumber != null){
            PageInfo<MessageAndComment> page = managerService.selectReportMessage(pageNumber);
            model.addAttribute("page",page);  //分页的所有信息
        }
        response.setStatus(200);
        return "report";
    }

    @ApiOperation("反馈举报")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "举报人id",name = "Rid",required = true),
            @ApiImplicitParam(value = "举报人内容",name = "RC",required = true),
            @ApiImplicitParam(value = "被举报人id",name = "REDid",required = true),
            @ApiImplicitParam(value = "被举报人内容",name = "REDC",required = true),
            @ApiImplicitParam(value = "当前页页码",name = "pageNumber",required = true),
    })
    @PostMapping("/forumManager/feedback")
    public String feedback(String pageNumber,Integer Rid, Integer REDid, String RC, String REDC, @ApiIgnore("model") Model model, @ApiIgnore("session")HttpSession session, @ApiIgnore("response") HttpServletResponse response){
        if(RC.length() <= 200 && REDC.length() <= 200){
            Integer id = (Integer)session.getAttribute("userId");
            User User = managerService.selectUserById(id);
            User User1 = managerService.selectUserById(Rid);
            User User2 = managerService.selectUserById(REDid);
            MessageAndComment feedbackR = new MessageAndComment(null,id,User.getVatar(),User.getNickname(),
                    RC,Rid,User1.getVatar(),User1.getNickname(),
                    null,"0");
            MessageAndComment feedbackRED = new MessageAndComment(null,id,User.getVatar(),User.getNickname(),
                    REDC,REDid,User2.getVatar(),User2.getNickname(),null,"0");
            messageService.sendMessage(feedbackR);
            messageService.sendMessage(feedbackRED);
            response.setStatus(200);
            model.addAttribute("isPut","true");  //成功
        } else {
            model.addAttribute("isPut","false");  //失败
        }
        return "redirect:/forumManager/selectReportMessage?pageNumber=" + pageNumber;
    }

    @ApiOperation("拒收举报")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "举报信的id",name = "messageId",required = true),
            @ApiImplicitParam(value = "当前页页码",name = "pageNumber",required = true),
    })

    @PostMapping("/forumManager/refuseReportMessage")
    public String refuseReportMessage(Integer messageId,String pageNumber,@ApiIgnore("response") HttpServletResponse response){
        if(messageService.deleteMessageById(messageId,true) != 0){
            // 拒收成功
            return "redirect:/forumManager/selectReportMessage?pageNumber=" + pageNumber;
        } else {
            //拒收失败
            return "redirect:/forumManager/selectReportMessage?pageNumber=" + pageNumber;
        }
    }

    @ApiOperation("模糊查询贴子（按标签）")
    @ApiImplicitParam(value = "搜索框的内容",name = "content")
    @PostMapping("/forumManager/fuzzySelectForum")
    @ResponseBody
    public PageInfo<ForumText> fuzzySelectForum(Integer pageNumber,String content,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        if(content == null){
            content = "??@%^%??@$??!@#%$##^$@%#";  //直接搜索，啥也查不出来
        }
        //模糊查询贴子  内容随意
        PageInfo<ForumText> forumList = selectForumService.fuzzyQueryForum(pageNumber,content,"??@%^%??@$??!@#%$##^$@%#");
        response.setStatus(200);
        return forumList;
    }

    @ApiOperation("创建话题")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "话题标题",name = "title"),
            @ApiImplicitParam(value = "话题简介",name = "introduce"),
    })
    @ResponseBody
    @PostMapping("/topic/addTopic")
    public void addTopic(String title,String introduce,@ApiIgnore("model") Model model){
        int topicId = topicService.createTopic(title, introduce);
        if(topicId != 0){
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
    }

    @ApiOperation("删除话题")
    @ApiImplicitParam(value = "话题id",name = "topicId")
    @ResponseBody
    @PostMapping("/topic/deleteTopic")
    public void deleteTopic(@RequestBody String topicId,@ApiIgnore("model") Model model){
        Integer[] integetArrays = managerService.getIntegetArrays(topicId);
        if(topicService.deleteTopic(integetArrays) != 0){
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
    }

    @ApiOperation("更改话题的简介")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "话题id",name = "topicId"),
            @ApiImplicitParam(value = "话题的新简介",name = "newIntroduce"),
    })
    @ResponseBody
    @PostMapping("/topic/updateTopic")
    public void updateTopic(Integer topicId,String newIntroduce,@ApiIgnore("model") Model model){
        if(topicService.updateTopic(topicId,newIntroduce) != 0){
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
    }

    @ApiOperation("查找所有话题")
    @GetMapping("/topic/selectAllTopic")
    public String selectAllTopic(Integer pageNumber,@ApiIgnore("model") Model model){
        PageInfo<Topic> topics = topicService.selectAllTopic(pageNumber);
        model.addAttribute("allTopic",topics);
        return "topicCenter";
    }

    @ApiOperation("通过话题的标题模糊查找话题")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "输入框内容",name = "content"),
    })
    @ResponseBody
    @PostMapping("/topic/fuzzySelectTopic")
    public List<Topic> fuzzySelectTopic(String content,@ApiIgnore("model") Model model){
        List<Topic> topic = null;
             topic = topicService.fuzzySelectTopic(content);
        if(topic != null){
            model.addAttribute("isSuccess","true");
           return topic;
        } else {
            model.addAttribute("isSuccess","false");
            return topic;
        }
    }

    @GetMapping("/manager/gotoBackStage")
    public String gotoBackStage(){
        return "backStage";
    }
}
