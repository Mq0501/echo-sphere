package ForumSite.contorller;

import ForumSite.pojo.ForumText;
import ForumSite.service.SelectForumService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

@Api(tags = "获取贴子数据的API")
@Controller
public class SelectForumContorller {
    @Autowired
    SelectForumService selectForumService;
    @ApiOperation("获取所有的合法的贴子并返回 list<ForumText>集合")
    @GetMapping("/select/selectAllAllowForums")
    public void selectAllAllowForums(@ApiIgnore("model") Model model){
        List<ForumText> list = selectForumService.selectAllAllowForum();
        model.addAttribute("userList",list);
    }
}
