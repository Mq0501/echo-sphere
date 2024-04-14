package ForumSite.service.impl;

import ForumSite.mapper.ForumTextMapper;
import ForumSite.pojo.ForumText;
import ForumSite.service.SendForum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SendForumImpl implements SendForum {
    @Autowired
    private ForumTextMapper forumTextMapper;

    @Override
    public boolean putForumText(ForumText forumText) {
       /*编写图片和视频的本地服务器的储存路径*/
        //获取
        String textImgPath = forumText.getTextImgPath();
        String textVideoPath = forumText.getTextVideoPath();
        //编写
//        String path =
        return false;
    }
}
