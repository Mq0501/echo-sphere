package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.service.SendForum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;

@Service
public class SendForumImpl implements SendForum {

    @Autowired
    private ForumTextMapper forumTextMapper;

    @Override
    public boolean putForumPhoto(ForumText forumText,MultipartFile photo, HttpSession session) {
        boolean flag = true;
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
        //拼接文件的最终路径
        String finalPath = photoPath + File.separator + photoName;

        //将图片的路径添加到图片信息中
        forumText.setTextImgPath(finalPath);

        //实现文件上传
        try {
            photo.transferTo(new File(finalPath));
            if(forumTextMapper.sendForumPhoto(forumText) == 0)
                flag = false;  //上传失败
        } catch (IOException e) {
            flag = false;  //上传失败
            throw new RuntimeException(e);
        }
        return flag;
    }

    @Override
    public boolean putForumVideo(ForumText forumText, MultipartFile video, HttpSession session) {
        boolean flag = true;
        //获取视频的名字
        String videoName = video.getOriginalFilename();
        //获取ServletContext对象
        ServletContext servletContext = session.getServletContext();
        //获取当前工程下video目录的真实路径
        String videoPath = servletContext.getRealPath("video");
        //如果文件夹不存在，则创建对应的文件夹
        File file = new File(videoPath);
        if(!file.exists()){
            file.mkdir();
        }
        //拼接文件的最终路径
        String finalPath = videoPath + File.separator + videoName;

        //将图片的路径添加到视频信息中
        forumText.setTextVideoPath(finalPath);

        //实现文件上传
        try {
            video.transferTo(new File(finalPath));
            if(forumTextMapper.sendForumVideo(forumText) == 0)
                flag = false;  //上传失败
        } catch (IOException e) {
            flag = false;  //上传失败
            throw new RuntimeException(e);
        }
        return flag;
    }

    @Override
    public boolean putForumText(ForumText forumText) {
       if(forumTextMapper.sendForumText(forumText) != 0){
           return true;
       } else {
           return false;
       }
    }

    @Override
    public boolean putForumTextAndVideo(ForumText forumText, MultipartFile photo, HttpSession session) {
        boolean flag = true;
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
        //拼接文件的最终路径
        String finalPath = photoPath + File.separator + photoName;

        //将图片的路径添加到图片信息中
        forumText.setTextImgPath(finalPath);

        //实现文件上传
        try {
            photo.transferTo(new File(finalPath));
            if(forumTextMapper.sendForumTextAndPhoto(forumText) == 0)
                flag = false;  //上传失败
        } catch (IOException e) {
            flag = false;  //上传失败
            throw new RuntimeException(e);
        }
        return flag;
    }
}
