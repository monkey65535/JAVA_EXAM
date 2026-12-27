package com.practice.adv.ch03.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * 接口参数接收练习。类上需要补 @RestController 与 @RequestMapping("/test")。
 */
// TODO E03-5: 给类加上 @RestController 与 @RequestMapping("/test")，再按每个方法注释补注解和参数绑定
public class ParamController {

    // TODO E03-5-1: GET /test/hello1?arg=1
    //               @RequestParam(name = "arg") 绑定到 argument，返回 "hello1:" + argument
    public String hello1(String argument) {
        return null;
    }

    // TODO E03-5-2: GET /test/hello2/1（路径占位）
    //               @PathVariable 绑定到 id，返回 "hello2:" + id
    public String hello2(Integer id) {
        return null;
    }

    // TODO E03-5-3: POST /test/hello3，请求体为 JSON {"name":"tom","age":18}
    //               @RequestBody 绑定到 params，返回 "hello3:" + params.get("name") + ":" + params.get("age")
    public String hello3(Map<String, Object> params) {
        return null;
    }

    // TODO E03-5-4: POST /test/hello4，multipart 表单字段名为 file
    //               @RequestParam("file") 绑定到 file，返回 "hello4:" + file.getOriginalFilename() + ":" + file.getSize()
    public String hello4(MultipartFile file) {
        return null;
    }

    // TODO E03-5-5: POST /test/hello5，直接通过 HttpServletResponse 响应：
    //               设置 Content-Type 为 text/plain;charset=UTF-8，向输出流写出 "hello5"
    public void hello5(HttpServletResponse response) {
    }

    // TODO E03-5-6: GET /test/hello6?name=tom，请求头 auth: abc
    //               用 request.getHeader("auth") 与 request.getParameter("name")
    //               返回 "hello6:" + auth + ":" + name
    public String hello6(HttpServletRequest request) {
        return null;
    }
}
