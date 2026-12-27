package com.practice.ch10;

import com.practice.common.Check;

/**
 * J10-3 · Java-10 集合：泛型（Generic）
 * 先把同包的 Result.java 按 TODO 补全，再运行本类。
 */
public class J10Generic {

    public static void main(String[] args) {
        Check.begin("J10 泛型：Result<T>");

        Result<Integer> ok = Result.ok(100);
        Check.isTrue("Result.ok 返回不为 null", ok != null);
        if (ok != null) {
            Check.isTrue("ok.isSuccess()", ok.isSuccess());
            Check.eq("ok.getData()", ok.getData(), 100);
            Check.eq("ok.getMessage()", ok.getMessage(), "ok");

            Result<String> mapped = ok.map(n -> "¥" + n);
            Check.isTrue("map 返回不为 null", mapped != null);
            if (mapped != null) {
                Check.isTrue("map 后仍为成功", mapped.isSuccess());
                Check.eq("map 后 data 类型变成 String", mapped.getData(), "¥100");
                Check.eq("map 后 message 仍为 ok", mapped.getMessage(), "ok");
            }
        }

        Result<String> err = Result.fail("库存不足");
        Check.isTrue("Result.fail 返回不为 null", err != null);
        if (err != null) {
            Check.isTrue("fail.isSuccess() 为 false", !err.isSuccess());
            Check.eq("fail.getData() 为 null", err.getData(), null);
            Check.eq("fail.getMessage()", err.getMessage(), "库存不足");

            Result<Integer> mappedErr = err.map(s -> s.length());
            Check.isTrue("失败结果 map 后仍为失败", mappedErr != null && !mappedErr.isSuccess());
            Check.eq("失败结果 map 后 message 不变",
                    mappedErr == null ? null : mappedErr.getMessage(), "库存不足");
            Check.eq("失败结果 map 后 data 仍为 null",
                    mappedErr == null ? null : mappedErr.getData(), null);
        }

        Check.end();
    }
}
