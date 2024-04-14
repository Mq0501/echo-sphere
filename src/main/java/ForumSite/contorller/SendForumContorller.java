package ForumSite.contorller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import java.io.File;

@Controller
public class SendForumContorller {
    @RequestMapping("/option/sendForumText")
    //这里的photo就是文件的属性的 name
    public void sendForumText(MultipartFile photo, HttpSession session){
        //获取照片的名字
        String photoName = photo.getOriginalFilename();
        //获取ServletContext对象
        ServletContext servletContext = session.getServletContext();
        //获取当前工程下photo目录的真实路径
        String photoPath = servletContext.getRealPath("photo");
        //如果文件夹不存在，则创建对应的文件夹
        File file = new File(photoPath);
        if(!file.exists()){
            file.mkdir();
        }


    }
}
