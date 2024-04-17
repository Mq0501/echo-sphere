package ForumSite.contorller;

import ForumSite.service.ManagerService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Api("后台管理API")
@Controller
public class ManagerContorller {
    @Autowired
    ManagerService managerService;
}
