package ForumSite.contorller;

import ForumSite.Util.FtpUtil;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Controller
@Api(tags = "辅助前端",description = " ")
public class HTML {
    @GetMapping("/open/{HTMLPagerName}")
    public String returnParamOfHTML(@PathVariable("HTMLPagerName") String HTMLPagerName){
        if(HTMLPagerName != null && !HTMLPagerName.isEmpty())
            return HTMLPagerName;
        else
            return "Login";
    }

    private final String IP = "http://123.57.144.143";
    @ApiOperation(value = "图片上传到网上接口",tags = "图片上传到网上接口")
    @PostMapping("/upFile/toServlet")
    @ResponseBody
    public String addImgToServlet(@ApiParam("文件太大的不行！！") MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String houzui = originalFilename.substring(originalFilename.lastIndexOf("."));
        String Name = UUID.randomUUID() + houzui;
        FtpUtil.uploadFile("/WEB_IMG",Name,file.getInputStream());
        return IP + "/WEB_IMG/" + Name;
    }
}
