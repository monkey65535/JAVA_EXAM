package com.practice.adv.ch22.entity;

import java.time.LocalDateTime;

// TODO E22-1: 类上加 @TableName("system_dict")
public class SystemDict {

    // TODO E22-1: 加 @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private String name;

    private String code;

    private String scopes;

    private String remark;

    // TODO E22-2: 加 @TableField(value = "created_by", fill = FieldFill.INSERT)
    private Integer createdBy;

    // TODO E22-2: 加 @TableField(value = "created_at", fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    // TODO E22-2: 加 @TableField(value = "updated_by", fill = FieldFill.UPDATE)
    private Integer updatedBy;

    // TODO E22-2: 加 @TableField(value = "updated_at", fill = FieldFill.UPDATE)
    private LocalDateTime updatedAt;

    // TODO E22-2: 加 @TableField("deleted")
    private Boolean deleted;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getScopes() { return scopes; }
    public void setScopes(String scopes) { this.scopes = scopes; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Integer getCreatedBy() { return createdBy; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Integer getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(Integer updatedBy) { this.updatedBy = updatedBy; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public Boolean getDeleted() { return deleted; }
    public void setDeleted(Boolean deleted) { this.deleted = deleted; }
}
