package com.ruoyi.cw.mapper;

import com.ruoyi.cw.domain.CwPostCategory;

import java.util.List;

/**
 * 作品分类Mapper接口
 *
 * @author ruoyi
 * @date 2026-01-21
 */
public interface CwPostCategoryMapper {
    /**
     * 查询作品分类
     *
     * @param id 作品分类主键
     * @return 作品分类
     */
    public CwPostCategory selectCwPostCategoryById(Long id);

    /**
     * 查询作品分类列表
     *
     * @param cwPostCategory 作品分类
     * @return 作品分类集合
     */
    public List<CwPostCategory> selectCwPostCategoryList(CwPostCategory cwPostCategory);

    /**
     * 新增作品分类
     *
     * @param cwPostCategory 作品分类
     * @return 结果
     */
    public int insertCwPostCategory(CwPostCategory cwPostCategory);

    /**
     * 修改作品分类
     *
     * @param cwPostCategory 作品分类
     * @return 结果
     */
    public int updateCwPostCategory(CwPostCategory cwPostCategory);

    /**
     * 删除作品分类
     *
     * @param id 作品分类主键
     * @return 结果
     */
    public int deleteCwPostCategoryById(Long id);

    /**
     * 批量删除作品分类
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCwPostCategoryByIds(Long[] ids);
}
