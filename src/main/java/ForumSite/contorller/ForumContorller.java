package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.service.MessageService;
import ForumSite.service.SelectForumService;
import ForumSite.service.SendForumService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
@Api(tags = "帖子",description = " ")
public class ForumContorller {
    @Autowired
    MessageService messageService;
    @Autowired
    SelectForumService selectForumService;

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

    @ApiOperation("分页查询作品评论")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
            @ApiImplicitParam(value = "作品的id",name = "commentId",required = true)
    })
    @PostMapping("/message/selectCommentMessage")
    public void selectCommentMessage(Integer pageNumber,Integer commentId, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        PageInfo<MessageAndComment> page = messageService.selectCommentMessage(pageNumber,commentId);
        model.addAttribute("commentReceiveMessage",page);
        response.setStatus(200);
    }
}
