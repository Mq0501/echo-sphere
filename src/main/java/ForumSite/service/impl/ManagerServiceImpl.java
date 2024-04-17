package ForumSite.service.impl;

import ForumSite.mapper.UserMapper;
import ForumSite.pojo.User;
import ForumSite.service.ManagerService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    UserMapper userMapper;
    @Override
    public PageInfo<User> selectUserPage(int pageNumber) {
        PageHelper.startPage(pageNumber,5); //每个页面显示 5 条用户信息
        //查询所有用户
        List<User> usersList = userMapper.selectAlluser();
        //navigatePages ：导航页数  上一页 2 3 4 下一页 导航页数为 3
        PageInfo<User> page = new PageInfo(usersList,3);
        return page;
    }
}
