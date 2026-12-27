package com.practice.adv.ch15.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Service
public class DictService {

    private final JdbcTemplate jdbcTemplate;

    public DictService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 创建字典，并顺便插入一条默认字典数据。
     *
     * @param dictName 字典名
     * @param failAt   0 不失败；1 在第一次插入之后抛异常；2 在两次插入都完成后抛异常
     * @return 新字典的 id
     */
    // TODO E15-1: 给方法加上 @Transactional（import org.springframework.transaction.annotation.Transactional），
    //             使得 failAt 为 1 或 2 时，已经执行的插入操作全部回滚
    public Integer create(String dictName, int failAt) {
        jdbcTemplate.update("insert into system_dict(name) values (?)", dictName);
        if (failAt == 1) {
            throw new RuntimeException("模拟业务异常：第一步插入后出错");
        }

        Integer dictId = jdbcTemplate.queryForObject("select max(id) from system_dict", Integer.class);
        jdbcTemplate.update(
                "insert into system_dict_data(dict_id, label, data_value, created_at) values (?, ?, ?, ?)",
                dictId, "默认数据", "default", Timestamp.valueOf(LocalDateTime.now()));

        if (failAt == 2) {
            throw new RuntimeException("模拟业务异常：第二步插入后出错");
        }
        return dictId;
    }
}
