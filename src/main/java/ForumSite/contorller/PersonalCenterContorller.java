package ForumSite.contorller;

import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpSession;

@Api(tags = "个人管理中心",description = " ")
@Controller
public class PersonalCenterContorller {

    @Autowired
    ManagerService managerService;
    @GetMapping("/personalCenter/getCurrentUserMessage")
    public void getCurrentUserMessage(@ApiIgnore("model") Model model, @ApiIgnore("session")HttpSession session){
        Integer id = (Integer)session.getAttribute("userId");
        User user = managerService.selectUserById(id);
        model.addAttribute("currentUserMessage",user);
    }



    @ApiOperation("修改头像")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "用户id",name = "",required = true),
            @ApiImplicitParam(value = "更改头像",name = "",required = true)
    })
    @GetMapping("/personalCenter/updatePersonVatar")
    public void updatePersonVatar(Integer id,String nickname,String sex,String introduce,MultipartFile photo){

    }
}
