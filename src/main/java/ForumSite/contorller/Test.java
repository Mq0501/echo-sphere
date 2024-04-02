package ForumSite.contorller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;

/**
 * ClassName:Test
 * Description:
 *
 * @Author:独酌
 * @Create:2024/4/2 15:21
 */
@Controller
public class Test {
    @RequestMapping("/contorller/test")
    public String test(@RequestParam("name") String n, HttpServletRequest request){
        request.setAttribute("name",n);
        return "success";
    }
}
