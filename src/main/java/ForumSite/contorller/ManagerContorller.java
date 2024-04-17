package ForumSite.contorller;

import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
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

@Api(tags = "后台管理API")
@Controller
public class ManagerContorller {
    @Autowired
    ManagerService managerService;
    @ApiOperation("查询所有用户信息")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "当前页码",name = "pageNumber")})
    @GetMapping("/forumManager/selectAllUser")
    public void selectAllUser(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(pageNumber != null) {
            PageInfo<User> page = managerService.selectUserPage(pageNumber);
            model.addAttribute("page",page);
        }
        response.setStatus(200);
    }
}
