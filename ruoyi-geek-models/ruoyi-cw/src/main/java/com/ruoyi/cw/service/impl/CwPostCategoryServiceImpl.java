package com.ruoyi.cw.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.cw.domain.CwPostCategory;
import com.ruoyi.cw.mapper.CwPostCategoryMapper;
import com.ruoyi.cw.service.ICwPostCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 作品分类Service业务层处理
 *
 * @author ruoyi
 * @date 2026-01-21
 */
@Service
public class CwPostCategoryServiceImpl implements ICwPostCategoryService {
    @Autowired
    private CwPostCategoryMapper cwPostCategoryMapper;

    /**
     * 查询作品分类
     *
     * @param id 作品分类主键
     * @return 作品分类
     */
    @Override
    public CwPostCategory selectCwPostCategoryById(Long id) {
        return cwPostCategoryMapper.selectCwPostCategoryById(id);
    }

    /**
     * 查询作品分类列表
     *
     * @param cwPostCategory 作品分类
     * @return 作品分类
     */
    @Override
    public List<CwPostCategory> selectCwPostCategoryList(CwPostCategory cwPostCategory) {
        return cwPostCategoryMapper.selectCwPostCategoryList(cwPostCategory);
    }

    @Override
    public List<CwPostCategory> selectCwPostCategoryMyList(CwPostCategory cwPostCategory) {
        cwPostCategory.setUserId(SecurityUtils.getUserId());
        return cwPostCategoryMapper.selectCwPostCategoryList(cwPostCategory);
    }

    /**
     * 新增作品分类
     *
     * @param cwPostCategory 作品分类
     * @return 结果
     */
    @Override
    public int insertCwPostCategory(CwPostCategory cwPostCategory) {
        cwPostCategory.setCreateTime(DateUtils.getNowDate());
        return cwPostCategoryMapper.insertCwPostCategory(cwPostCategory);
    }

    @Override
    public int myInsertCwPostCategory(CwPostCategory cwPostCategory) {
        cwPostCategory.setCreateTime(DateUtils.getNowDate());
        cwPostCategory.setUserId(SecurityUtils.getUserId());
        return cwPostCategoryMapper.insertCwPostCategory(cwPostCategory);
    }

    /**
     * 修改作品分类
     *
     * @param cwPostCategory 作品分类
     * @return 结果
     */
    @Override
    public int updateCwPostCategory(CwPostCategory cwPostCategory) {
        cwPostCategory.setUpdateTime(DateUtils.getNowDate());
        return cwPostCategoryMapper.updateCwPostCategory(cwPostCategory);
    }

    /**
     * 批量删除作品分类
     *
     * @param ids 需要删除的作品分类主键
     * @return 结果
     */
    @Override
    public int deleteCwPostCategoryByIds(Long[] ids) {
        return cwPostCategoryMapper.deleteCwPostCategoryByIds(ids);
    }

    /**
     * 删除作品分类信息
     *
     * @param id 作品分类主键
     * @return 结果
     */
    @Override
    public int deleteCwPostCategoryById(Long id) {
        return cwPostCategoryMapper.deleteCwPostCategoryById(id);
    }
}
