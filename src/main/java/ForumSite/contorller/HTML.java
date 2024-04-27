package ForumSite.contorller;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@Api(tags = "辅助前端跳转",description = " ")
public class HTML {
    @GetMapping("/open/{HTMLPagerName}")
    public String returnParamOfHTML(@PathVariable("HTMLPagerName") String HTMLPagerName){
        if(HTMLPagerName != null && !HTMLPagerName.isEmpty())
            return HTMLPagerName;
        else
            return "Login";
    }
}
