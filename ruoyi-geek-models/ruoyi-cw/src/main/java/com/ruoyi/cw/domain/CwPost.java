package com.ruoyi.cw.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 作品对象 cw_post
 *
 * @author ruoyi
 * @date 2026-01-21
 */
@Schema(description = "作品对象")
public class CwPost extends BaseEntity {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */
    @Schema(title = "主键")
    private Long id;

    /**
     * 标题
     */
    @Schema(title = "标题")
    @Excel(name = "标题")
    private String title;

    /**
     * 内容
     */
    @Schema(title = "内容")
    @Excel(name = "内容")
    private String content;

    /**
     * 用户id
     */
    @Schema(title = "用户id")
    @Excel(name = "用户id")
    private Long userId;

    /**
     * 分类id
     */
    @Schema(title = "分类id")
    @Excel(name = "分类id")
    private Long categoryId;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }


    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }


    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }


    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getCategoryId() {
        return categoryId;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .append("title", getTitle())
                .append("content", getContent())
                .append("userId", getUserId())
                .append("categoryId", getCategoryId())
                .toString();
    }
}
