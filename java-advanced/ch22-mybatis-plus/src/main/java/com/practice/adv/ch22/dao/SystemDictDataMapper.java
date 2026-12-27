package com.practice.adv.ch22.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.practice.adv.ch22.entity.SystemDictData;

import java.util.List;

public interface SystemDictDataMapper extends BaseMapper<SystemDictData> {

    // TODO E22-5: 用注解方式写 SQL 映射：
    //   @Select("select * from system_dict_data where dict_id = #{dictId} order by sort_no")
    //   实现按字典 id 查询它的所有字典数据
    List<SystemDictData> selectByDictId(Integer dictId);
}
