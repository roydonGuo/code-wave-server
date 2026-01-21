package com.ruoyi.cw.controller;

import java.util.List;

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
import com.ruoyi.cw.domain.CwPostCategory;
import com.ruoyi.cw.service.ICwPostCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

/**
 * 作品分类Controller
 *
 * @author ruoyi
 * @date 2026-01-21
 */
@RestController
@RequestMapping("/cw/postCategory")
@Tag(name = "【作品分类】管理")
public class CwPostCategoryController extends BaseController {
    @Autowired
    private ICwPostCategoryService cwPostCategoryService;

    /**
     * 查询作品分类列表
     */
    @Operation(summary = "查询作品分类列表")
    @PreAuthorize("@ss.hasPermi('cw:postCategory:list')")
    @GetMapping("/list")
    public TableDataInfo list(CwPostCategory cwPostCategory) {
        startPage();
        List<CwPostCategory> list = cwPostCategoryService.selectCwPostCategoryList(cwPostCategory);
        return getDataTable(list);
    }

    /**
     * 导出作品分类列表
     */
    @Operation(summary = "导出作品分类列表")
    @PreAuthorize("@ss.hasPermi('cw:postCategory:export')")
    @Log(title = "作品分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CwPostCategory cwPostCategory) {
        List<CwPostCategory> list = cwPostCategoryService.selectCwPostCategoryList(cwPostCategory);
        ExcelUtil<CwPostCategory> util = new ExcelUtil<CwPostCategory>(CwPostCategory.class);
        util.exportExcel(response, list, "作品分类数据");
    }

    /**
     * 获取作品分类详细信息
     */
    @Operation(summary = "获取作品分类详细信息")
    @PreAuthorize("@ss.hasPermi('cw:postCategory:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(cwPostCategoryService.selectCwPostCategoryById(id));
    }

    /**
     * 新增作品分类
     */
    @Operation(summary = "新增作品分类")
    @PreAuthorize("@ss.hasPermi('cw:postCategory:add')")
    @Log(title = "作品分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CwPostCategory cwPostCategory) {
        return toAjax(cwPostCategoryService.insertCwPostCategory(cwPostCategory));
    }

    /**
     * 修改作品分类
     */
    @Operation(summary = "修改作品分类")
    @PreAuthorize("@ss.hasPermi('cw:postCategory:edit')")
    @Log(title = "作品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CwPostCategory cwPostCategory) {
        return toAjax(cwPostCategoryService.updateCwPostCategory(cwPostCategory));
    }

    /**
     * 删除作品分类
     */
    @Operation(summary = "删除作品分类")
    @PreAuthorize("@ss.hasPermi('cw:postCategory:remove')")
    @Log(title = "作品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable(name = "ids") Long[] ids) {
        return toAjax(cwPostCategoryService.deleteCwPostCategoryByIds(ids));
    }

//    app端相关接口

    @Operation(summary = "查询作品分类列表")
    @GetMapping("/myList")
    public TableDataInfo myList(CwPostCategory cwPostCategory) {
        startPage();
        List<CwPostCategory> list = cwPostCategoryService.selectCwPostCategoryMyList(cwPostCategory);
        return getDataTable(list);
    }

    /**
     * 新增作品分类
     */
    @Operation(summary = "新增作品分类")
    @Log(title = "作品分类", businessType = BusinessType.INSERT)
    @PostMapping("/mySave")
    public AjaxResult mySave(@RequestBody CwPostCategory cwPostCategory) {
        return toAjax(cwPostCategoryService.myInsertCwPostCategory(cwPostCategory));
    }
}
