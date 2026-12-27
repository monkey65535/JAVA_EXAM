package com.practice.adv.ch20.bean;

import org.springframework.stereotype.Component;

@Component
public class ValueBean {

    // TODO E20-5: 用 @Value("${app.version}") 注入 application.yml 里的 app.version
    //   import org.springframework.beans.factory.annotation.Value;
    private String version;

    public String getVersion() {
        return version;
    }
}
