package ForumSite.service.impl;

import ForumSite.Util.FtpUtil;
import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import ForumSite.service.SendForumService;
import ForumSite.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;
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
    @Autowired
    SendForumService sendForum;
    @Autowired
    TopicService topicService;
    private final Timer time = new Timer();
    private final String IP = "http://123.57.144.143";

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
        if(betweenNowTime > 0){
            TimerTask task = new TimerTask() {
                @Override
                public void run() {
                    forumTextMapper.updataTimeAndisDraft(forumId,"0","0");
                }
            };
            time.schedule(task,betweenNowTime);
            return task;
        } else {
            return null;
        }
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
                if(followAndLikeMapper.selectOneLike(userId,forumText.getId()) == null) {
                    //点赞数增加一
                    forumText.setLikeCount(forumText.getLikeCount() + 1);
                    //记录点赞
                    followAndLikeMapper.addLike(userId, forumText.getId());
                }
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
    public void updateForum(ForumText forum,MultipartFile file,HttpSession session,Integer isToHTML) {
        ForumText oldForum = forumTextMapper.selectForumById(forum.getId(),-1);
        oldForum.setIsIllegal("2");
        if(isToHTML == 1){
            oldForum.setIsDraft("0");
        }
        if(forum.getText() != null && !Objects.equals(forum.getText(), "")){
            oldForum.setText(forum.getText());
        }
        if(forum.getTextTitle() != null && !Objects.equals(forum.getTextTitle(), "")){
            oldForum.setTextTitle(forum.getTextTitle());
        }
        if(forum.getKindOfForumText() != null && !Objects.equals(forum.getKindOfForumText(), "")){
            oldForum.setKindOfForumText(forum.getKindOfForumText());
        }
        if(file != null){
            if(Objects.equals(file.getOriginalFilename(), "")){
                //删除以前的图片
                if(oldForum.getTextImgPath() != null)
                    FtpUtil.deleteFile("/img",oldForum.getTextImgPath().substring(oldForum.getTextImgPath().lastIndexOf("/") + 1));
                if(oldForum.getTextVideoPath() != null)
                    FtpUtil.deleteFile("/video",oldForum.getTextVideoPath().substring(oldForum.getTextVideoPath().lastIndexOf("/") + 1));
                oldForum.setTextImgPath(null);
                oldForum.setTextVideoPath(null);
            } else {
                String houzui = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")).toLowerCase();
                if(houzui.equals(".jpg") || houzui.equals(".png")){
                    //更新图片  --- 删除以前的 并 将图片发到网上
                    if(oldForum.getTextImgPath() != null && !Objects.equals(oldForum.getTextImgPath(), ""))
                        FtpUtil.deleteFile("/img",oldForum.getTextImgPath().substring(oldForum.getTextImgPath().lastIndexOf("/") + 1));
                    //增加照片向网络中
                    String fileName = UUID.randomUUID() + houzui;
                    String finalPath = IP + "/img/" + fileName;
                    try {
                        FtpUtil.uploadFile("/img",fileName,file.getInputStream());
                    } catch (IOException e) {
                    }
                    oldForum.setTextImgPath(finalPath);
                } else if(houzui.equals(".mp4")) {
                    //更新视频  --- 删除以前的 并 将视频发到网上
                    if(oldForum.getTextVideoPath() != null && !Objects.equals(oldForum.getTextVideoPath(), ""))
                        FtpUtil.deleteFile("/video",oldForum.getTextVideoPath().substring(oldForum.getTextVideoPath().lastIndexOf("/") + 1));
                    //增加照片向网络中
                    String fileName = UUID.randomUUID().toString() + houzui;
                    String finalPath = IP + "/video/" + fileName;
                    try {
                        FtpUtil.uploadFile("/video",fileName,file.getInputStream());
                    } catch (IOException e) {
                    }
                    oldForum.setTextVideoPath(finalPath);
                }
            }
        }
        //数据库修改此贴子的信息
        forumTextMapper.updateForumTextAllMessage(oldForum);
    }

    public String isPut(ForumText forumText){
        String isPut = "";
        if(forumText.getIsDraft().equals("0") && forumText.getTime().equals("0") && forumText.getIsOnlyMe().equals("0") && forumText.getIsIllegal().equals("2")){
            isPut = "isPut";
        } else if(forumText.getIsDraft().equals("0") && forumText.getTime().equals("0") && forumText.getIsOnlyMe().equals("1") && forumText.getIsIllegal().equals("2")){
            isPut = "isOnlyMeViewPut";
        } else if(forumText.getIsDraft().equals("1") && forumText.getTime().equals("0") && forumText.getIsOnlyMe().equals("0") && forumText.getIsIllegal().equals("2")){
            isPut = "draftPut";
        } else if(forumText.getIsDraft().equals("1") && !forumText.getTime().equals("0") && forumText.getIsOnlyMe().equals("0") && forumText.getIsIllegal().equals("2")){
            isPut = "limitTimePut";
        }
        return isPut;
    }

    @Override
    public String sendForumPhoto(ForumText forumText, Integer topicId, MultipartFile photo, HttpSession session, Model model, HttpServletResponse response) {
        forumText.setUserId((Integer)session.getAttribute("userId"));
        if(sendForum.putForumPhoto(forumText,photo,session)) {  //上传图片
            String isPut = sendForum.isPut(forumText);
            session.setAttribute("isPut", isPut);
        }
        else
            session.setAttribute("isPut","false");

        //话题发送判断
        if(topicId != null && forumText.getId() != null){
            if(topicService.selectOneTopicById(topicId) != null) {
                //将贴子放入该话题
                topicService.addForumToTopic(topicId, forumText.getId(), forumText.getUserId());
                //增加贴子的参与度
                topicService.changeParticipateAndViewCount(topicId,1,true);
            }
            //判断该用户是否参与过该话题，没有参与过，就参与
            if(topicService.selectUserIsParticipateThisTopic(topicId,forumText.getUserId()) == 0){
                topicService.participateTopic(topicId,forumText.getUserId());
            }
            response.setStatus(200);
            return "redirect:/topic/findOneTopic?topicId=" + topicId + "&isInsert=true";
        }
        response.setStatus(200);
        return "redirect:/select/selectAllAllowForumsFirst";
    }

    @Override
    public String sendForumVideo(ForumText forumText, MultipartFile video, Integer topicId, HttpSession session, Model model, HttpServletResponse response) {
        forumText.setUserId((Integer)session.getAttribute("userId"));
        if(sendForum.putForumVideo(forumText,video,session)) {//上传视频
            String isPut = sendForum.isPut(forumText);
            session.setAttribute("isPut", isPut);
        }
        else
            session.setAttribute("isPut","false");
        //话题发送判断
        if(topicId != null && forumText.getId() != null){
            if(topicService.selectOneTopicById(topicId) != null) {
                //将贴子放入该话题
                topicService.addForumToTopic(topicId, forumText.getId(), forumText.getUserId());
                //增加贴子的参与度
                topicService.changeParticipateAndViewCount(topicId,1,true);
            }
            if(topicService.selectUserIsParticipateThisTopic(topicId,forumText.getUserId()) == 0){
                topicService.participateTopic(topicId,forumText.getUserId());
            }
            response.setStatus(200);
            return "redirect:/topic/findOneTopic?topicId=" + topicId + "&isInsert=true";
        }
        response.setStatus(200);
        return "redirect:/select/selectAllAllowForumsFirst";
    }

    @Override
    public String sendForumText(ForumText forumText, Integer topicId, HttpSession session, HttpServletResponse response) {
        forumText.setUserId((Integer)session.getAttribute("userId"));
        if(sendForum.putForumText(forumText)){  //上传文本
            String isPut = sendForum.isPut(forumText);
            session.setAttribute("isPut", isPut);
        }
        else
            session.setAttribute("isPut","false");
        //话题发送判断
        if(topicId != null && forumText.getId() != null){
            if(topicService.selectOneTopicById(topicId) != null) {
                //将贴子放入该话题
                topicService.addForumToTopic(topicId, forumText.getId(), forumText.getUserId());
                //增加贴子的参与度
                topicService.changeParticipateAndViewCount(topicId,1,true);
            }
            if(topicService.selectUserIsParticipateThisTopic(topicId,forumText.getUserId()) == 0){
                topicService.participateTopic(topicId,forumText.getUserId());
            }
            response.setStatus(200);
            return "redirect:/topic/findOneTopic?topicId=" + topicId + "&isInsert=true";
        }
        response.setStatus(200);
        return "redirect:/select/selectAllAllowForumsFirst";
    }

    @Override
    public String sendForumTextAndPhoto(ForumText forumText, MultipartFile file, Integer topicId, HttpSession session, Model model, HttpServletResponse response) {
        Integer flag = null;
        if(file != null){
            forumText.setUserId((Integer)session.getAttribute("userId"));
            String originalFilename = file.getOriginalFilename();
            String houzui = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
            if(houzui.equals(".jpg") || houzui.equals(".png"))
                flag = 0;
            else if (houzui.equals(".mp4"))
                flag = 1;
            if(flag != null){ //上传图片和文本
                if(flag == 0)
                    sendForum.putForumTextAndPhoto(forumText,file,session);
                if(flag == 1)
                    sendForum.putForumTextAndVideo(forumText,file,session);
                String isPut = sendForum.isPut(forumText);
                session.setAttribute("isPut", isPut);
            }
            else
                session.setAttribute("isPut","false");
            //话题发送判断
            if(topicId != null && forumText.getId() != null){
                if(topicService.selectOneTopicById(topicId) != null) {
                    //将贴子放入该话题
                    topicService.addForumToTopic(topicId, forumText.getId(), forumText.getUserId());
                    //增加贴子的参与度
                    topicService.changeParticipateAndViewCount(topicId,1,true);
                }
                if(topicService.selectUserIsParticipateThisTopic(topicId,forumText.getUserId()) == 0){
                    topicService.participateTopic(topicId,forumText.getUserId());
                }
                response.setStatus(200);
                return "redirect:/topic/findOneTopic?topicId=" + topicId + "&isInsert=true";
            }
        }
        response.setStatus(200);
        return "redirect:/select/selectAllAllowForumsFirst";
    }
}
