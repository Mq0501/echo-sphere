package ForumSite.service.impl;

import ForumSite.Util.FtpUtil;
import ForumSite.mapper.FollowAndLikeMapper;
import ForumSite.mapper.ForumTextMapper;
import ForumSite.mapper.MessageAndCommentMapper;
import ForumSite.mapper.UserMapper;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.pojo.User;
import ForumSite.service.CollectionAndFollowService;
import ForumSite.service.ManagerService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.FilePermission;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    UserMapper userMapper;
    @Autowired
    ForumTextMapper forumTextMapper;
    @Autowired
    MessageAndCommentMapper messageAndCommentMapper;
    @Autowired
    FollowAndLikeMapper followAndLikeMapper;
    @Autowired
    CollectionAndFollowService collectionAndFollowService;
    private final String IP = "http://123.57.144.143";

    @Override
    public PageInfo<User> selectUserPage(int pageNumber) {
        PageHelper.startPage(pageNumber,5); //每个页面显示 5 条用户信息
        //查询所有用户
        List<User> usersList = userMapper.selectAlluser();
        //navigatePages ：导航页数  上一页 2 3 4 下一页 导航页数为 3
        PageInfo<User> page = new PageInfo(usersList,5);
        return page;
    }

    @Override
    public int deleteUser(Integer[] userId) {
        //删除网络上的视频和图片
        for(Integer u : userId){
            List<ForumText> u_f = forumTextMapper.selectAllForumByUserId(u);
            for (ForumText f : u_f){
                if(f.getTextImgPath() != null && !Objects.equals(f.getTextImgPath(),"")){
                    FtpUtil.deleteFile("/img",f.getTextImgPath().substring(f.getTextImgPath().lastIndexOf("/") + 1));
                }
                if(f.getTextVideoPath() != null && !Objects.equals(f.getTextVideoPath(),"")){
                    FtpUtil.deleteFile("/video",f.getTextVideoPath().substring(f.getTextVideoPath().lastIndexOf("/") + 1));
                }
                if(f.getSendUserVatar() != null && !Objects.equals(f.getSendUserVatar(),"") && !f.getSendUserVatar().substring(f.getSendUserVatar().lastIndexOf("/") + 1).equals("defaultUserVatar.png")){
                    FtpUtil.deleteFile("/vatar",f.getSendUserVatar().substring(f.getSendUserVatar().lastIndexOf("/") + 1));
                }
            }
        }
        //删除该用户的作品
        forumTextMapper.deleteForumByUserId(userId);
        //删除该用户的收藏
        forumTextMapper.deleteCollectiontionByUserId(userId);
        //删除用户的关注
        followAndLikeMapper.ddeleteFollowByUserId(userId);
        //删除用户点赞记录
        followAndLikeMapper.deleteLikeByUserId(userId);
        //删除用户的自己给自己发的私信
        messageAndCommentMapper.deleteMessageByUserId(userId);
        return userMapper.deleteUser(userId);
    }

    @Override
    public int updateUserIsIllegal(Integer userId, String isIllegal) {
        return userMapper.updateUserisIllegal(userId,isIllegal);
    }

    @Override
    public User selectUserById(Integer id) {
        return userMapper.getUserById(id);
    }

    @Override
    public PageInfo<User> fuzzyQuery(Integer pageNumber,String nickName) {
        PageHelper.startPage(pageNumber,5);
        List<User> users = userMapper.fuzzySelect(nickName);
        PageInfo<User> page = new PageInfo<>(users,5);
        return page;
    }

    @Override
    public List<User> fuzzyQuery(String nickName) {
        return userMapper.fuzzySelect(nickName);
    }

    @Override
    public int updateUserMessage(Integer id,User userMessage, HttpSession session,MultipartFile photo) {
        User user = selectUserById(id);
        String nickname = userMessage.getNickname();
        String sex = userMessage.getGender();
        String introduce = userMessage.getIntroduce();
        String isIllegal = userMessage.getIsIllegal();
        String finalPath = user.getVatar();
        if(nickname != null && !nickname.isEmpty()){
            user.setNickname(nickname);
        }
        if(sex != null && !sex.isEmpty())
            user.setGender(sex);
        if(introduce != null && !introduce.isEmpty())
            user.setIntroduce(introduce);
        if(photo != null) {
            String vatar = updataUserVatar(photo,session,user.getVatar(),user.getId(),user.getNickname());
            if(!vatar.isEmpty()){
                finalPath = vatar;
                user.setVatar(vatar);
            }
        }
        if(isIllegal!=null && !isIllegal.isEmpty())
            user.setIsIllegal(isIllegal);
        forumTextMapper.updataForumTextUserVatar(user.getId(),finalPath,nickname);
        forumTextMapper.upadteUserVatar(user.getId(),finalPath,nickname);
        messageAndCommentMapper.updataSnedVatar(user.getId(),finalPath,nickname);
        messageAndCommentMapper.updataReceiveVatar(user.getId(),finalPath,nickname);
        session.setAttribute("nickname",nickname);
        return userMapper.updateUserMassage(user);
    }

    @Override
    public PageInfo<ForumText> selectForumManager(Integer pageNumber,String type) {
        PageHelper.startPage(pageNumber,5);
        List<ForumText> list = forumTextMapper.selectForumManager(type);
        PageInfo<ForumText> p = new PageInfo(list,5);
        return p;
    }

    @Override
    public int deleteForum(Integer[] ids) {
        for(Integer id : ids){
            ForumText forum = forumTextMapper.selectForumById(id,-1);
            if(forum !=null){
                String textImgPath = forum.getTextImgPath();
                String videoPath = forum.getTextVideoPath();
                if(textImgPath != null && !textImgPath.isEmpty())
                    FtpUtil.deleteFile("/img",textImgPath.substring(textImgPath.lastIndexOf("/") + 1));
                if(videoPath != null && !videoPath.isEmpty())
                    FtpUtil.deleteFile("/video",videoPath.substring(videoPath.lastIndexOf("/") + 1));
                collectionAndFollowService.deleteLikeLine(forum.getId());
            }
        }
        return forumTextMapper.deleteForumManager(ids);
    }

    @Override
    public int updateStauts(Integer id, String status) {
        return forumTextMapper.updateForumIllegalStatus(id, status);
    }

    @Override
    public PageInfo<MessageAndComment> selectReportMessage(int pageNumber) {
        PageHelper.startPage(pageNumber,5); //每个页面显示 5 条用户信息
        //查询所有用户
        List<MessageAndComment> reportMessageList = messageAndCommentMapper.selectReportMessage();
        //navigatePages ：导航页数  上一页 2 3 4 下一页 导航页数为 3
        PageInfo<MessageAndComment> page = new PageInfo(reportMessageList,5);
        return page;
    }

    @Override
    public String updataUserVatar(MultipartFile photo,HttpSession session,String oldPath,Integer userId,String nickname) {
        if(!photo.isEmpty() && photo.getSize() <= 1048576 * 5) { //获取照片的名字 大小小于 5Mb
            String photoName = photo.getOriginalFilename();
            //获取后缀
            String houzuiName = photoName.substring(photoName.lastIndexOf("."));
            String uuid = UUID.randomUUID().toString();
            photoName = uuid + houzuiName;

            /**
            //获取ServletContext对象
            ServletContext servletContext = session.getServletContext();
            //获取当前工程下photo目录的真实路径
            String photoPath = servletContext.getRealPath("UserVatar");
            //如果文件夹不存在，则创建对应的文件夹
            File file = new File(photoPath);
            if (!file.exists()) {
                file.mkdir();
            }
            //拼接文件的最终路径
            String finalPath = photoPath + File.separator + photoName;
            */

            String finalPath = IP + "/vatar/" + photoName;

            try {
                /**photo.transferTo(new File(finalPath));*/
                //上传保存头像图片，并删除以前的头像
                if(FtpUtil.uploadFile("/vatar",photoName,photo.getInputStream())){
                    String fileName = oldPath.substring(oldPath.lastIndexOf("/") + 1);
                    if(!fileName.equals("defaultUserVatar.png"))  //保留默认头像
                        FtpUtil.deleteFile("/vatar",fileName);
                    session.setAttribute("userVatar",finalPath);
                }
                return finalPath;
            } catch (IOException e) {
                return "";
            }
        } else {
            return "";
        }
    }

    @Override
    public Integer[] getIntegetArrays(String str) {
        String[] tempId = str.split("&");
        Integer[] ids = new Integer[tempId.length];
        for (int i = 0; i < tempId.length; i++) {
            String[] tt = tempId[i].split("=");
            ids[i] = Integer.parseInt(tt[1]);
        }
        return ids;
    }

    @Override
    public PageInfo<ForumText> selectForumSuperManager(Integer pageNumber) {
        PageHelper.startPage(pageNumber,5); //每个页面显示 5 条用户信息
        //查询所有用户的贴子
        List<ForumText> list = forumTextMapper.selectAllForum();
        //navigatePages ：导航页数  上一页 2 3 4 下一页 导航页数为 3
        PageInfo<ForumText> page = new PageInfo(list,5);
        return page;
    }
}
