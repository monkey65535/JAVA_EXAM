package com.practice.adv.ch22.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

@TableName("system_dict_data")
public class SystemDictData {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private Integer dictId;

    private String label;

    private String dataValue;

    private Integer sortNo;

    private LocalDateTime createdAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getDictId() { return dictId; }
    public void setDictId(Integer dictId) { this.dictId = dictId; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getDataValue() { return dataValue; }
    public void setDataValue(String dataValue) { this.dataValue = dataValue; }
    public Integer getSortNo() { return sortNo; }
    public void setSortNo(Integer sortNo) { this.sortNo = sortNo; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
