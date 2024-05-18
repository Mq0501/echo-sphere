package ForumSite.contorller;

import ForumSite.Util.Encryption;
import ForumSite.Util.ResponUtil;
import ForumSite.pojo.ForumText;
import ForumSite.pojo.MessageAndComment;
import ForumSite.pojo.Topic;
import ForumSite.pojo.User;
import ForumSite.service.*;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.*;

@Api(tags = "用户",description = " ")
@Controller
public class UserContorller {
    @Autowired
    private LoginService login;
    @Autowired
    MessageService messageService;
    @Autowired
    ManagerService managerService;
    @Autowired
    SelectForumService selectForumService;
    @Autowired
    SendForumService sendForum;
    @Autowired
    CollectionAndFollowService collectionService;
    @Autowired
    TopicService topicService;
    private static Map<Integer, TimerTask> managerMap = new HashMap();
    private static String[] changeImg = {
            "http://123.57.144.143/WEB_IMG/BeautifulChange/1.png",
            "http://123.57.144.143/WEB_IMG/BeautifulChange/2.jpg",
            "http://123.57.144.143/WEB_IMG/BeautifulChange/3.png",
            "http://123.57.144.143/WEB_IMG/BeautifulChange/4.jpg",
            "http://123.57.144.143/WEB_IMG/BeautifulChange/5.jpg",
            "http://123.57.144.143/WEB_IMG/BeautifulChange/6.jpg",
            "http://123.57.144.143/WEB_IMG/BeautifulChange/7.jpg"
            };
    private int i = 1;

    @ApiOperation("登录面板")
    @GetMapping("/Login")
    public String Login(@ApiIgnore("session") HttpSession session){
        session.setAttribute("changeImg","http://123.57.144.143/WEB_IMG/BeautifulChange/1.png");
        return "Login";
    }

    /**
     * 捕获 获取验证码 的请求
     * @param email 邮箱
     * @param session session对象
     */
    @ApiOperation("获取验证码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true)
    })
    @GetMapping("/Login/sendConfirmCode")
    public void sendConfirmCode(String email, @ApiIgnore("session") HttpSession session, @ApiIgnore("response") HttpServletResponse response){
        if(session.getAttribute("minute") == null && !Objects.equals(email, "")){ //还没有发送验证码
            String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
            //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
            session.setAttribute("realConfirmCode",confirmCode);
            login.setOneMinuteLimit(session);
        } else if(session.getAttribute("minute") != null && !Objects.equals(email, "")){
            if(login.checkOneMinuteTime(session)){  //第一次发送的验证码超时了 要在册发送验证码
                String confirmCode = login.sendEmail(email);  //confirmCode就是验证码
                //向session域中放入验证码0 ： 验证码发送失败    不等于 0 ：验证码发送成功
                session.setAttribute("realConfirmCode",confirmCode);
                login.setOneMinuteLimit(session);
            }
        }
        response.setStatus(200);
    }

    /**
     * 捕获 登录并验证验证码是否正确 的请求
     * @param readUserConfirmCode 获取验证码
     * @param session 获取session对象
     */
    @ApiOperation(value = "检验验证码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "用户输入的验证码",name = "readUserConfirmCode",required = true)
    })
    @PostMapping("/Login/loginAndRegister")
    public String login(String email, String readUserConfirmCode, String isForgetPassword, @ApiIgnore("session")HttpSession session, @ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response) {
        //从 session 对象中获取真正的验证码
        String realConfirmCode = (String)session.getAttribute("realConfirmCode");
        //从 session 对象中获取验证码的时间
        if(session.getAttribute("minute")!=null){
            if(!(login.checkOneMinuteTime(session)) && realConfirmCode.equals(readUserConfirmCode) && !realConfirmCode.equals("0")){
                //验证码输入的验证码正确  说明 邮箱没问题但不知道有没有该用户试图从数据库中获取邮件信息
                User userByEmail = login.getUserByEmail(email);
                if(userByEmail != null){
                    if("true".equals(isForgetPassword)){  //老用户 忘记密码
                        model.addAttribute("R", ResponUtil.OK);
                        session.setAttribute("email",email);
                        return "FindPassword";
                    }
                    // 该用户已经登陆过 ----》 直接进入首页
                    login.setLoginMessage(session,userByEmail);
                    return "redirect:/select/selectAllAllowForumsFirst";
                } else {
                    // 新用户 忘记密码
                    if("true".equals(isForgetPassword)){
                        model.addAttribute("L",ResponUtil.OK);
                        model.addAttribute("core","用户未注册，请返回注册");
//                        model.addAttribute("isNewUser","true");
                        return "FindPassword";
                    }
                    // 登录该用户是 新用户
                    model.addAttribute("email",email);
                    session.setAttribute("email",email);
                    return "SetNewUserPassword";
                }
            } else {
                //忘记密码 验证码错误
                if("true".equals(isForgetPassword)){
                    model.addAttribute("L",ResponUtil.OK);
                    model.addAttribute("core","验证码错误");
//                    model.addAttribute("isNewUserCore","false");
                    //false
                    return "FindPassword";
                }
                //登录验证码错误
//                login.getCSS(model,0);
                model.addAttribute("isCodeSuccess","false");
                model.addAttribute("CodeSuccessText","验证码错误");
                model.addAttribute("email",email);
                return "Login";
            }
        } else {
            return "Login";
        }
    }

    /**
     * 处理 新建用户的请求 注册邮箱和密码
     * @param email 用户的邮箱
     * @param password 用户的密码
     */
    @ApiOperation(value = "设置邮箱和密码")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码(必须包含数字，字母6-10位)",name = "password",required = true)
    })
    @PostMapping("/Login/setPasswordAndEmail")
    public String setPasswordAndEmail(String email,String password,@ApiIgnore("model")Model model,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response){
        if(!Objects.equals(password, "") &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,10}$") &&
                !Objects.equals(email, "") &&
                email.matches("^([a-zA-Z0-9_-])+@([a-zA-Z0-9_-])+\\.([a-zA-Z0-9_-])+$")) {
            User user = new User();
            user.setEmail(email);
            String newPassword = Encryption.encrypt(password,Encryption.key);
            user.setPassword(newPassword);
            //设置默认头像
            user.setVatar("http://123.57.144.143/vatar/defaultUserVatar.png");
            int rows = login.addNewUser(user);
            if (rows != 0) {
                //TODO 添加用户成功
                return "SetNewUserMassage";
            } else {
                //TODO 添加用户失败
                model.addAttribute("boxShadow", "0px 0px 3px 1px pink");
                return "SetNewUserPassword";
            }
        } else {
            //TODO 密码或邮箱不对
//            login.getCSS(model,1);
            model.addAttribute("isEmailAndPasswordSuccess","false");
            model.addAttribute("email",email);
            return "SetNewUserPassword";

        }
    }

    /**
     * 设置 昵称和性别的请求
     * @param nickname 昵称
     * @param sex 性别
     */
    @ApiOperation(value = "设置昵称和性别")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "昵称",name = "nickname",required = true),
            @ApiImplicitParam(value = "性别",name = "sex",required = true)
    })
    @GetMapping("/Login/setUserNicknameAndSex")
    public String setUserNicknameAndSex(String nickname,String sex,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        String email = (String) session.getAttribute("email");
        if(nickname.length() <= 10 && sex.length() <= 1 && login.setUserMassage(nickname,sex,email) != 0){
            //TODO 设置用户的昵称和性别成功
            model.addAttribute("R", ResponUtil.OK);  // true
            session.setAttribute("nickname",nickname);
            return "redirect:/select/selectAllAllowForumsFirst";
        } else {
            //TODO 设置失败
            model.addAttribute("R", ResponUtil.ERROR);  // false
            return "SetNewUserMassage";


        }
    }

    /**
     * 处理 修改密码 的请求
     * @param password 密码
     */
    @ApiOperation(value = "修改密码")
    @ApiImplicitParam(value = "密码",name = "password",required = true)
    @PostMapping("/Login/overwritePassword")
    public String overwritePassword(String password,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response){
        String email = (String)session.getAttribute("email");
        if(email != null && password != null){
            String newPassword = Encryption.encrypt(password, Encryption.key);
            int i = login.updatePasswordByEmail(email, newPassword);
            if(i > 0){
                // TODO 修改成功
                return "Login";
            } else {  //i <= 0
                // TODO 修改失败
                return "FindPassword";
            }
        }
        response.setStatus(200);
        return "FindPassword";
    }

    /**
     * 处理利用邮箱和密码进行登录的请求
     * @param email 邮箱
     * @param password 密码
     */
    @ApiOperation(value = "邮箱+密码登录")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "邮箱",name = "email",required = true),
            @ApiImplicitParam(value = "密码",name = "password",required = true)
    })
    @PostMapping ("/Login/loginByEmailAndPassword")
    public String loginByEmailAndPassword(String email,String password,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("session") HttpSession session){
        String newPassword = Encryption.encrypt(password,Encryption.key);
        if(email != null && newPassword != null && !email.isEmpty() && !newPassword.isEmpty()) {
            boolean isExistence = login.selectUserByEmailAndPassword(email, newPassword);
            User userMassage = login.getUserByEmail(email);
            if(isExistence && "admin@admin.com".equals(userMassage.getEmail())){
                //是管理员
                login.setLoginMessage(session,userMassage);
                response.setStatus(HttpServletResponse.SC_OK);
                return "backStage";
            }
            if (isExistence) {
                //账号或密码都正确
                login.setLoginMessage(session,userMassage);
                response.setStatus(HttpServletResponse.SC_OK);
                return "redirect:/select/selectAllAllowForumsFirst";
            } else {
                //账号或密码错误
                if (userMassage == null) { //账号错误
//login.getCSS(model,2);
                    model.addAttribute("isEmailCorrect","false");
                    model.addAttribute("errorText","邮箱或密码错误");
                    model.addAttribute("email",email);
                    return "Login";
                } else {
//                    login.getCSS(model,3);
                    model.addAttribute("isPasswordCorrect","false");
                    model.addAttribute("errorText","邮箱或密码错误");

                    //密码错误  userByEmail != null
                    return "Login";
                }
            }
        } else {
//            login.getCSS(model,4);
            model.addAttribute("isEmailAndPasswordNotEmpty","false");
            model.addAttribute("errorText","邮箱或密码错误");

            return "Login";
        }
    }

    @ApiOperation("更换图片背景")
    @ResponseBody
    @GetMapping("/Login/changeImg")
    public String changeImg(@ApiIgnore("session") HttpSession session){
        String str = null;
        if(i == 6){
            String s = changeImg[i];
            str = s;
            i = 0;
        } else {
            String s = changeImg[i];
            str = s;
            i++;
        }
        return str;
    }

    @ApiOperation("退出登录")
    @GetMapping("/Login/LoginOut")
    public String LoginOut(@ApiIgnore("session") HttpSession session){
        login.deleteUserMessage(session);
        return "Login";
    }

    @ApiOperation("内部跳转到找回密码")
    @GetMapping("/Login/FindPasswordHTML")
    public String FindPasswordHTML(){
        return "FindPassword";
    }

    @ApiOperation("内部跳转到首页")
    @GetMapping("/Login/HomePage")
    public String HomePage(){
        return "homePage";
    }

    @ApiOperation("内部跳转到首页")
    @GetMapping("/topic/gotoManagerTopic")
    public String gotoManagerTopic(){
        return "redirect:/topic/selectAllTopic?pageNumber=1";
    }
    @ApiOperation("登录用户发私信")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "接收者的id",name = "receiveId",required = true),
            @ApiImplicitParam(value = "发私信的内容",name = "content",required = true),
            @ApiImplicitParam(value = "1：通知，没有值：私信",name = "isNotice"),
            @ApiImplicitParam(value = "通知，评论帖子时，传递的贴子id",name = "fotumId"),
    })
    @PostMapping("/message/sendPersonMessage")
    public String sendPersonMessage(Integer isNotice,Integer receiveId,String content,Integer fotumId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(content.length() <= 200){
            Integer sendId = null;
            ForumText forum = null;
            User receiveUser = managerService.selectUserById(receiveId);
            if(isNotice != null){
                sendId = 1;
                User commentUser = managerService.selectUserById((Integer)session.getAttribute("userId"));
                receiveUser.setVatar(commentUser.getVatar());
                receiveUser.setNickname(commentUser.getNickname());
                forum = selectForumService.selectForumById(fotumId, receiveId);
            }
            else
                sendId = (Integer)session.getAttribute("userId");
            User sendUser = managerService.selectUserById(sendId);
            MessageAndComment messageAndComment = new MessageAndComment(null,sendId,sendUser.getVatar(),
                    sendUser.getNickname(),content,receiveId,receiveUser.getVatar(),receiveUser.getNickname(),
                    null,"0");
            if(fotumId != null && forum != null){
                messageAndComment.setForumImg(forum.getTextImgPath());
                messageAndComment.setForumId(fotumId);
            }
            if(!messageAndComment.getContext().isEmpty()){
                if(messageService.sendMessage(messageAndComment)!=0){
                    //TODO 发送成功
                    model.addAttribute("userMessage",receiveUser);
                    model.addAttribute("isPut","true");  //成功
                } else {
                    //TODO 发送失败
                    model.addAttribute("isPut", "false");  //失败
                }
            }
            response.setStatus(200);
        } else {
            //TODO 发送失败
            model.addAttribute("isPut", "false");  //失败
        }
        return "sendMessage";
    }

    @ApiOperation("登录用户发评论----首页发评论")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "被评论作品id",name = "receiveId",required = true),
            @ApiImplicitParam(value = "评论的内容",name = "content",required = true)
    })
    @PostMapping("/message/sendCommentMessage")
    @ResponseBody
    public void sendCommentMessage(Integer receiveId,String content,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(content.length() <= 200){
            Integer sendId = (Integer)session.getAttribute("userId");
            User sendUser = managerService.selectUserById(sendId);
            MessageAndComment messageAndComment = new MessageAndComment(null,sendId,sendUser.getVatar(),
                    sendUser.getNickname(),content,receiveId,null,null,
                    null,"1");
            ForumText forum = selectForumService.selectForumById(receiveId,-1);
            if(!messageAndComment.getContext().isEmpty()){
                if(messageService.sendMessage(messageAndComment)!=0 && sendForum.updateForumText(forum,1,true,null) != 0){
                    //TODO 发送成功
                    model.addAttribute("isPut","true");  //成功
                } else {
                    //TODO 发送失败
                    model.addAttribute("isPut", "false");  //失败
                }
            }
        } else {
            //TODO 发送失败
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
    }

    @ApiOperation("登录用户发评论 ---- 个人中心发评论")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "被评论作品id",name = "receiveId",required = true),
            @ApiImplicitParam(value = "评论的内容",name = "content",required = true),
            @ApiImplicitParam(value = "点开的那个人的用户的id",name = "otherUserId",required = true),
    })
    @PostMapping("/message/sendCommentMessageInPersonCentry")
    public String sendCommentMessageInPersonCentry(Integer otherUserId,Integer receiveId,String content,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(content.length() <= 200){
            Integer sendId = (Integer)session.getAttribute("userId");
            User sendUser = managerService.selectUserById(sendId);
            MessageAndComment messageAndComment = new MessageAndComment(null,sendId,sendUser.getVatar(),
                    sendUser.getNickname(),content,receiveId,null,null,
                    null,"1");
            ForumText forum = selectForumService.selectForumById(receiveId,-1);
            if(!messageAndComment.getContext().isEmpty()){
                if(messageService.sendMessage(messageAndComment)!=0 && sendForum.updateForumText(forum,1,true,null) != 0){
                    //TODO 发送成功
                    model.addAttribute("isPut","true");  //成功
                } else {
                    //TODO 发送失败
                    model.addAttribute("isPut", "false");  //失败
                }
            }
        } else {
            //TODO 发送失败
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
        return "redirect:/personalCenter/getSpecialUserMessage?userId=" + otherUserId;
    }

    @ApiOperation("删除用户自己的评论")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "评论id",name = "commentId"),
            @ApiImplicitParam(value = "当前评论用户的id（用于验证是否是本人删除的）",name = "commentUserId")
    })
    @ResponseBody
    @PostMapping("/message/deleteCommentMessage")
    public void deleteCommentMessage(Integer commentId,Integer commentUserId,@ApiIgnore("session")HttpSession session,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("UserId");
        if(commentId != null && commentUserId != null && Objects.equals(userId, commentUserId)){
            messageService.deleteMessageById(commentId,false);
            model.addAttribute("isSuccess","true");
            response.setStatus(200);
            return;
        }
        response.setStatus(404);
        model.addAttribute("isSuccess","true");
    }


    @ApiOperation("登录用户发举报")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "被举报人id",name = "receiveId",required = true),
            @ApiImplicitParam(value = "被举报贴子",name = "forumId",required = true),
            @ApiImplicitParam(value = "举报信息",name = "message",required = true),
    })
    @ResponseBody
    @PostMapping("/message/reportForum")
    public void reportForum(Integer receiveId,Integer forumId,String message,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(message.length() <= 200){
            Integer sendId = (Integer)session.getAttribute("userId");
            User sendUser = managerService.selectUserById(sendId);
            User receiveUser = managerService.selectUserById(receiveId);
            MessageAndComment report = new MessageAndComment(null,sendId,sendUser.getVatar(),
                    sendUser.getNickname(),message,receiveId,receiveUser.getVatar(),
                    receiveUser.getNickname(),null,"2");
            report.setForumId(forumId);
            if(messageService.sendMessage(report) !=0 ){
                //TODO 成功
                managerService.updateStauts(forumId,"1");  //将贴子判定为违规
                model.addAttribute("isPut","true");  //成功
            } else {
                //TODO 失败
                model.addAttribute("isPut", "false");  //失败
            }
        } else {
            //TODO 失败
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
    }

    @ApiOperation("分页查询登录用户私信---查询发私信的人" +
            "返回值为：登录用户收到的所有 由不同 用户发的私信")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
    })
    @GetMapping("/message/selectPrivateMessage")
    public String selectPrivateMessage(Integer pageNumber,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer)session.getAttribute("userId");
        //更新查看时间
        PageInfo<MessageAndComment> page = messageService.selectReceiveMessageOne(pageNumber,userId);
        model.addAttribute("privateMessage",page);
        response.setStatus(200);
        return "message";
    }

    @ApiOperation("分页查询登录用户私信---查询及查询自己发的，也查询别人发的，会以时间的顺序查询，" +
            "即，我发一条，别人发一条，我再发两条，那返回的顺序就是从最新的开始返回：我最晚发的两条，别人发的一条，我发的一条" +
            "-----其一")
    @ApiImplicitParam(value = "发私信用户id",name = "sendId",required = true)
    @GetMapping("/message/selectPrivateMessageTwo")
    public String selectPrivateMessageTwo(Integer sendId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(sendId != null){
            Integer userId = (Integer)session.getAttribute("userId");
            String otherPersonName = null;
            Integer ownId = null,otherPersonId = null;
            if(userId != null){
                messageService.updateCheckTime(sendId,userId);
                PageInfo<MessageAndComment> Message = messageService.selectReceiveMessageTwo(1,userId,sendId);
                if(!Message.getList().isEmpty()){
                    if(!userId.equals(Message.getList().get(0).getSendId())){
                        otherPersonName = Message.getList().get(0).getSendNickname();
                        otherPersonId = Message.getList().get(0).getSendId();
                        ownId = Message.getList().get(0).getReceiveId();
                    } else {
                        otherPersonName = Message.getList().get(0).getReceiveNickname();
                        otherPersonId = Message.getList().get(0).getReceiveId();
                        ownId = Message.getList().get(0).getSendId();
                    }
                }
                model.addAttribute("Message",Message);
                model.addAttribute("otherPersonName",otherPersonName);
                model.addAttribute("ownId",ownId);
                model.addAttribute("otherPersonId",otherPersonId);
                response.setStatus(200);
                if(sendId == 1){
                    return "notice";
                }
                return "dialogue";
            } else {
                return "redirect:/message/selectPrivateMessage?pageNumber=1";
            }
        } else {
            return "redirect:/message/selectPrivateMessage?pageNumber=1";
        }
    }

    @ApiOperation("分页查询，对方一句，我一句-----其二")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(value = "要查的页码（1：展示第一页的内容，2：展示第二页的内容）",name = "pageNumber",required = true),
        @ApiImplicitParam(value = "发私信的用户id",name = "sendId",required = true)
    })
    @GetMapping("/message/selectPrivateMessageThree")
    @ResponseBody
    public PageInfo<MessageAndComment> selectPrivateMessageThree(Integer pageNumber,Integer sendId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(pageNumber != null){
            Integer userId = (Integer)session.getAttribute("userId");
            PageInfo<MessageAndComment> MessageThree = messageService.selectReceiveMessageTwo(pageNumber,userId,sendId);
            response.setStatus(200);
            return MessageThree;
        } else {
            response.setStatus(404);
            return null;
        }
    }

    @ApiOperation("删除指定用户的发给我的指定的私信")
    @ApiImplicitParam(value = "发私信id",name = "messageId",required = true)
    @ResponseBody
    @PostMapping("/message/deletePrivateMessageOne")
    public void deletePrivateMessageOne(Integer messageId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        if(messageId != null){
            messageService.deleteMessageById(messageId,false);
            response.setStatus(200);
        }
    }

    @ApiOperation("删除指定用户的所有发给我的私信")
    @ApiImplicitParam(value = "发私信用户id",name = "sendId",required = true)
    @PostMapping("/message/deletePrivateMessage")
    public String deletePrivateMessage(Integer sendId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null && messageService.deleteMessageByUserId(sendId,userId,"0") != 0){
            model.addAttribute("isPut","true");  //成功
        } else {
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
        return "redirect:/message/selectPrivateMessage?pageNumber=1";
    }



    @ApiOperation("分页查询登录用户举报信")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "当前页码",name = "pageNumber",required = true),
    })
    @PostMapping("/message/selectReportMessage")
    public void selectReportMessage(Integer pageNumber,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model, @ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer)session.getAttribute("userId");
        PageInfo<MessageAndComment> page = messageService.selectReportMessage(pageNumber,userId);
        model.addAttribute("ReportMessage",page);
        response.setStatus(200);
    }

    @ApiOperation("登录用户个人中心的信息")
    @GetMapping("/personalCenter/PCenter")
    public String PCenter(@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null){
            User user = managerService.selectUserById(userId);
            List<ForumText> list = selectForumService.selectOwnForum(userId);
            List<ForumText> onyMe = selectForumService.selectOnyMe(userId);
            model.addAttribute("onyMe",onyMe);
            model.addAttribute("OwnForumList",list);
            model.addAttribute("currentUserMessage",user);
            model.addAttribute("UI",String.format("%08d",user.getId()));
        }
        response.setStatus(200);
        return "PersonalCenter";
    }

    @ApiOperation("文章查询仅自己可见和已发布的贴子")
    @GetMapping("/personalCenter/toMyContent")
    public String toMyContent(@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null){
            List<ForumText> list = selectForumService.selectOwnForum(userId);
            List<ForumText> onyMe = selectForumService.selectOnyMe(userId);
            model.addAttribute("onyMe",onyMe);
            model.addAttribute("OwnForumList",list);
        }
        response.setStatus(200);
        return "myPost";
    }

    @ApiOperation("查询指定用户个人中心")
    @ApiImplicitParam(value = "要查看的用户id",name = "userId")
    @GetMapping("/personalCenter/getSpecialUserMessage")
    public String getSpecialUserMessage(Integer userId,@ApiIgnore("model") Model model, @ApiIgnore("session")HttpSession session,@ApiIgnore("response") HttpServletResponse response){
        String isFollow;
        User user = managerService.selectUserById(userId);
        Integer currentUserId = (Integer) session.getAttribute("userId");
        if(user != null){
            if(collectionService.selectFollowByUserIdAndFollowedUserId(currentUserId,userId))
                isFollow = "true";
            else
                isFollow = "false";
            if(Objects.equals(currentUserId, userId)){
                List<ForumText> onyMe = selectForumService.selectOnyMe(userId);
                model.addAttribute("onyMe",onyMe);
            }
            List<ForumText> list = selectForumService.selectOwnForum(userId);
            model.addAttribute("OwnForumList",list);
            model.addAttribute("currentUserMessage",user);
            model.addAttribute("UI",String.format("%08d",user.getId()));
            model.addAttribute("isFollow",isFollow);
            response.setStatus(200);
            return "PersonalCenter";
        } else {
            return "redirect:/select/selectAllAllowForumsFirst";
        }
    }

    @ApiOperation("登录用户修改信息")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "昵称",name = "nickname"),
            @ApiImplicitParam(value = "性别",name = "sex"),
            @ApiImplicitParam(value = "自我介绍",name = "introduce"),
    })
    @PostMapping("/personalCenter/updatePersonMessage")
    public String updatePersonMessage(String nickname, String sex, String introduce, @ApiParam(value = "头像") MultipartFile vatar, @ApiIgnore("model") Model model, @ApiIgnore("session")HttpSession session, @ApiIgnore("response") HttpServletResponse response){
        if(sex.length() <= 1 && nickname.length() <= 10 && introduce.length() <= 200){
            Integer id = (Integer)session.getAttribute("userId");
            User user = new User(null,nickname,null,null,sex,null,introduce,null);
            if(managerService.updateUserMessage(id,user,session,vatar)!=0){
                //成功
                model.addAttribute("isPut","true");  //成功
            } else {
                //失败
                model.addAttribute("isPut", "false");  //失败
            }
        } else {
            //失败
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
        return "redirect:/personalCenter/PCenter";
    }

    @ApiOperation(value = "登录用户发送图片")
    @ApiImplicitParam(value = "话题id",name = "topicId",type = "Integer")
    @PostMapping("/option/sendForumPhoto")
    //这里的photo就是文件的属性的 name
    public String sendForumPhoto(@ApiParam(value = "贴子信息（不必全填）") ForumText forumText,Integer topicId,@ApiParam(value = "图片文件") MultipartFile photo,@ApiIgnore("session") HttpSession session, @ApiIgnore("model")Model model, @ApiIgnore("response") HttpServletResponse response) {
        forumText.setUserId((Integer)session.getAttribute("userId"));
        if(sendForum.putForumPhoto(forumText,photo,session)) {  //上传图片
            String isPut = sendForum.isPut(forumText);
            session.setAttribute("isPut", isPut);
        }
        else
            session.setAttribute("isPut","false");

        //定时发送判断
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){  //不是空字符串
            TimerTask task = sendForum.setTimeTask(forumText.getTime(), forumText.getId());
            if(task != null)
                managerMap.put(forumText.getId(),task);
            else
                sendForum.marketForumTimeToZero(forumText.getId());
        }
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

    @ApiOperation(value = "登录用户发送视频")
    @ApiImplicitParam(value = "话题id",name = "topicId",type = "Integer")
    @PostMapping("/option/sendForumVideo")
    public String sendForumVideo(@ApiParam("发帖的信息(该项不填)") ForumText forumText, @ApiParam("视频文件") MultipartFile video,Integer topicId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
        forumText.setUserId((Integer)session.getAttribute("userId"));
        if(sendForum.putForumVideo(forumText,video,session)) {//上传视频
            String isPut = sendForum.isPut(forumText);
            session.setAttribute("isPut", isPut);
        }
        else
            session.setAttribute("isPut","false");


        //定时发送判断
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){
            TimerTask task = sendForum.setTimeTask(forumText.getTime(), forumText.getId());
            if(task != null)
                managerMap.put(forumText.getId(),task);
            else
                sendForum.marketForumTimeToZero(forumText.getId());
        }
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

    @ApiOperation(value = "登录用户发送文本")
    @ApiImplicitParam(value = "话题id",name = "topicId",type = "Integer")
    @PostMapping("/option/sendForumText")
    public String sendForumText(@ApiParam("发帖的信息(该项不填)") ForumText forumText,Integer topicId,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response){
        forumText.setUserId((Integer)session.getAttribute("userId"));
        if(sendForum.putForumText(forumText)){  //上传文本
            String isPut = sendForum.isPut(forumText);
            session.setAttribute("isPut", isPut);
        }
        else
            session.setAttribute("isPut","false");

        //定时发送判断
        if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){
            TimerTask task = sendForum.setTimeTask(forumText.getTime(), forumText.getId());
            if(task != null)
                managerMap.put(forumText.getId(),task);
            else
                sendForum.marketForumTimeToZero(forumText.getId());
        }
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

    @ApiOperation(value = "登录用户发送图片 + 文本，或视频 + 文本")
    @ApiImplicitParam(value = "话题id",name = "topicId",type = "Integer")
    @PostMapping("/option/sendForumTextAndPhoto")
    public String sendForumTextAndPhoto(@ApiParam("发帖的信息(该项不填)") ForumText forumText,@ApiParam("文件") MultipartFile file,Integer topicId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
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


            //定时发送判断
            if(forumText.getTime() != null && !forumText.getTime().isEmpty() && !forumText.getTime().equals("0")){
                TimerTask task = sendForum.setTimeTask(forumText.getTime(), forumText.getId());
                if(task != null)
                    managerMap.put(forumText.getId(),task);
                else
                    sendForum.marketForumTimeToZero(forumText.getId());
            }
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

    @ApiOperation(value = "登录用户删除贴子")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "要删除的贴子id",name = "forumId"),
            @ApiImplicitParam(value = "要返回的HTML页面名称",name = "HTMLname"),
    })
    @PostMapping("/option/deleteForumSite")
    public String deleteForumSite(Integer forumId,String HTMLname,@ApiIgnore("session") HttpSession session,@ApiIgnore("model")Model model,@ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null){
            Integer[] ids = new Integer[1];
            ids[0] = forumId;
            if(managerService.deleteForum(ids) != 0){
                model.addAttribute("isPut","true");  //成功
            } else{
                model.addAttribute("isPut", "false");  //失败
            }
        } else {
            model.addAttribute("isPut", "false");  //失败
        }
        response.setStatus(200);
        if(HTMLname.equals("draftBox")){
            return "redirect:/select/selectOwnDraftForum";
        } else if(HTMLname.equals("myPost")){
            return "redirect:/personalCenter/toMyContent";
        }
        else {
            return "redirect:/personalCenter/PCenter";
        }
    }

    @ApiOperation(value = "取消定时发送")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "被取消的贴子id",name = "forumId",required = true),
    })
    @GetMapping("/option/cancelTiming")
    public void cancelTiming(Integer forumId,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        //由于定时任务在设置了定时时间后，即被标记为草稿，定时执行时，有标记为非草稿
        //因此，在这里只需要将时间更改为
        if(managerMap.get(forumId) != null){
            if(sendForum.marketForumTimeToZero(forumId)){
                //TODO 成功 就真的取消定时任务
                managerMap.get(forumId).cancel();  //取消定时
                managerMap.remove(forumId);  //删除对该定时任务的管理
                model.addAttribute("isSuccess","true");
            } else {
                //TODO 失败不取消定时任务
                model.addAttribute("isSuccess","false");
            }
            response.setStatus(200);
        }
    }

    @ApiOperation(value = "重新设置定时发送")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "操作的贴子id",name = "forumId",required = true),
            @ApiImplicitParam(value = "重新设置的发送时间",name = "time",required = true),
    })
    @GetMapping("/option/overSetTimingTask")
    @ResponseBody
    public void overSetTimingTask(Integer forumId,String time,@ApiIgnore("response")HttpServletResponse response){
        if(forumId != null && time != null && !time.isEmpty()) {
            if(managerMap.get(forumId) != null){
                //添加新的定时时间
                TimerTask task = sendForum.setTimeTask(time, forumId);
                if(task != null){
                    managerMap.get(forumId).cancel();  //取消原来的定时任务
                    managerMap.remove(forumId);  //从管理中删除
                    managerMap.put(forumId,task);  //加入新的管理定时时间
                    //将数据库中的时间改为新的时间
                    sendForum.setNewTime(forumId, time);
                    response.setStatus(200);
                    return;
                }
            }
            response.setStatus(404);
        }
    }

    @ApiOperation(value = "发布草稿箱中的贴子")
    @ApiImplicitParam(value = "贴子id",name = "forumId",required = true)
    @GetMapping("/option/putOwnDraft")
    public void putOwnDraft(Integer forumId,@ApiIgnore("response")HttpServletResponse response){
        if(sendForum.cancelForumIsDraf(forumId) != 0){
            //成功
        } else {
            //失败
        }
        response.setStatus(200);
    }


    @ApiOperation("查询登录用户的草稿、定时发布、待审核、审核不通过的贴子")
    @GetMapping("/select/selectOwnDraftForum")
    public String selectOwnDraftForum(@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null) {
            List<ForumText> draftForum = selectForumService.selectDraftForum(userId);
            List<ForumText> draftWilhTimeLimit = selectForumService.selectDraftWilhTimeLimitForum(userId);
            List<ForumText> list = selectForumService.selectOwnWillPutForum(userId);
            model.addAttribute("ownWillForum",list);
            model.addAttribute("draftForum",draftForum);
            model.addAttribute("draftWilhTimeLimit",draftWilhTimeLimit);
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
        response.setStatus(200);
        return "draftBox";
    }

    @ApiOperation("增加贴子的点赞量")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(value = "贴子id",name = "forumId"),
    })
    @ResponseBody
    @GetMapping("/forum/addUserLikeForum")
    public void addUserLikeForum(@RequestParam("id")Integer forumId,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("session")HttpSession session){
        Integer userId = (Integer) session.getAttribute("userId");
        if(forumId != null && userId != null) {
            ForumText forum = selectForumService.selectForumById(forumId,-1);
            sendForum.updateForumText(forum,0,true,userId);
        }
        response.setStatus(200);
    }

    @ApiOperation("减少贴子的点赞量")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "贴子id",name = "forumId"),
    })
    @ResponseBody
    @GetMapping("/forum/downUserLikeForum")
    public void downUserLikeForum(@RequestParam("id")Integer forumId,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("session")HttpSession session){
        Integer userId = (Integer) session.getAttribute("userId");
        if(forumId != null && userId != null) {
            ForumText forum = selectForumService.selectForumById(forumId,-1);
            sendForum.updateForumText(forum,0,false,userId);
        }
        response.setStatus(200);
    }
    @ApiOperation("登录用户收藏贴子")
    @ApiImplicitParam(value = "被收藏的贴子id",name = "forumId")
    @ResponseBody
    @GetMapping("/collection/addCollectionForumSite")
    public void addCollectionForumSite(@RequestParam("forumId")Integer forumId,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("model") Model model){
        Integer id = (Integer)session.getAttribute("userId");
        if(forumId != null && collectionService.addCollection(id,forumId) != 0){
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
        response.setStatus(200);
    }

    @ApiOperation("取消收藏")
    @ApiImplicitParam(value = "收藏的id",name = "id")
    @ResponseBody
    @PostMapping("/collection/deleteCollectionForumSite")
    public void deleteCollectionForumSite(Integer id,@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("model") Model model){
        Integer userId = (Integer) session.getAttribute("userId");
        if(id != null && collectionService.deleteCollection(id,userId) != 0){
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
        response.setStatus(200);
    }
    @ApiOperation("查询登录用户的收藏列表")
    @GetMapping("/collection/selectCollectionForumSite")
    public String selectCollectionForumSite(@ApiIgnore("session") HttpSession session,@ApiIgnore("response")HttpServletResponse response,@ApiIgnore("model") Model model){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null){
            List<ForumText> collectionForumList = collectionService.selectOwnCollection(userId);
            model.addAttribute("collectionForumList",collectionForumList);
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
        response.setStatus(200);
        return "collection";
    }

    /**
     * 模糊查询
     */
    @ApiOperation("主页查询发布的贴子")
    @ApiImplicitParam(value = "搜索框的内容",name = "content")
    @PostMapping("/select/selectForumSiteAndUser")
    @ResponseBody
    public Map<String,Object> selectForumSiteAndUser(String content,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        if(content == null){
            content = "??@%^%??@$??!@#%$##^$@%#";  //直接搜索，啥也查不出来
        }
        //创建map集合
        Map<String,Object> map = new HashMap<>();
        //模糊查询用户
        List<User> users = managerService.fuzzyQuery(content);
        //模糊查询贴子
        List<ForumText> list = selectForumService.fuzzyQueryForum(content,content);
        map.put("users",users);
        map.put("forums",list);
        response.setStatus(200);
        return map;
    }

    @ApiOperation("模糊查询自己发的贴子")
    @ApiImplicitParams(value = {
        @ApiImplicitParam(value = "搜索框的内容",name = "content"),
        @ApiImplicitParam(value = "其他的用户id",name = "otherUserId")
    })
    @PostMapping("/select/fuzzyQueryOwnForums")
    @ResponseBody
    public List<ForumText> fuzzyQueryOwnForums(String content,Integer otherUserId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response")HttpServletResponse response){
        Integer userId;
        //模糊查询贴子
        Integer uId = (Integer) session.getAttribute("userId");
        if(otherUserId != null){
            userId = otherUserId;
        } else {
            userId = uId;
        }
        if(userId != null){
             List<ForumText> forumList = selectForumService.fuzzyQueryOwnForum(content, content, userId);
             return forumList;
        }
        response.setStatus(200);
        return null;
    }
    @ApiOperation("自己发的贴子")
    @PostMapping("/select/selectOwnForums")
    public void selectOwnForums(@ApiIgnore("response") HttpServletResponse response,@ApiIgnore("model") Model model,@ApiIgnore("session") HttpSession session){
        Integer userId = (Integer) session.getAttribute("userId");
        List<ForumText> ownForums = selectForumService.selectOwnForum(userId);
        model.addAttribute("ownForums",ownForums);
        response.setStatus(200);
    }

    @ApiOperation("根据id获取用户的信息")
    @GetMapping("/send/intoSendMessage")
    public String intoSendMessage(Integer id,@ApiIgnore("model") Model modle){
        User user = managerService.selectUserById(id);
        if(user != null){
            modle.addAttribute("userMessage",user);
            return "sendMessage";
        } else {
            return "redirect:/select/selectAllAllowForumsFirst";
        }
    }

    @ApiOperation("通过贴子id获取单独的一个贴子信息，返回值：贴子的所有信息")
    @ApiImplicitParam(value = "贴子id",name = "forumId")
    @GetMapping("/select/getForumById")
    public String getForumById(Integer isToPostDetails,Integer forumId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(forumId != null && userId != null){
            ForumText forum = selectForumService.selectForumById(forumId,userId);
            model.addAttribute("forum",forum);
            response.setStatus(200);
            if(isToPostDetails != null){
                return "PostDetails";
            }
            return "post";
        } else {
            response.setStatus(404);
            if(isToPostDetails != null){
                return "PostDetails";
            }
            return "post";
        }
    }

    @ApiOperation("跳转到修改贴子页面")
    @ApiImplicitParam(value = "贴子id",name = "forumId")
    @GetMapping("/update/toEditable")
    public String toEditable(Integer forumId,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(forumId != null){
            ForumText forum = selectForumService.selectForumById(forumId,-1);
            model.addAttribute("forum",forum);
        }
        return "editable";
    }
    @ApiOperation("修改自己的作品")
    @PostMapping("/update/updateForum")
    public String updateForum(Integer isToHTML,@Param("必须有：贴子的id，和作者id") ForumText forum, @Param("图片或视频/可有可无") MultipartFile file, @ApiIgnore("session") HttpSession session, @ApiIgnore("model") Model model, @ApiIgnore("response") HttpServletResponse response){
        if(isToHTML != null){
            Integer userId = (Integer) session.getAttribute("userId");
            if(Objects.equals(forum.getUserId(), userId)) {
                sendForum.updateForum(forum, file, session,isToHTML);
                response.setStatus(200);
                if(isToHTML == 0)
                    return "redirect:/personalCenter/PCenter";
                else if (isToHTML == 1)
                    return "redirect:/select/selectOwnDraftForum";
            }
            response.setStatus(204);
        }
        response.setStatus(404);
        return "redirect:/select/selectAllAllowForumsFirst";
    }

    @ApiOperation("用户添加关注")
    @ApiImplicitParam(value = "被关注人的id",name = "followedUserId")
    @GetMapping("/follow/addFollow")
    public void addFollow(Integer followedUserId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(collectionService.addFollow(userId,followedUserId) != 0){
            //关注成功
            model.addAttribute("isSuccess","true");
            response.setStatus(200);
        }else {
            //关注失败
            model.addAttribute("isSuccess","false");
            response.setStatus(404);
        }
    }
    @ApiOperation("用户取消关注")
    @ApiImplicitParam(value = "被关注人的id",name = "followedUserId")
    @GetMapping("/follow/deleteFollow")
    public void deleteFollow(Integer followedUserId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(collectionService.ddeleteFollow(userId,followedUserId) != 0){
            //关注成功
            model.addAttribute("isSuccess","true");
            response.setStatus(200);
        }else {
            //关注失败
            model.addAttribute("isSuccess","false");
            response.setStatus(404);
        }
    }

    @ApiOperation("查询我关注的人")
    @ApiImplicitParam(value = "要查询的页码",name = "pageNumber")
    @GetMapping("/follow/selectMyFollow")
    public String selectMyFollow(Integer pageNumber,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId != null && pageNumber != null){
            PageInfo<User> myFollow = collectionService.selectFollow(userId, pageNumber);
            model.addAttribute("myFollow",myFollow);
            response.setStatus(200);
        } else {
            response.setStatus(404);
        }
        return "focusPeople";
    }

    @ApiOperation("根据昵称模糊查询我关注的用户")
    @ApiImplicitParam(value = "搜索内容",name = "content")
    @ResponseBody
    @PostMapping("/follow/queryFuzzyMyFollowUser")
    public List<User> queryFuzzyMyFollowUser(String content,@ApiIgnore("session") HttpSession session,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        List<User> myFollowUser = null;
        if(userId != null && content != null){
            myFollowUser = collectionService.queryFuzzyMyFollowUser(userId, content);
            response.setStatus(200);
        } else {
            response.setStatus(404);
        }
        return myFollowUser;
    }

    @ApiOperation("查询关注我的人")
    @ApiImplicitParam(value = "要查询的页码",name = "pageNumber")
    @GetMapping("/follow/selectFollowMe")
    public String selectFollowMe(Integer pageNumber,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        PageInfo<User> followMe = collectionService.selectFollowMe(userId,pageNumber);
        model.addAttribute("followMe",followMe);
        response.setStatus(200);
        return "fans";
    }

    @ApiOperation("删除关注我的人")
    @ApiImplicitParam(value = "关注人的id",name = "followedUserId")
    @ResponseBody
    @GetMapping("/follow/deleteFollowMe")
    public void deleteFollowMe(Integer followedUserId,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        if(collectionService.ddeleteFollow(followedUserId,userId) != 0){
            //成功
            model.addAttribute("isSuccess","true");
            response.setStatus(200);
        }else {
            //失败
            model.addAttribute("isSuccess","false");
            response.setStatus(404);
        }
    }

    @ApiOperation("模糊查询关注我的人")
    @ApiImplicitParam(value = "搜索内容",name = "content")
    @ResponseBody
    @PostMapping("/follow/queryFuzzyFollowMe")
    public List<User> queryFuzzyFollowMe(String content,@ApiIgnore("session") HttpSession session,@ApiIgnore("response") HttpServletResponse response){
        Integer userId = (Integer) session.getAttribute("userId");
        List<User> myFollowUser = null;
        if(userId != null && content != null){
            myFollowUser = collectionService.queryFuzzyMyFollowMe(userId, content);
            response.setStatus(200);
        } else {
            response.setStatus(404);
        }
        return myFollowUser;
    }

    @ApiOperation("查找所有话题 --- 其一")
    @GetMapping("/UserTopic/selectAllTopicOne")
    public String selectAllTopicOne(Integer pageNumber,@ApiIgnore("model") Model model){
        PageInfo<Topic> topics = topicService.selectAllTopic(pageNumber);;
        List<Topic> topicForumImg = topicService.selectForumImgWithThreeForumImg(topics.getList().get(0).getId(),topics.getList().get(topics.getSize()-1).getId());
        String[] str = new String[3];
        int i = 0;
        for(Topic t : topics.getList()){
            for(Topic t2 : topicForumImg){
                if(Objects.equals(t.getId(), t2.getId())){
                   str[i++] = t2.getForumImg();
                }
            }
            t.setImgs(str);
            i = 0;
            str = new String[3];
        }
        model.addAttribute("allTopic",topics);
        return "allTopic";
    }

    @ApiOperation("查找所有话题 --- 其二")
    @GetMapping("/UserTopic/selectAllTopicTwo")
    @ResponseBody
    public PageInfo<Topic> selectAllTopicTwo(Integer pageNumber,@ApiIgnore("model") Model model){
        PageInfo<Topic> topics = topicService.selectAllTopic(pageNumber);
        List<Topic> topicForumImg = topicService.selectForumImgWithThreeForumImg(topics.getList().get(0).getId(), topics.getList().get(topics.getSize() - 1).getId());
        String[] str = new String[3];
        int i = 0;
        for(Topic t : topics.getList()){
            for(Topic t2 : topicForumImg){
                if(Objects.equals(t.getId(), t2.getId())){
                    str[i++] = t2.getForumImg();
                }
            }
            t.setImgs(str);
            i = 0;
            str = new String[3];
        }
        return topics;
    }

    @ApiOperation("用户退出话题")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(value = "话题id",name = "topicId")
    })
    @ResponseBody
    @PostMapping("/topic/participateOutTopic")
    public void participateOutTopic(Integer topicId,@ApiIgnore("model") Model model,@ApiIgnore("session") HttpSession session){
        Integer userId = (Integer) session.getAttribute("userId");
        if(topicService.removeUserOfThisTopic(userId,topicId) != 0){
            model.addAttribute("isSuccess","true");
        } else {
            model.addAttribute("isSuccess","false");
        }
    }

    @ApiOperation("单独查询某一个和话题的所有信息以及用户信息")
    @ApiImplicitParam(value = "要查看的话题id",name = "topicId")
    @GetMapping("/topic/findOneTopic")
    public String findOneTopic(Integer topicId,@ApiIgnore("isInsert")String isInsert,@ApiIgnore("session") HttpSession session,@ApiIgnore("model") Model model,@ApiIgnore("response") HttpServletResponse response){
        if(isInsert == null){
            //话题浏览量 + 1
            topicService.changeParticipateAndViewCount(topicId,0,true);
        }
        //查询该话题贴子的所有信息 包括 该话题最新的一个贴子的发布时间
        Topic topic = topicService.selectOneTopicById(topicId);
        List<ForumText> topics = topicService.selectThisTopic(topicId);
        List<User> users = topicService.selectAllUserOfThisTopic(topicId);
        String isPut = (String) session.getAttribute("isPut");
        session.removeAttribute("isPut");
        model.addAttribute("isPut",isPut);
        session.setAttribute("topicId",topic.getId());
        model.addAttribute("topic",topic);
        model.addAttribute("topics",topics);
        model.addAttribute("users",users);
        response.setStatus(200);
        return "topicContent";
    }

    @ApiOperation("查询热门话题")
    @GetMapping("/topic/selectHotTopic")
    public String selectHotTopic(@ApiIgnore("model") Model model){
        List<Topic> topics = topicService.selectHighPartAndView();
        List<Topic> topicSixForumImg = topicService.selectHighViewAndParticipateForumImg();
        String[] str = new String[6];
        int i = 0;
        for(Topic t : topics){
            for(Topic t2 : topicSixForumImg){
                if(Objects.equals(t.getId(), t2.getId())){
                    str[i++] = t2.getForumImg();
                }
            }
            t.setImgs(str);
            i = 0;
            str = new String[6];
        }
        model.addAttribute("hotTopics",topics);
        return "topic";
    }

    @ApiOperation("查询用户参与过的话题")
    @GetMapping("/topic/selectAllUserParticipateTopic")
    public String selectAllUserParticipateTopic(@ApiIgnore("model")Model model,@ApiIgnore("session") HttpSession session){
        Integer userId = (Integer) session.getAttribute("userId");
        List<Topic> myParticipateTopic = topicService.selectAllUserParticateTopic(userId);
        List<Topic> topicsImg = topicService.selectMyParticipateTopicImg(userId);
        String[] str = new String[3];
        int i = 0;
        for(Topic t1: myParticipateTopic){
            for(Topic t2 : topicsImg){
                if(Objects.equals(t1.getId(), t2.getId())){
                    str[i++] = t2.getForumImg();
                }
            }
            t1.setImgs(str);
            i = 0;
            str = new String[3];
        }
        model.addAttribute("myParticipateTopic",myParticipateTopic);
        return "joined";
    }
}
