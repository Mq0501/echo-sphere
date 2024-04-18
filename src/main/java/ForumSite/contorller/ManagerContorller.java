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
import org.springframework.web.bind.annotation.PostMapping;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;

@Api(tags = "后台管理API")
@Controller
public class ManagerContorller {
    @Autowired
    ManagerService managerService;

    /**
     * 对用户的管理
     */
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

    @ApiOperation("修改用户的信息")
    @ApiImplicitParam(value = "用户更新后的信息的内容",name = "userMessage")
    @PostMapping("/forumManager/updateUserMessage")
    public void updateUserMessage(User userMessage,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(userMessage != null){
            model.addAttribute("isSuccess",managerService.updateUserMessage(userMessage));
        }
        response.setStatus(200);
    }

    @ApiOperation("根据昵称模糊查询用户")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "用户昵称",name = "nickName")})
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
    @ApiOperation("查询所有指定类型的贴子")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "要查询的类型(0 非违规、非草稿、已发布 / 1 违规、已发布 / 2 待审核)",name = "type")})
    @GetMapping("/forumManager/queryAllowForum")
    public void queryAllowForum(String type,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(type != null && (type.equals("0") || type.equals("1") || type.equals("2"))){
            model.addAttribute("orderTypeForum",managerService.selectForumManager(type));
        }
        response.setStatus(200);
    }

    @ApiOperation("删除指定的贴子")
    @ApiImplicitParams(value = {@ApiImplicitParam(value = "贴子的id",name = "id")})
    @GetMapping("/forumManager/deleteForum")
    public void deleteForum(Integer id,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(id != null){
            model.addAttribute("isSuccess",managerService.deleteForum(id) != 0);
        }
        response.setStatus(200);
    }

    @ApiOperation("修改指定贴子的状态")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "贴子的id",name = "id"),
            @ApiImplicitParam(value = "帖子的状态(0 可发布 /  1 判定违规 / 2 待审核)",name = "status"),
    })
    @GetMapping("/forumManager/updateForumStatus")
    public void updateForumStatus(Integer id,String status,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(id != null){
            model.addAttribute("isSuccess",managerService.updateStauts(id,status));
        }
        response.setStatus(200);
    }
}
