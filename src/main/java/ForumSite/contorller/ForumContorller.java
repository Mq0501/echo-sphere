package ForumSite.contorller;

import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.MessageAndCommentMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.service.MessageService;
import ForumSite.service.SelectForumService;
import ForumSite.service.SendForumService;
import com.github.pagehelper.PageInfo;
import com.mysql.cj.xdevapi.Collection;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.*;

@Controller
@Api(tags = "帖子",description = " ")
public class ForumContorller {
    @Autowired
    MessageService messageService;
    @Autowired
    SelectForumService selectForumService;
    @Autowired
    FollowAndLikeMapper followAndLikeMapper;
    @Autowired
    MessageAndCommentMapper messageAndCommentMapper;

    @ApiOperation("无限滚动 ---- 前章")
    @GetMapping("/select/selectAllAllowForumsFirst")
    public String selectAllAllowForumsFirst(@ApiIgnore("session") HttpSession session, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        List<MessageAndComment> list1 = messageAndCommentMapper.selectMessageByReceiveIdNotReSendId(userId,"0");
        List<MessageAndComment> list2 = messageAndCommentMapper.selectMessageByReceiveId(userId, "2");
        for(MessageAndComment m1 : list1){
            if(m1.getCounts() != 0){
                model.addAttribute("isNotReadPrivateMessage","true");  //私信
            }
        }
        for(MessageAndComment m1 : list2){
            if(m1.getCounts() != 0){
                model.addAttribute("isNotReadReportMessage","true");  //举报信
            }
        }
        session.removeAttribute("topicId");
        //实现无限滚动 ---- 前章
        String isPut = (String) session.getAttribute("isPut");
        session.removeAttribute("isPut");
        PageInfo<ForumText> page = selectForumService.selectAllAllowForum(5,1,session);
        model.addAttribute("page",page);
        model.addAttribute("isPut",isPut);
        //粉丝的数量
        session.setAttribute("countOfFollowMe",followAndLikeMapper.selectCountOfFollowMe((Integer)session.getAttribute("userId")));
        //关注数
        session.setAttribute("countOfMyFollow",followAndLikeMapper.selectCountOfMyFollow((Integer)session.getAttribute("userId")));
        response.setStatus(200);
        return "homePage";
    }

    @ApiOperation("无限滚动 ---- 终章")
    @ApiImplicitParam(value = "要查看的页码",name = "pageNumber")
    @GetMapping("/select/selectAllAllowForumsLast")
    @ResponseBody
    public PageInfo<ForumText> selectAllAllowForumsLast(Integer pageNumber,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        PageInfo<ForumText> page = null;
        if(pageNumber != null){
            //实现无限滚动 ---- 终章
            page = selectForumService.selectAllAllowForum(5,pageNumber,session);
            response.setStatus(200);
            return page;
        }
        return page;
    }

    @ApiOperation("分页查询作品评论")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
            @ApiImplicitParam(value = "作品的id",name = "commentId",required = true),
            @ApiImplicitParam(value = "要获取评论的数量",name = "commentCount",required = true),
    })
    @PostMapping("/message/selectCommentMessage")
    @ResponseBody
    public PageInfo<MessageAndComment> selectCommentMessage(Integer pageNumber,Integer commentId,Integer commentCount, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        PageInfo<MessageAndComment> comment = null;
        if(pageNumber != null && commentId != null && commentCount != null){
            comment = messageService.selectCommentMessage(pageNumber,commentId,commentCount);
            response.setStatus(200);
            return comment;
        }
        return comment;
    }

    @ApiOperation("瀑布流 ---- 前章")
    @GetMapping("/select/selectAllAllowForumsWaterfallFirst")
    public String selectAllAllowForumsWaterfallFirst(@ApiIgnore("session") HttpSession session, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        //实现无限滚动 ---- 前章
        String isPut = (String) session.getAttribute("isPut");
        session.removeAttribute("isPut");
        PageInfo<ForumText> page = selectForumService.selectAllAllowForum(12,1,session);
        Collections.shuffle(page.getList());
        model.addAttribute("page",page);
        model.addAttribute("isPut",isPut);
        //粉丝的数量
        session.setAttribute("countOfFollowMe",followAndLikeMapper.selectCountOfFollowMe((Integer)session.getAttribute("userId")));
        //关注数
        session.setAttribute("countOfMyFollow",followAndLikeMapper.selectCountOfMyFollow((Integer)session.getAttribute("userId")));
        response.setStatus(200);
        return "hotPost";
    }

    @ApiOperation("瀑布流 ---- 终章")
    @ApiImplicitParam(value = "要查看的页码",name = "pageNumber")
    @GetMapping("/select/selectAllAllowForumsWaterfallLast")
    @ResponseBody
    public PageInfo<ForumText> selectAllAllowForumsWaterfallLast(Integer pageNumber,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        PageInfo<ForumText> page = null;
        if(pageNumber != null){
            //实现无限滚动 ---- 终章
            page = selectForumService.selectAllAllowForum(8,pageNumber,session);
            Collections.shuffle(page.getList());
            response.setStatus(200);
            return page;
        }
        return page;
    }
}
