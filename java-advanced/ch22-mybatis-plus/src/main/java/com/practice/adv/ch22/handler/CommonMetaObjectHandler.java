package com.practice.adv.ch22.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CommonMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        // TODO E22-2: 自动填充 createdBy / createdAt：
        //   this.strictInsertFill(metaObject, "createdBy", Integer.class, 1);
        //   this.strictInsertFill(metaObject, "createdAt", LocalDateTime.class, LocalDateTime.now());
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        // TODO E22-2: 自动填充 updatedBy / updatedAt：
        //   this.strictUpdateFill(metaObject, "updatedBy", Integer.class, 1);
        //   this.strictUpdateFill(metaObject, "updatedAt", LocalDateTime.class, LocalDateTime.now());
    }
}
