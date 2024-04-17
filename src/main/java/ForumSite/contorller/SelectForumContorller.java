package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.service.SelectForumService;
import com.sun.deploy.net.HttpResponse;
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
public class SelectForumContorller {
    @Autowired
    SelectForumService selectForumService;
    @ApiOperation("获取所有的合法的贴子并返回 list<ForumText>集合")
    @GetMapping("/select/selectAllAllowForums")
    public void selectAllAllowForums(@ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        List<ForumText> list = selectForumService.selectAllAllowForum();
        model.addAttribute("AllForumList",list);
        response.setStatus(200);
    }

    @ApiOperation("获取自己已经发布的贴子")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户的id",name = "userId")})
    @GetMapping("/select/http://localhost:8080/")
    public void selectOwnForum(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        List<ForumText> list = selectForumService.selectOwnForum(userId);
        model.addAttribute("OwnForumList",list);
        response.setStatus(200);
    }
}
