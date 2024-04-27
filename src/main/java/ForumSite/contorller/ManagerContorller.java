package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import ForumSite.service.MessageService;
import ForumSite.service.SelectForumService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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
    @DeleteMapping("/forumManager/deleteUser")
    public void deleteUser(@ApiParam("用户id") Integer[] userId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(userId != null){
            model.addAttribute("isSuccess",managerService.deleteUser(userId) != 0);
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
    public void updateUserMessage(Integer id, String nickname, String sex, @ApiParam(value = "头像") MultipartFile vatar, String introduce, String isIllegal, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response,@ApiIgnore("sesson") HttpSession session){
        if(nickname.length() <= 10 && sex.length() <= 1 && introduce.length() <= 200){
            User user = new User(null, nickname, null, null, sex, null, introduce, isIllegal);
            if(managerService.updateUserMessage(id,user,session,vatar)!=0){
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
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户昵称",name = "nickName",required = true)})
    @GetMapping("/forumManager/fuzzyQuery")
    public void fuzzyQuery(String nickName,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(nickName != null && !nickName.isEmpty()){
            model.addAttribute("fuzzyUserList",managerService.fuzzyQuery(nickName));
        }
        response.setStatus(200);
    }

    /**
     * 对作品的管理
     */
    @ApiOperation("分页查询已发布的贴子")
    @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true)
    @GetMapping("/forumManager/queryAllowForum")
    public String queryAllowForum(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        PageInfo<ForumText> page = managerService.selectForumManager(pageNumber,"0");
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
    @DeleteMapping("/forumManager/deleteForum")
    public void deleteForum(@ApiParam("贴子的id") Integer[] id, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        if(id != null){
            model.addAttribute("isSuccess",managerService.deleteForum(id) != 0);
        }
        response.setStatus(200);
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
            @ApiImplicitParam(value = "贴子id",name = "messageId",required = true),
    })
    @DeleteMapping("/forumManager/feedbackWillPutForum")
    public void feedbackWillPutForum(Integer messageId,Integer id,String content,@ApiIgnore("model") Model model, @ApiIgnore("session")HttpSession session, @ApiIgnore("response") HttpServletResponse response){
        if(content.length() <= 200){
            Integer Mid = (Integer)session.getAttribute("userId");
            User MidUser = managerService.selectUserById(Mid);
            User idUser = managerService.selectUserById(id);
            MessageAndComment feedback = new MessageAndComment(null,Mid,MidUser.getVatar(),MidUser.getNickname(),content,id,idUser.getVatar(),idUser.getNickname(),null,"0");
            messageService.sendMessage(feedback);  // 发送反馈信息
            messageService.deleteMessageById(messageId); // 删除贴子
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
            for (MessageAndComment m : page.getList()) {
                if(managerService.selectUserById(m.getSendId()).getVatar() != null){
                    m.setSendVatar(managerService.selectUserById(m.getSendId()).getVatar());
                }
                if(managerService.selectUserById(m.getReceiveId()).getVatar() != null){
                    m.setReceiveVatar(managerService.selectUserById(m.getReceiveId()).getVatar());
                }
            }
            model.addAttribute("page",page);  //分页的所有信息
        }
        response.setStatus(200);
        return "report";
    }

    @ApiOperation("查询指定id的贴子")
    @ApiImplicitParam(value = "贴子id",name = "forumId",required = true)
    @GetMapping("/forumManager/selectSpecialForumById")
    public void selectSpecialForumById(Integer forumId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(forumId != null){
            ForumText forum = selectForumService.selectForumById(forumId);
            model.addAttribute("forum",forum);
        }
        response.setStatus(200);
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

    @DeleteMapping("/forumManager/refuseReportMessage")
    public String refuseReportMessage(Integer messageId,String pageNumber,@ApiIgnore("response") HttpServletResponse response){
        if(messageService.deleteMessageById(messageId) != 0){
            // 拒收成功
            return "redirect:/forumManager/selectReportMessage?pageNumber=" + pageNumber;
        } else {
            //拒收失败
            return "redirect:/forumManager/selectReportMessage?pageNumber=" + pageNumber;
        }
    }
}
