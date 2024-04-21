package ForumSite.contorller;

import ForumSite.pojo.MessageAndComment;
import ForumSite.service.MessageService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;

@Api(tags = "私信、评论、举报",description = " ")
@Controller
public class MessageContorller {
    @Autowired
    MessageService messageService;

    @ApiOperation("发私信")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "发送者的id",name = "sendId",required = true),
            @ApiImplicitParam(value = "接收者的id",name = "receiveId",required = true),
            @ApiImplicitParam(value = "发私信的内容",name = "content",required = true)
    })
    @PostMapping("/message/sendPersonMessage")
    public void sendPersonMessage(Integer sendId,Integer receiveId,String content,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        MessageAndComment messageAndComment = new MessageAndComment(null,sendId,content,receiveId,null,"0");
        if(!messageAndComment.getContext().isEmpty()){
            if(messageService.sendMessage(messageAndComment)!=0){
                //TODO 发送成功
            } else {
                //TODO 发送失败
            }
        }
        response.setStatus(200);
    }

    @ApiOperation("发评论")
        @ApiImplicitParams(value = {
                @ApiImplicitParam(value = "评论者的id",name = "sendId",required = true),
                @ApiImplicitParam(value = "被评论作品id",name = "receiveId",required = true),
                @ApiImplicitParam(value = "评论的内容",name = "content",required = true)
        })
        @PostMapping("/message/sendCommentMessage")
        public void sendCommentMessage(Integer sendId,Integer receiveId,String content,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
            MessageAndComment messageAndComment = new MessageAndComment(null,sendId,content,receiveId,null,"1");
        if(!messageAndComment.getContext().isEmpty()){
            if(messageService.sendMessage(messageAndComment)!=0){
                //TODO 发送成功
            } else {
                //TODO 发送失败
            }
        }
        response.setStatus(200);
    }

    @ApiOperation("发举报")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "举报人id",name = "Rid",required = true),
            @ApiImplicitParam(value = "被举报人id",name = "REDid",required = true),
            @ApiImplicitParam(value = "被举报贴子",name = "forumId",required = true),
            @ApiImplicitParam(value = "举报信息",name = "message",required = true),
    })
    @PostMapping("/message/reportForum")
    public void reportForum(Integer Rid,Integer REDid,Integer forumId,String message,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        MessageAndComment report = new MessageAndComment(null, Rid, message, REDid, null, "2");
        if(messageService.sendMessage(report) !=0 ){
            //TODO 成功
        } else {
            //TODO 失败
        }
        response.setStatus(200);
    }

    @ApiOperation("分页查询用户私信")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
            @ApiImplicitParam(value = "用户id",name = "userId",required = true),
    })
    @PostMapping("/message/selectPrivateMessage")
    public void selectPrivateMessage(Integer pageNumber,Integer userId, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        PageInfo<MessageAndComment> page = messageService.selectReceiveMessage(pageNumber,userId);
        model.addAttribute("privateMessage",page);
        response.setStatus(200);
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

    @ApiOperation("分页查询用户收到的举报信")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
            @ApiImplicitParam(value = "用户的id",name = "userId",required = true)
    })
    @PostMapping("/message/selectReportMessage")
    public void selectReportMessage(Integer pageNumber,Integer userId, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        PageInfo<MessageAndComment> page = messageService.selectReportMessage(pageNumber,userId);
        model.addAttribute("ReportMessage",page);
        response.setStatus(200);
    }
}
