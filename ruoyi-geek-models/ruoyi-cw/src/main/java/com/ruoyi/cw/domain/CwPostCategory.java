package com.ruoyi.cw.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 作品分类对象 cw_post_category
 *
 * @author ruoyi
 * @date 2026-01-21
 */
@Schema(description = "作品分类对象")
public class CwPostCategory extends BaseEntity {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */
    @Schema(title = "主键")
    private Long id;

    /**
     * 用户id
     */
    @Schema(title = "用户id")
    @Excel(name = "用户id")
    private Long userId;

    /**
     * 分类名
     */
    @Schema(title = "分类名")
    @Excel(name = "分类名")
    private String name;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }


    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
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
                .append("userId", getUserId())
                .append("name", getName())
                .toString();
    }
}
