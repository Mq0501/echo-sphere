package ForumSite.contorller;

import ForumSite.pojo.MessageAndComment;
import ForumSite.service.MessageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;

@Api("私信和评论")
@Controller
public class MessageContorller {
    @Autowired
    MessageService messageService;

    @ApiOperation("发信息或评论")
    @ApiImplicitParam(value = "发信息的所有内容",name = "messageAndComment",required = true)
    @PostMapping("/message/sendMessage")
    public void sendMessage(MessageAndComment messageAndComment, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(messageAndComment != null && !messageAndComment.getContext().isEmpty()){
            // !=0 发送失败   == 0 发送成功
            model.addAttribute("isSuccess",messageService.sendPrivateMessage(messageAndComment));
        }
        response.setStatus(200);
    }

    @ApiOperation("查询用户收到的私信")
    @ApiImplicitParam(value = "该用户的信息",name = "userId",required = true)
    @PostMapping("/message/selectPrivateMessage")
    public void selectPrivateMessage(Integer userId, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(userId != null){
            model.addAttribute("userReceiveMessage",messageService.selectReceiveMessage(userId));
        }
        response.setStatus(200);
    }

    @ApiOperation("查询作品收到的评论")
    @ApiImplicitParam(value = "作品的id",name = "commentId",required = true)
    @PostMapping("/message/selectCommentMessage")
    public void selectCommentMessage(Integer commentId, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(commentId != null){
            model.addAttribute("commentReceiveMessage",messageService.selectReceiveMessage(commentId));
        }
        response.setStatus(200);
    }
}
