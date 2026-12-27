package com.practice.adv.ch22.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.practice.adv.ch22.dao.SystemDictMapper;
import com.practice.adv.ch22.entity.SystemDict;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SystemDictService {

    private final SystemDictMapper systemDictMapper;

    public SystemDictService(SystemDictMapper systemDictMapper) {
        this.systemDictMapper = systemDictMapper;
    }

    // TODO E22-4: new SystemDict 设置 name / code / scopes，调用 systemDictMapper.insert(entity)，
    //             最后返回 entity.getId()
    public Integer create(String name, String code, String scopes) {
        return null;
    }

    // TODO E22-4: 用 QueryWrapper 查询指定 scope 的全部字典，按 createdAt 倒序：
    //   QueryWrapper<SystemDict> wrapper = new QueryWrapper<>();
    //   wrapper.lambda().eq(SystemDict::getScopes, scope).orderByDesc(SystemDict::getCreatedAt);
    //   return systemDictMapper.selectList(wrapper);
    public List<SystemDict> listByScope(String scope) {
        return List.of();
    }

    // TODO E22-4: 分页查询 scope 下的字典；name 不为空时按 name 模糊查询；按 createdAt 倒序：
    //   QueryWrapper<SystemDict> wrapper = new QueryWrapper<>();
    //   wrapper.lambda()
    //       .like(name != null && !name.isEmpty(), SystemDict::getName, name)
    //       .eq(SystemDict::getScopes, scope)
    //       .orderByDesc(SystemDict::getCreatedAt);
    //   return systemDictMapper.selectPage(new Page<>(pageNo, pageSize), wrapper);
    public Page<SystemDict> page(String scope, String name, int pageNo, int pageSize) {
        return null;
    }

    // TODO E22-4: 根据 code 判断字典是否存在（selectCount(wrapper) > 0 或 exists(wrapper)）
    public boolean existsByCode(String code) {
        return false;
    }

    // TODO E22-4: 根据 id 更新 name：selectById 取出 old，old.setName(newName)，
    //             再 updateById(old)，返回影响行数 > 0
    public boolean rename(Integer id, String newName) {
        return false;
    }
}
