package ForumSite.contorller;

import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Api(tags = "辅助前端跳转")
public class HTML {
    @RequestMapping("/FindPassword")
    public String h1(){
        return "FindPassword";
    }
    @RequestMapping("/focusPeople")
    public String h2(){
        return "focusPeople";
    }
    @RequestMapping("/homePage")
    public String h3(){
        return "homePage";
    }
    @RequestMapping("/Login")
    public String h4(){
        return "Login";
    }
    @RequestMapping("/message")
    public String h5(){
        return "message";
    }
    @RequestMapping("/money")
    public String h6(){
        return "money";
    }

    @RequestMapping("/notice")
    public String h7(){
        return "notice";
    }
    @RequestMapping("/PersonalCenter")
    public String h8(){
        return "PersonalCenter";
    }
    @RequestMapping("/SetNewUserMassage")
    public String h9(){
        return "SetNewUserMassage";
    }
    @RequestMapping("/tag")
    public String h10(){
        return "tag";
    }

    @RequestMapping("/tagTalent")
    public String h11(){
        return "tagTalent";
    }
    @RequestMapping("/talent")
    public String h12(){
        return "talent";
    }
    @RequestMapping("/topic")
    public String h13(){
        return "topic";
    }
    @RequestMapping("/backStage")
    public String h14(){
        return "backStage";
    }
}
