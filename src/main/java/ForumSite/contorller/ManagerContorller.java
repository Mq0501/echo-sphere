package ForumSite.contorller;

import ForumSite.mapper.UserMapper;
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
    @ApiOperation("分页查询所有用户信息")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "当前页码",name = "pageNumber")})
    @GetMapping("/forumManager/selectAllUser")
    public void selectAllUser(Integer pageNumber,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(pageNumber != null) {
            PageInfo<User> page = managerService.selectUserPage(pageNumber);
            model.addAttribute("page",page);
        }
        response.setStatus(200);
    }

    @ApiOperation("删除指定用户")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户id",name = "userId")})
    @GetMapping("/forumManager/deleteUser")
    public void deleteUser(Integer userId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(userId != null){
            model.addAttribute("isSuccess",managerService.deleteUser(userId) != 0);
        }
        response.setStatus(200);
    }

    @ApiOperation("修改指定用户的违规情况 0 没有违规  1 违规")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "用户id",name = "userId"),
            @ApiImplicitParam(value = "修改用户是否违规(0 违规 1 不违规)",name = "isIlleage")
    })
    @GetMapping("/forumManager/updateUserIsIlleage")
    public void updateUserIsIlleage(Integer userId,String isIllegal,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(userId != null && isIllegal != null && (isIllegal.equals("0") || isIllegal.equals("1"))){
            model.addAttribute("isSuccess",managerService.updateUserIsIllegal(userId,isIllegal) != 0);
        }
        response.setStatus(200);
    }
}
