package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.service.SelectForumService;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import springfox.documentation.annotations.ApiIgnore;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Api(tags = "获取贴子数据的API")
@Controller
public class  SelectForumContorller {
    @Autowired
    SelectForumService selectForumService;
    @ApiOperation("获取所有的合法的贴子并分批次查询")
    @ApiImplicitParam(value = "当前的批次",name = "pageNumber",required = true)
    @GetMapping("/select/selectAllAllowForums")
    public void selectAllAllowForums(Integer pageNumber,@ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        if(pageNumber != null){
            //实现无限滚动
            PageInfo<ForumText> page = selectForumService.selectAllAllowForum(pageNumber);
            model.addAttribute("page",page);
        }
        response.setStatus(200);
    }

    @ApiOperation("获取自己已经发布的贴子")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户的id",name = "userId",required = true)})
    @GetMapping("/select/selectOwnForum")
    public void selectOwnForum(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        if(userId != null){
            List<ForumText> list = selectForumService.selectOwnForum(userId);
            model.addAttribute("OwnForumList",list);
        }
        response.setStatus(200);
    }

    @ApiOperation("获取自己的草稿和定时贴子")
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
