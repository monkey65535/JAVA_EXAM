package com.practice.ch03;

import com.practice.ch03.order.Log;
import com.practice.common.Check;

/**
 * J03 · Java-3 包 & import
 * 文档对应：
 *   · 包 = 前端用来划分模块的目录；每个 java 类都需要通过 package 指定包；
 *     基础包名统一为“公司域名倒过来”，例如 com.douyin、com.alibaba（本项目用 com.practice）。
 *   · import 用于引入其它 java 类：import 包名.类名; 也可以用通配符 import com.alibaba.*;
 *
 * 任务：
 *   1) 打开本类看第一行 package com.practice.ch03; 和第 3 行 import com.practice.ch03.order.Log;
 *   2) 去补全 order/Log.java 的构造方法与 format()；
 *   3) 本类 main 里用到了 Log，但没有写全限定名，靠的就是 import。
 * 思考（写在注释里）：如果删掉 import，只写 Log log = new Log(...)，能编译吗？要怎么写才行？
 */
public class J03PackageImport {

    public static void main(String[] args) {
        Check.begin("J03 包与 import");

        Log log = new Log("INFO", "创建订单");

        Check.eq("J03 所在包", J03PackageImport.class.getPackage().getName(), "com.practice.ch03");
        Check.eq("Log 所在包（注意第一行 package）", Log.class.getPackage().getName(), "com.practice.ch03.order");
        Check.eq("Log 简单类名", Log.class.getSimpleName(), "Log");
        Check.eq("有参构造 + format()", log.format(), "[INFO] 创建订单");

        log.setLevel("ERROR");
        log.setMessage("库存不足");
        Check.eq("setter 修改后 format()", log.format(), "[ERROR] 库存不足");

        Check.end();
    }
}
