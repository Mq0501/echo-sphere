package ForumSite.mapper;

import ForumSite.pojo.ForumText;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface LabelMapper {

    /**
     * 查找所有贴子的标签
     * @return 贴子标签集合
     */
    List<Map<String,String>> selectAllForumTextLabel();

    /**
     * 根据贴子的标签查询用该标签贴子的所有信息
     * @param label 标签
     * @return 返回该标签下的所有贴子
     */
    List<ForumText> selectForumTextByLabel(@Param("label") String label);

    /**
     * 修改修改话题
     * @param oldLabel 旧的标签
     * @param newLabel 新的标签
     * @return 影响数据库的行数
     */
    int modifyForumTextLabel(@Param("oldLabel") String oldLabel, @Param("newLabel")String newLabel);
}
