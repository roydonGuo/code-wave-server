package com.ruoyi.cw.controller;

import java.util.List;

import com.ruoyi.cw.domain.CwPostCategory;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.cw.domain.CwPost;
import com.ruoyi.cw.service.ICwPostService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

/**
 * 作品Controller
 *
 * @author ruoyi
 * @date 2026-01-21
 */
@RestController
@RequestMapping("/cw/post")
@Tag(name = "【作品】管理")
public class CwPostController extends BaseController {
    @Autowired
    private ICwPostService cwPostService;

    /**
     * 查询作品列表
     */
    @Operation(summary = "查询作品列表")
    @PreAuthorize("@ss.hasPermi('cw:post:list')")
    @GetMapping("/list")
    public TableDataInfo list(CwPost cwPost) {
        startPage();
        List<CwPost> list = cwPostService.selectCwPostList(cwPost);
        return getDataTable(list);
    }

    /**
     * 导出作品列表
     */
    @Operation(summary = "导出作品列表")
    @PreAuthorize("@ss.hasPermi('cw:post:export')")
    @Log(title = "作品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CwPost cwPost) {
        List<CwPost> list = cwPostService.selectCwPostList(cwPost);
        ExcelUtil<CwPost> util = new ExcelUtil<CwPost>(CwPost.class);
        util.exportExcel(response, list, "作品数据");
    }

    /**
     * 获取作品详细信息
     */
    @Operation(summary = "获取作品详细信息")
    @PreAuthorize("@ss.hasPermi('cw:post:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(cwPostService.selectCwPostById(id));
    }

    /**
     * 新增作品
     */
    @Operation(summary = "新增作品")
    @PreAuthorize("@ss.hasPermi('cw:post:add')")
    @Log(title = "作品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CwPost cwPost) {
        return toAjax(cwPostService.insertCwPost(cwPost));
    }

    /**
     * 修改作品
     */
    @Operation(summary = "修改作品")
    @PreAuthorize("@ss.hasPermi('cw:post:edit')")
    @Log(title = "作品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CwPost cwPost) {
        return toAjax(cwPostService.updateCwPost(cwPost));
    }

    /**
     * 删除作品
     */
    @Operation(summary = "删除作品")
    @PreAuthorize("@ss.hasPermi('cw:post:remove')")
    @Log(title = "作品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable(name = "ids") Long[] ids) {
        return toAjax(cwPostService.deleteCwPostByIds(ids));
    }

    // app 相关接口
    @Operation(summary = "查询作品列表")
    @GetMapping("/myList")
    public TableDataInfo myList(CwPost cwPost) {
        startPage();
        List<CwPost> list = cwPostService.selectCwPostMyList(cwPost);
        return getDataTable(list);
    }

    /**
     * 新增作品
     */
    @Operation(summary = "新增作品")
    @Log(title = "作品", businessType = BusinessType.INSERT)
    @PostMapping("/mySave")
    public AjaxResult mySave(@RequestBody CwPost cwPost) {
        return toAjax(cwPostService.myInsertCwPost(cwPost));
    }
}
