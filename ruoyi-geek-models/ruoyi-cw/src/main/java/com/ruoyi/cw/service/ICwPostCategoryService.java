package com.ruoyi.cw.service;

import com.ruoyi.cw.domain.CwPostCategory;

import java.util.List;

/**
 * 作品分类Service接口
 *
 * @author ruoyi
 * @date 2026-01-21
 */
public interface ICwPostCategoryService
{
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
    public List<CwPostCategory> selectCwPostCategoryMyList(CwPostCategory cwPostCategory);

    /**
     * 新增作品分类
     *
     * @param cwPostCategory 作品分类
     * @return 结果
     */
    public int insertCwPostCategory(CwPostCategory cwPostCategory);
    public int myInsertCwPostCategory(CwPostCategory cwPostCategory);

    /**
     * 修改作品分类
     *
     * @param cwPostCategory 作品分类
     * @return 结果
     */
    public int updateCwPostCategory(CwPostCategory cwPostCategory);

    /**
     * 批量删除作品分类
     *
     * @param ids 需要删除的作品分类主键集合
     * @return 结果
     */
    public int deleteCwPostCategoryByIds(Long[] ids);

    /**
     * 删除作品分类信息
     *
     * @param id 作品分类主键
     * @return 结果
     */
    public int deleteCwPostCategoryById(Long id);
}
