package com.ruoyi.cw.mapper;

import java.util.List;
import com.ruoyi.cw.domain.CwPost;

/**
 * 作品Mapper接口
 *
 * @author ruoyi
 * @date 2026-01-21
 */
public interface CwPostMapper
{
    /**
     * 查询作品
     *
     * @param id 作品主键
     * @return 作品
     */
    public CwPost selectCwPostById(Long id);

    /**
     * 查询作品列表
     *
     * @param cwPost 作品
     * @return 作品集合
     */
    public List<CwPost> selectCwPostList(CwPost cwPost);

    /**
     * 新增作品
     *
     * @param cwPost 作品
     * @return 结果
     */
    public int insertCwPost(CwPost cwPost);

    /**
     * 修改作品
     *
     * @param cwPost 作品
     * @return 结果
     */
    public int updateCwPost(CwPost cwPost);

    /**
     * 删除作品
     *
     * @param id 作品主键
     * @return 结果
     */
    public int deleteCwPostById(Long id);

    /**
     * 批量删除作品
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCwPostByIds(Long[] ids);
}
