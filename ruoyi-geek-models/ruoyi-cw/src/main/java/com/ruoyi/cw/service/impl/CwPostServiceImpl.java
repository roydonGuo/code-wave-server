package com.ruoyi.cw.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.cw.mapper.CwPostMapper;
import com.ruoyi.cw.domain.CwPost;
import com.ruoyi.cw.service.ICwPostService;

/**
 * 作品Service业务层处理
 *
 * @author ruoyi
 * @date 2026-01-21
 */
@Service
public class CwPostServiceImpl implements ICwPostService {
    @Autowired
    private CwPostMapper cwPostMapper;

    /**
     * 查询作品
     *
     * @param id 作品主键
     * @return 作品
     */
    @Override
    public CwPost selectCwPostById(Long id) {
        return cwPostMapper.selectCwPostById(id);
    }

    /**
     * 查询作品列表
     *
     * @param cwPost 作品
     * @return 作品
     */
    @Override
    public List<CwPost> selectCwPostList(CwPost cwPost) {
        return cwPostMapper.selectCwPostList(cwPost);
    }

    @Override
    public List<CwPost> selectCwPostMyList(CwPost cwPost) {
        cwPost.setUserId(SecurityUtils.getUserId());
        return cwPostMapper.selectCwPostList(cwPost);
    }

    /**
     * 新增作品
     *
     * @param cwPost 作品
     * @return 结果
     */
    @Override
    public int insertCwPost(CwPost cwPost) {
        cwPost.setCreateTime(DateUtils.getNowDate());
        return cwPostMapper.insertCwPost(cwPost);
    }

    @Override
    public int myInsertCwPost(CwPost cwPost) {
        cwPost.setCreateTime(DateUtils.getNowDate());
        cwPost.setUserId(SecurityUtils.getUserId());
        return cwPostMapper.insertCwPost(cwPost);
    }

    /**
     * 修改作品
     *
     * @param cwPost 作品
     * @return 结果
     */
    @Override
    public int updateCwPost(CwPost cwPost) {
        cwPost.setUpdateTime(DateUtils.getNowDate());
        return cwPostMapper.updateCwPost(cwPost);
    }

    /**
     * 批量删除作品
     *
     * @param ids 需要删除的作品主键
     * @return 结果
     */
    @Override
    public int deleteCwPostByIds(Long[] ids) {
        return cwPostMapper.deleteCwPostByIds(ids);
    }

    /**
     * 删除作品信息
     *
     * @param id 作品主键
     * @return 结果
     */
    @Override
    public int deleteCwPostById(Long id) {
        return cwPostMapper.deleteCwPostById(id);
    }
}
