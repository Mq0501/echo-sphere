package ForumSite.service.impl;

import ForumSite.Util.FtpUtil;
import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import ForumSite.service.SendForumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class SendForumImpl implements SendForumService {

    @Autowired
    private ForumTextMapper forumTextMapper;
    @Autowired
    private FollowAndLikeMapper followAndLikeMapper;
    @Autowired
    private ManagerService managerService;
    private final Timer time = new Timer();
    private final String IP = "http://47.94.87.221";

    @Override
    public boolean putForumPhoto(ForumText forumText,MultipartFile photo, HttpSession session) {
        boolean flag = true;
        if(!photo.isEmpty() && photo.getSize() <= 20971520){//获取照片的名字  <= 20MB
            String photoName = photo.getOriginalFilename();
            //获取后缀
            String houzuiName = photoName.substring(photoName.lastIndexOf("."));
            String uuid = UUID.randomUUID().toString();
            photoName = uuid + houzuiName;

            /**获取服务器的上下文路径
             //获取ServletContext对象
             ServletContext servletContext = session.getServletContext();
             //获取当前工程下photo目录的真实路径
             String photoPath = servletContext.getRealPath("photo");
             //如果文件夹不存在，则创建对应的文件夹
             File file = new File(photoPath);
             if (!file.exists()) {
             file.mkdir();
             }
             //拼接文件的最终路径
             String finalPath = photoPath + File.separator + photoName;
             */

            String finalPath = IP + "/img/" + photoName;
            //将图片的路径添加到图片信息中
            forumText.setTextImgPath(finalPath);
            //将用户头像放入图片信息中
            User user = managerService.selectUserById(forumText.getUserId());
            forumText.setSendUserVatar(user.getVatar());
            //将用户的昵称信息放入
            forumText.setUserNickname(user.getNickname());


            //将现在的时间添加到信息中
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            forumText.setPutTime(now.format(formatter));

            //将多余的信息赋值为“”
            forumText.setTextTitle("");
            forumText.setText("");
            forumText.setKindOfForumText("");

            if(forumText.getTime() == null || forumText.getTime().isEmpty()){
                forumText.setTime("0");  //如果时间为空，就设为审核后直接发布
            } else {
                forumText.setIsDraft("1");  //设定时间后，放入草稿箱
            }

            if(forumText.getIsDraft() == null || forumText.getIsDraft().isEmpty()){
                forumText.setIsDraft("0");  //如果草稿为空，就设为非草稿
            }

            if(forumText.getIsOnlyMe() == null || forumText.getIsOnlyMe().isEmpty()){
                forumText.setIsOnlyMe("0");  //如果尽自己可见为空 就设为所有人可见
            }
            forumText.setIsIllegal("2"); //设为未审核通过

            //实现文件上传
            try {
                if (forumTextMapper.sendForumPhoto(forumText) == 0) {
                    flag = false;  //上传失败
                } else {
                    if(!FtpUtil.uploadFile("/img",photoName,photo.getInputStream()))
                        flag = false;
                    /**photo.transferTo(new File(finalPath));*/
                }
            } catch (IOException e) {
                flag = false;  //上传失败
            }
        } else
            flag = false;
        return flag;
    }

    @Override
    public boolean putForumVideo(ForumText forumText, MultipartFile video, HttpSession session) {
        boolean flag = true;
        if(!video.isEmpty() && video.getSize() <= 20971520){
            //获取视频的名字
            String videoName = video.getOriginalFilename();
            //获取后缀
            String houzuiName = videoName.substring(videoName.lastIndexOf("."));
            String uuid = UUID.randomUUID().toString();
            videoName = uuid + houzuiName;

            /**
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
            String finalPath = videoPath + File.separator + videoName;*/

            String finalPath = IP + "/video/" + videoName;
            //将图片的路径添加到视频信息中
            forumText.setTextVideoPath(finalPath);
            //将用户头像放入图片信息中
            User user = managerService.selectUserById(forumText.getUserId());
            forumText.setSendUserVatar(user.getVatar());
            //将用户的昵称信息放入
            forumText.setUserNickname(user.getNickname());
            //将现在的时间添加到信息中
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            forumText.setPutTime(now.format(formatter));

            //将多余的信息赋值为“”
            forumText.setTextTitle("");
            forumText.setText("");
            forumText.setKindOfForumText("");

            if(forumText.getTime() == null || forumText.getTime().isEmpty()){
                forumText.setTime("0");  //如果时间为空，就设为审核后直接发布
            } else {
                forumText.setIsDraft("1");  //设定时间后，放入草稿箱
            }

            if(forumText.getIsDraft() == null || forumText.getIsDraft().isEmpty()){
                forumText.setIsDraft("0");  //如果草稿为空，就设为非草稿
            }

            if(forumText.getIsOnlyMe() == null || forumText.getIsOnlyMe().isEmpty()){
                forumText.setIsOnlyMe("0");  //如果尽自己可见为空 就设为所有人可见
            }
            forumText.setIsIllegal("2"); //设为未审核通过

            //实现文件上传
            try {

                if(forumTextMapper.sendForumVideo(forumText) == 0){
                    flag = false;  //上传失败
                } else {
                    if(!FtpUtil.uploadFile("/video",videoName,video.getInputStream()))
                        flag = false;
                    /**video.transferTo(new File(finalPath));*/
                }
            } catch (IOException e) {
                flag = false;  //上传失败
                throw new RuntimeException(e);
            }
        } else
            flag = false;

        return flag;
    }

    @Override
    public boolean putForumText(ForumText forumText) {
        int i = 0;
        if(forumText.getTextTitle().length() <= 10 && forumText.getText().length() <= 1000 && forumText.getKindOfForumText().length() <= 5){
            //将用户头像放入图片信息中
            User user = managerService.selectUserById(forumText.getUserId());
            forumText.setSendUserVatar(user.getVatar());
            //将用户的昵称信息放入
            forumText.setUserNickname(user.getNickname());
            //将现在的时间添加到信息中
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            forumText.setPutTime(now.format(formatter));

            //将多余的信息赋值为“”
            if(forumText.getTextTitle() == null)
                forumText.setTextTitle("");
            if(forumText.getText() == null)
                forumText.setText("");
            if(forumText.getKindOfForumText() == null)
                forumText.setKindOfForumText("");

            if(forumText.getTime() == null || forumText.getTime().isEmpty()){
                forumText.setTime("0");  //如果时间为空，就设为审核后直接发布
            } else {
                forumText.setIsDraft("1");  //设定时间后，放入草稿箱
            }

            if(forumText.getIsDraft() == null || forumText.getIsDraft().isEmpty()){
                forumText.setIsDraft("0");  //如果草稿为空，就设为非草稿
            }

            if(forumText.getIsOnlyMe() == null || forumText.getIsOnlyMe().isEmpty()){
                forumText.setIsOnlyMe("0");  //如果尽自己可见为空 就设为所有人可见
            }
            forumText.setIsIllegal("2"); //设为未审核通过
            if(forumText.getText() != null && !Objects.equals(forumText.getText(), "")){
                i = forumTextMapper.sendForumText(forumText);
            }
        }
        return i != 0;

    }

    @Override
    public boolean putForumTextAndPhoto(ForumText forumText, MultipartFile photo, HttpSession session) {
        if(forumText.getTextTitle().length() <= 10 && forumText.getText().length() <= 1000 && forumText.getKindOfForumText().length() <= 5){
            boolean flag = true;
            if(!photo.isEmpty() && photo.getSize() <= 20971520){
                //获取照片的名字
                String photoName = photo.getOriginalFilename();
                //获取后缀
                String houzuiName = photoName.substring(photoName.lastIndexOf("."));
                String uuid = UUID.randomUUID().toString();
                photoName = uuid + houzuiName;

                /**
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
                 String finalPath = photoPath + File.separator + photoName;*/

                String finalPath = IP + "/img/" + photoName;
                //将图片的路径添加到图片信息中
                forumText.setTextImgPath(finalPath);
                //将用户头像放入图片信息中
                User user = managerService.selectUserById(forumText.getUserId());
                forumText.setSendUserVatar(user.getVatar());
                //将用户的昵称信息放入
                forumText.setUserNickname(user.getNickname());
                //将现在的时间添加到信息中
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                forumText.setPutTime(now.format(formatter));

                //将多余的信息赋值为“”
                if(forumText.getTextTitle() == null)
                    forumText.setTextTitle("");
                if(forumText.getText() == null)
                    forumText.setText("");
                if(forumText.getKindOfForumText() == null)
                    forumText.setKindOfForumText("");

                if(forumText.getTime() == null || forumText.getTime().isEmpty()){
                    forumText.setTime("0");  //如果时间为空，就设为审核后直接发布
                } else {
                    forumText.setIsDraft("1");  //设定时间后，放入草稿箱
                }

                if(forumText.getIsDraft() == null || forumText.getIsDraft().isEmpty()){
                    forumText.setIsDraft("0");  //如果草稿为空，就设为非草稿
                }

                if(forumText.getIsOnlyMe() == null || forumText.getIsOnlyMe().isEmpty()){
                    forumText.setIsOnlyMe("0");  //如果尽自己可见为空 就设为所有人可见
                }
                forumText.setIsIllegal("2"); //设为未审核通过

                //实现文件上传
                try {

                    if(forumTextMapper.sendForumTextAndPhoto(forumText) == 0){
                        flag = false;  //上传失败
                    } else {
                        if(!FtpUtil.uploadFile("/img",photoName,photo.getInputStream()))
                            flag = false;
                        /**photo.transferTo(new File(finalPath));*/
                    }
                } catch (IOException e) {
                    flag = false;  //上传失败
                    throw new RuntimeException(e);
                }
            } else {
                flag = false;
            }
            return flag;
        } else {
            return false;
        }
    }

    @Override
    public boolean putForumTextAndVideo(ForumText forumText, MultipartFile video, HttpSession session) {
        if(forumText.getTextTitle().length() <= 10 && forumText.getText().length() <= 1000 && forumText.getKindOfForumText().length() <= 5){
            boolean flag = true;
            if(!video.isEmpty() && video.getSize() <= 20971520){
                //获取照片的名字
                String videoName = video.getOriginalFilename();
                //获取后缀
                String houzuiName = videoName.substring(videoName.lastIndexOf("."));
                String uuid = UUID.randomUUID().toString();
                videoName = uuid + houzuiName;

                /**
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
                 String finalPath = photoPath + File.separator + photoName;*/

                String finalPath = IP + "/video/" + videoName;
                //将图片的路径添加到图片信息中
                forumText.setTextVideoPath(finalPath);
                //将用户头像放入图片信息中
                User user = managerService.selectUserById(forumText.getUserId());
                forumText.setSendUserVatar(user.getVatar());
                //将用户的昵称信息放入
                forumText.setUserNickname(user.getNickname());
                //将现在的时间添加到信息中
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                forumText.setPutTime(now.format(formatter));

                //将多余的信息赋值为“”
                if(forumText.getTextTitle() == null)
                    forumText.setTextTitle("");
                if(forumText.getText() == null)
                    forumText.setText("");
                if(forumText.getKindOfForumText() == null)
                    forumText.setKindOfForumText("");

                if(forumText.getTime() == null || forumText.getTime().isEmpty()){
                    forumText.setTime("0");  //如果时间为空，就设为审核后直接发布
                } else {
                    forumText.setIsDraft("1");  //设定时间后，放入草稿箱
                }

                if(forumText.getIsDraft() == null || forumText.getIsDraft().isEmpty()){
                    forumText.setIsDraft("0");  //如果草稿为空，就设为非草稿
                }

                if(forumText.getIsOnlyMe() == null || forumText.getIsOnlyMe().isEmpty()){
                    forumText.setIsOnlyMe("0");  //如果尽自己可见为空 就设为所有人可见
                }
                forumText.setIsIllegal("2"); //设为未审核通过

                //实现文件上传
                try {

                    if(forumTextMapper.sendForumTextAndVideo(forumText) == 0){
                        flag = false;  //上传失败
                    } else {
                        if(!FtpUtil.uploadFile("/video",videoName,video.getInputStream()))
                            flag = false;
                        /**photo.transferTo(new File(finalPath));*/
                    }
                } catch (IOException e) {
                    flag = false;  //上传失败
                    throw new RuntimeException(e);
                }
            } else {
                flag = false;
            }
            return flag;
        } else {
            return false;
        }
    }

    @Override
    public long getValueOfMinutesBetweenNowTime(String time) {
        String[] split = time.split("T"); // 2024-04-16T09:11
        String[] split1 = split[0].split("-"); //2024-04-16
        String[] split2 = split[1].split(":");  //09:11
        Calendar t = Calendar.getInstance();
        LocalDateTime startTime = LocalDateTime.of(
                t.get(Calendar.YEAR),
                t.get(Calendar.MONTH) + 1,
                t.get(Calendar.DATE),
                t.get(Calendar.HOUR_OF_DAY),  // 24 小时制的时间
                t.get(Calendar.MINUTE));
        LocalDateTime endTime = LocalDateTime.of(
                Integer.parseInt(split1[0]),
                Integer.parseInt(split1[1]),
                Integer.parseInt(split1[2]),
                Integer.parseInt(split2[0]),
                Integer.parseInt(split2[1]));
        return ChronoUnit.MINUTES.between(startTime, endTime);
    }

    @Override
    public TimerTask setTimeTask(String userTime,Integer forumId) {
        long betweenNowTime = getValueOfMinutesBetweenNowTime(userTime) * 60 * 1000;
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                forumTextMapper.updataTimeAndisDraft(forumId,"0","0");
            }
        };
        System.out.println(betweenNowTime);
        time.schedule(task,betweenNowTime);
        return task;
    }

    @Override
    public boolean marketForumTimeToZero(Integer forumId) {
        return forumTextMapper.setForumTimeToZero(forumId) != 0;
    }

    @Override
    public boolean setNewTime(Integer forumId, String time) {
        return forumTextMapper.updataTimeAndisDraft(forumId,time,"1") != 0;
    }

    @Override
    public int cancelForumIsDraf(Integer id) {
        return forumTextMapper.updataTimeAndisDraft(id,"0","0");
    }

    @Override
    public int updateForumText(ForumText forumText,Integer type,boolean isAdd,Integer userId) {
        if(type == 0)
            if(isAdd){
                //点赞数增加一
                forumText.setLikeCount(forumText.getLikeCount() + 1);
                //记录点赞
                followAndLikeMapper.addLike(userId,forumText.getId());
            } else {
                //点赞数减一
                forumText.setLikeCount(forumText.getLikeCount() - 1);
                //删除记录的点赞数
                followAndLikeMapper.deleteLike(userId,forumText.getId());
            }
        if(type == 1)
                //评论数增加一
                forumText.setCommentCount(forumText.getCommentCount() + 1);
        if (type == 2)
            if(isAdd)
                //收藏数加一
                forumText.setCollectionCount(forumText.getCollectionCount() + 1);
            else
                //收藏数减一
                forumText.setCollectionCount(forumText.getCollectionCount() - 1);
        if (type == 3)
            //点击量，观看数加一
            forumText.setViewCount(forumText.getViewCount() + 1);
        return forumTextMapper.updateForumText(forumText);
    }

    @Override
    public void updateForum(ForumText forum,MultipartFile file,HttpSession session) {
        ForumText oldForum = forumTextMapper.selectForumById(forum.getId());
        String textTitle = forum.getTextTitle();
        String text = forum.getText();
        String kindOfForumText = forum.getKindOfForumText();
        String textImgPath = oldForum.getTextImgPath();
        String textVideoPath = oldForum.getTextVideoPath();
        if(textTitle != null && !textTitle.isEmpty()){
            oldForum.setTextTitle(textTitle);
        }
        if(text != null && !text.isEmpty()){
            oldForum.setText(text);
        }
        if(kindOfForumText != null && !kindOfForumText.isEmpty()){
            oldForum.setKindOfForumText(kindOfForumText);
        }

        //文本 + 图片
        if(text != null && !text.isEmpty() && textImgPath != null && !textImgPath.isEmpty()){
            //删除原来的图片
            FtpUtil.deleteFile("/img",textImgPath);
            //删除数据库的作品
            managerService.deleteForum(new Integer[]{oldForum.getId()});
            //重新发送一个作品
            putForumTextAndPhoto(oldForum,file,session);
        }
        //修改图片
        else if(textImgPath != null && !textImgPath.isEmpty()){
            //删除原来的图片
            FtpUtil.deleteFile("/img",textImgPath);
            //删除数据库的作品
            managerService.deleteForum(new Integer[]{oldForum.getId()});
            //重新发布一个作品
            putForumPhoto(oldForum,file,session);
        }
        //修改视频
        else if(textVideoPath != null && !textVideoPath.isEmpty()){
            //删除原来的视频
            FtpUtil.deleteFile("/video",textVideoPath);
            //删除数据库的作品
            managerService.deleteForum(new Integer[]{oldForum.getId()});
            //重新发布一个作品
            putForumPhoto(oldForum,file,session);
        }
        //修改文本
        else if(text != null && !text.isEmpty()){
            //删除数据库的作品
            managerService.deleteForum(new Integer[]{oldForum.getId()});
            //重新发布一个作品
            putForumText(oldForum);
        }
    }
}
