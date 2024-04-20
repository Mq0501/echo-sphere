package ForumSite.contorller;

import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.multipart.MultipartFile;

@Api(tags = "个人管理中心")
@Controller
public class PersonalCenterContorller {
    @GetMapping("/personalCenter/updatePersonVatar")
    public void updatePersonVatar(Integer id, MultipartFile photo){

    }
}
