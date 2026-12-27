package com.practice.adv.ch18.config;

// TODO E18-1: 加上两个注解，让它成为配置类并把 application.yml 中 app 前缀的配置绑定进来：
//   @Configuration
//   @ConfigurationProperties(prefix = "app", ignoreInvalidFields = true)
public class AppProperties {

    // 应用ID
    private String id;

    // 启动模式
    private ApiModeEnum mode;

    // 启动环境
    private EnvEnum env;

    // 项目版本
    private String version;

    // 超级管理员角色编码（配置文件中写 super-admin-role，会自动绑定到该驼峰属性）
    private String superAdminRole;

    // 本地文件存储路径（配置文件中写 local-file-directory）
    private String localFileDirectory;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ApiModeEnum getMode() {
        return mode;
    }

    public void setMode(ApiModeEnum mode) {
        this.mode = mode;
    }

    public EnvEnum getEnv() {
        return env;
    }

    public void setEnv(EnvEnum env) {
        this.env = env;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getSuperAdminRole() {
        return superAdminRole;
    }

    public void setSuperAdminRole(String superAdminRole) {
        this.superAdminRole = superAdminRole;
    }

    public String getLocalFileDirectory() {
        return localFileDirectory;
    }

    public void setLocalFileDirectory(String localFileDirectory) {
        this.localFileDirectory = localFileDirectory;
    }
}
